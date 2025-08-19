package anet.channel;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.net.ConnectException;
import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public class SessionCenter {
    public static final Map<Config, SessionCenter> f = new HashMap();
    public static boolean g = false;
    public String a;
    public Config b;
    public final AccsSessionManager e;
    public final e c = new e();
    public final LruCache<String, SessionRequest> i = new LruCache<>(32);
    public final c d = new c();
    public Context h = GlobalAppRuntimeInfo.getContext();

    public class a implements NetworkStatusHelper.INetworkStatusChangeListener, AppLifecycle.AppLifecycleListener {
        public boolean a;

        public void a() {
            AppLifecycle.registerLifecycleListener(this);
            NetworkStatusHelper.addStatusChangeListener(this);
        }

        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void background() {
            ALog.i("awcn.SessionCenter", "[background]", SessionCenter.this.a, new Object[0]);
            if (!SessionCenter.g) {
                ALog.e("awcn.SessionCenter", "background not inited!", SessionCenter.this.a, new Object[0]);
            }
        }

        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void foreground() {
            ALog.i("awcn.SessionCenter", "[foreground]", SessionCenter.this.a, new Object[0]);
            if (SessionCenter.this.h == null || this.a) {
                return;
            }
            this.a = true;
            if (!SessionCenter.g) {
                ALog.e("awcn.SessionCenter", "foreground not inited!", SessionCenter.this.a, new Object[0]);
                return;
            }
            try {
                if (AppLifecycle.lastEnterBackgroundTime != 0 && System.currentTimeMillis() - AppLifecycle.lastEnterBackgroundTime > 60000) {
                    SessionCenter.this.e.forceCloseSession(true);
                } else {
                    SessionCenter.this.e.checkAndStartSession();
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.a = false;
                throw th;
            }
            this.a = false;
        }

        public a() {
        }

        @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
        public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            ALog.e("awcn.SessionCenter", "onNetworkStatusChanged.", SessionCenter.this.a, "networkStatus", networkStatus);
            List<SessionRequest> listA = SessionCenter.this.c.a();
            if (!listA.isEmpty()) {
                for (SessionRequest sessionRequest : listA) {
                    ALog.d("awcn.SessionCenter", "network change, try recreate session", SessionCenter.this.a, new Object[0]);
                    sessionRequest.a((String) null);
                }
            }
            SessionCenter.this.e.checkAndStartSession();
        }
    }

    public void registerAccsSessionListener(ISessionListener iSessionListener) {
        this.e.registerListener(iSessionListener);
    }

    public void registerSessionInfo(SessionInfo sessionInfo) {
        this.d.a(sessionInfo);
        if (sessionInfo.isKeepAlive) {
            this.e.checkAndStartSession();
        }
    }

    private SessionRequest a(HttpUrl httpUrl) {
        return a(StringUtils.concatString(httpUrl.scheme(), "://", httpUrl.host()));
    }

    public static synchronized SessionCenter getInstance(String str) {
        Config configByTag;
        configByTag = Config.getConfigByTag(str);
        if (configByTag != null) {
        } else {
            throw new RuntimeException("tag not exist!");
        }
        return getInstance(configByTag);
    }

    public SessionCenter(Config config) {
        this.b = config;
        this.a = config.getAppkey();
        new a().a();
        this.e = new AccsSessionManager(this);
    }

    public static synchronized void a(Context context) {
        if (context != null) {
            if (!g) {
                Map<Config, SessionCenter> map = f;
                Config config = Config.DEFAULT_CONFIG;
                map.put(config, new SessionCenter(config));
                AppLifecycle.initialize();
                NetworkStatusHelper.startListener(context);
                g = true;
            }
        } else {
            ALog.e("awcn.SessionCenter", "context is null!", null, new Object[0]);
            throw new NullPointerException("init failed. context is null");
        }
    }

    public static synchronized SessionCenter getInstance(Config config) {
        SessionCenter sessionCenter;
        Context context;
        if (config != null) {
            if (!g && (context = GlobalAppRuntimeInfo.getContext()) != null) {
                a(context);
            }
            Map<Config, SessionCenter> map = f;
            sessionCenter = map.get(config);
            if (sessionCenter == null) {
                sessionCenter = new SessionCenter(config);
                map.put(config, sessionCenter);
            }
        } else {
            throw new NullPointerException("config is null!");
        }
        return sessionCenter;
    }

    public SessionRequest a(String str) {
        SessionRequest sessionRequest;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.i) {
            sessionRequest = this.i.get(str);
            if (sessionRequest == null) {
                sessionRequest = new SessionRequest(str, this);
                this.i.put(str, sessionRequest);
            }
        }
        return sessionRequest;
    }

    public void registerPublicKey(String str, int i) {
        this.d.a(str, i);
    }

    public Session get(String str, long j) {
        return get(HttpUrl.parse(str), anet.channel.entity.c.c, j);
    }

    public static synchronized void init(Context context, Config config) {
        if (context != null) {
            if (config != null) {
                a(context);
                Map<Config, SessionCenter> map = f;
                if (!map.containsKey(config)) {
                    map.put(config, new SessionCenter(config));
                }
            } else {
                ALog.e("awcn.SessionCenter", "paramter config is null!", null, new Object[0]);
                throw new NullPointerException("init failed. config is null");
            }
        } else {
            ALog.e("awcn.SessionCenter", "context is null!", null, new Object[0]);
            throw new NullPointerException("init failed. context is null");
        }
    }

    public Session get(String str, ConnType.TypeLevel typeLevel, long j) throws NumberFormatException {
        int i;
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (typeLevel == ConnType.TypeLevel.SPDY) {
            i = anet.channel.entity.c.a;
        } else {
            i = anet.channel.entity.c.b;
        }
        return get(httpUrl, i, j);
    }

    public Session getThrowsException(String str, ConnType.TypeLevel typeLevel, long j) throws NumberFormatException {
        int i;
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (typeLevel == ConnType.TypeLevel.SPDY) {
            i = anet.channel.entity.c.a;
        } else {
            i = anet.channel.entity.c.b;
        }
        return a(httpUrl, i, j, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [anet.channel.Session, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [anet.channel.Session] */
    /* JADX WARN: Type inference failed for: r4v3, types: [anet.channel.Session] */
    /* JADX WARN: Type inference failed for: r4v4, types: [anet.channel.Session] */
    /* JADX WARN: Type inference failed for: r4v5, types: [anet.channel.Session] */
    /* JADX WARN: Type inference failed for: r4v6, types: [anet.channel.Session] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public Session get(HttpUrl httpUrl, int i, long j) {
        ?? A = 0;
        A = 0;
        A = 0;
        A = 0;
        A = 0;
        try {
            A = a(httpUrl, i, j, null);
            return A;
        } catch (NoAvailStrategyException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Get]");
            sb.append(e.getMessage());
            ALog.i("awcn.SessionCenter", StringBuilderCache.release(sb), this.a, new Object[]{A, "url", httpUrl.urlString()});
            return A;
        } catch (ConnectException e2) {
            ALog.e("awcn.SessionCenter", "[Get]connect exception", this.a, BgAudioManagerClient.API_CALLBACK_ERRMSG, e2.getMessage(), "url", httpUrl.urlString());
            return A;
        } catch (InvalidParameterException e3) {
            ALog.e("awcn.SessionCenter", "[Get]param url is invalid", this.a, e3, "url", httpUrl);
            return A;
        } catch (TimeoutException e4) {
            ALog.e("awcn.SessionCenter", "[Get]timeout exception", this.a, e4, "url", httpUrl.urlString());
            return A;
        } catch (Exception e5) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Get]");
            sb2.append(e5.getMessage());
            ALog.e("awcn.SessionCenter", StringBuilderCache.release(sb2), this.a, A, "url", httpUrl.urlString());
            return A;
        }
    }

    public Session a(HttpUrl httpUrl, int i, long j, SessionGetCallback sessionGetCallback) throws ConnectException {
        String str;
        if (g) {
            if (httpUrl != null) {
                String str2 = this.a;
                Object[] objArr = new Object[6];
                objArr[0] = "u";
                objArr[1] = httpUrl.urlString();
                objArr[2] = "sessionType";
                if (i == anet.channel.entity.c.a) {
                    str = "LongLink";
                } else {
                    str = "ShortLink";
                }
                objArr[3] = str;
                objArr[4] = "timeout";
                objArr[5] = Long.valueOf(j);
                ALog.d("awcn.SessionCenter", "getInternal", str2, objArr);
                SessionRequest sessionRequestA = a(httpUrl);
                Session sessionA = this.c.a(sessionRequestA, i);
                if (sessionA != null) {
                    ALog.d("awcn.SessionCenter", "get internal hit cache session", this.a, "session", sessionA);
                } else {
                    if (this.b == Config.DEFAULT_CONFIG && i != anet.channel.entity.c.b) {
                        if (sessionGetCallback != null) {
                            sessionGetCallback.onSessionGetFail();
                            return null;
                        }
                        return null;
                    }
                    sessionRequestA.a(this.h, i, anet.channel.util.c.a(this.a), sessionGetCallback, j);
                    if (sessionGetCallback == null && j > 0 && (i == anet.channel.entity.c.c || sessionRequestA.b() == i)) {
                        sessionRequestA.a(j);
                        sessionA = this.c.a(sessionRequestA, i);
                        if (sessionA == null) {
                            throw new ConnectException("session connecting failed or timeout");
                        }
                    }
                }
                return sessionA;
            }
            throw new InvalidParameterException("httpUrl is null");
        }
        ALog.e("awcn.SessionCenter", "getInternal not inited!", this.a, new Object[0]);
        throw new IllegalStateException("getInternal not inited");
    }
}
