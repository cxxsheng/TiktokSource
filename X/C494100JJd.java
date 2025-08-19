package X;

import android.app.Application;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494100JJd extends AbstractC494130JJg {
    public static final int l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f1622m;
    public static final int n;
    public static final int o;
    public static final int p;
    public static final int q;
    public static final int r;
    public static final int s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f1623t;
    public volatile int h;
    public WebSocket i;
    public String j;
    public boolean k;

    @Override // X.AbstractC494130JJg, android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJIILIIL(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // X.AbstractC494130JJg
    public final boolean LIZJ() {
        if (this.h == 4) {
            return false;
        }
        return this.k;
    }

    @Override // X.AbstractC494130JJg
    public final boolean LIZLLL() {
        if (this.h != 3 && this.h != 4) {
            return this.k;
        }
        return false;
    }

    @Override // X.AbstractC494130JJg
    public final boolean LJ() {
        if (this.h != 2 && this.h != 3) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC494130JJg
    public final boolean LJFF() {
        if (this.e.size() >= 25) {
            return true;
        }
        return false;
    }

    static {
        int i = l;
        int i2 = i + 1;
        l = i2;
        f1622m = i;
        int i3 = i2 + 1;
        l = i3;
        n = i2;
        int i4 = i3 + 1;
        l = i4;
        o = i3;
        int i5 = i4 + 1;
        l = i5;
        p = i4;
        int i6 = i5 + 1;
        l = i6;
        q = i5;
        int i7 = i6 + 1;
        l = i7;
        r = i6;
        int i8 = i7 + 1;
        l = i8;
        s = i7;
        l = i8 + 1;
        f1623t = i8;
    }

    @Override // X.AbstractC494130JJg
    public final void LJII(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            LJIIIIZZ(new JSONArray(content));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.ti.ide", "rea1send", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.AbstractC494130JJg
    public final void LJI(IAppInfo appInfo) {
        String strOptString;
        JSONObject inspect;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        if (schemeInfo != null && (inspect = schemeInfo.getInspect()) != null) {
            strOptString = inspect.optString("timeline_server_url");
        } else {
            strOptString = null;
        }
        this.j = strOptString;
        boolean z = !TextUtils.isEmpty(strOptString);
        this.k = z;
        if (z) {
            Message messageObtainMessage = this.d.obtainMessage(f1622m);
            if (messageObtainMessage != null) {
                messageObtainMessage.sendToTarget();
                return;
            }
            return;
        }
        this.d.post(new RunnableC494170JJk(this));
    }

    @Override // X.AbstractC494130JJg
    public final void LJIIIIZZ(JSONArray ja) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(ja, "ja");
        Application applicationContext = this.a.getApplicationContext();
        IAppInfo appInfo = this.a.getAppInfo();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unique_id", this.b);
            jSONObject.put("points", ja);
            jSONObject.put("mp_id", appInfo.getAppId());
            jSONObject.put("mp_name", appInfo.getAppName());
            jSONObject.put("index", this.c.getAndIncrement());
            if (appInfo.isGame()) {
                str = "micro_game";
            } else {
                str = "micro_app";
            }
            jSONObject.put("param_for_special", str);
            jSONObject.put("lib_version", ((JsRuntimeService) this.a.getService(JsRuntimeService.class)).getBaseBundleVerString());
            MiniAppVersionHelper miniAppVersionHelper = MiniAppVersionHelper.INSTANCE;
            jSONObject.put("miniapp_sdk_version", miniAppVersionHelper.getFullAppSdkVersion());
            jSONObject.put("dora_version", miniAppVersionHelper.getDoraVersion());
            jSONObject.put("launch_from", appInfo.getLaunchFrom());
            jSONObject.put(Constants.APP_ID, HostAppInfoUtil.getInstance().getAppId());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, HostAppInfoUtil.getInstance().getVersionCode());
            jSONObject.put("version_code", HostAppInfoUtil.getInstance().getUpdateVersionCode());
            jSONObject.put("channel", HostAppInfoUtil.getInstance().getChannel());
            jSONObject.put("user_id", ((HostInfoService) this.a.getService(HostInfoService.class)).getHostAppUserInfo().getSecUserId());
            jSONObject.put("device_id", HostAppInfoUtil.getInstance().getDeviceId());
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("os_type", "Android");
            jSONObject.put("os_version", DevicesUtil.getSystem());
            jSONObject.put("access", NetUtil.getNewNetType(applicationContext));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.ti.ide", "pac1d", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable(C494100JJd.class.getName(), "", e);
        }
        LJIILJJIL("Timeline.send", jSONObject);
    }

    public final void LJIILIIL(Message msg) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i == f1622m) {
            if (this.h != 2 && this.h != 1 && !TextUtils.isEmpty(this.j)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("connect socket ");
                sb.append(this.j);
                AppBrandLogger.d("IDETimeLineReporter", StringBuilderCache.release(sb));
                OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(new OkHttpClient.Builder());
                Request.Builder builder = new Request.Builder();
                builder.url(this.j);
                okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.newWebSocket(builder.build(), new WebSocketListener() { // from class: X.0JJh
                    @Override // okhttp3.WebSocketListener
                    public final void onOpen(WebSocket webSocket, Response response) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(response, "response");
                        AppBrandLogger.d("IDETimeLineReporter", "open:", response);
                        Message messageObtainMessage = this.LIZ.d.obtainMessage(C494100JJd.n, webSocket);
                        if (messageObtainMessage != null) {
                            messageObtainMessage.sendToTarget();
                        }
                    }

                    @Override // okhttp3.WebSocketListener
                    public final void onMessage(WebSocket webSocket, String text) {
                        Message messageObtainMessage;
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(text, "text");
                        String strOptString = new JSONObject(text).optString("method");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "jo.optString(\"method\")");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("message ");
                        sb2.append(strOptString);
                        AppBrandLogger.d("IDETimeLineReporter", StringBuilderCache.release(sb2));
                        if (Intrinsics.areEqual(strOptString, "Timeline.connected")) {
                            Message messageObtainMessage2 = this.LIZ.d.obtainMessage(C494100JJd.o);
                            if (messageObtainMessage2 != null) {
                                messageObtainMessage2.sendToTarget();
                                return;
                            }
                            return;
                        }
                        if (!Intrinsics.areEqual(strOptString, "Timeline.disconnect") || (messageObtainMessage = this.LIZ.d.obtainMessage(C494100JJd.q)) == null) {
                            return;
                        }
                        messageObtainMessage.sendToTarget();
                    }

                    @Override // okhttp3.WebSocketListener
                    public final void onFailure(WebSocket webSocket, Throwable t2, Response response) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        AppBrandLogger.e("IDETimeLineReporter", "failure:", t2, response);
                    }

                    @Override // okhttp3.WebSocketListener
                    public final void onClosed(WebSocket webSocket, int i2, String reason) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onClosed ");
                        sb2.append(reason);
                        AppBrandLogger.d("IDETimeLineReporter", StringBuilderCache.release(sb2));
                        this.LIZ.i = null;
                    }
                });
            }
        } else {
            int i2 = n;
            int i3 = p;
            if (i == i2) {
                if (this.h == 4 || this.h == 0) {
                    this.h = 1;
                    Object obj = msg.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type okhttp3.WebSocket");
                    this.i = (WebSocket) obj;
                    LJIILJJIL("Timeline.connect", null);
                    QmiHandler.removeMessages2(this.d, i3);
                    this.d.sendEmptyMessageDelayed(i3, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                }
            } else if (i == o) {
                if (this.h != 2) {
                    this.h = 2;
                    QmiHandler.removeMessages2(this.d, i3);
                    LIZIZ();
                }
            } else if (i == i3) {
                if (this.h == 1) {
                    AppBrandLogger.d("IDETimeLineReporter", "MSG_CONNECTING_TIMEOUT");
                    LJIILJJIL("Timeline.connect", null);
                    QmiHandler.removeMessages2(this.d, i3);
                    this.d.sendEmptyMessageDelayed(i3, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                }
            } else if (i == q) {
                this.h = 3;
            } else {
                int i4 = s;
                int i5 = r;
                if (i == i5) {
                    if (this.h == 3) {
                        AppBrandLogger.d("IDETimeLineReporter", "MSG_WAIT_END_COLLECTED_TIMEOUT");
                        LIZIZ();
                        this.d.sendEmptyMessage(i4);
                    }
                } else if (i == f1623t) {
                    QmiHandler.removeMessages2(this.d, i5);
                    LIZIZ();
                    if (this.h == 3) {
                        this.d.sendEmptyMessage(i4);
                    }
                } else if (i == i4) {
                    this.h = 4;
                    LJIILJJIL("Timeline.disconnected", null);
                    WebSocket webSocket = this.i;
                    if (webSocket != null) {
                        webSocket.close(3999, "client disconnect");
                    }
                    this.i = null;
                }
            }
        }
        super.handleMessage(msg);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C494100JJd(BdpAppContext appContext, Looper looper) {
        super(appContext, looper);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.k = true;
    }

    public final void LJIILJJIL(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        Object obj = jSONObject;
        if (jSONObject == null) {
            obj = "";
        }
        jSONObject3.put("data", obj);
        jSONObject2.put("method", str);
        jSONObject2.put("params", jSONObject3);
        AppBrandLogger.d("IDETimeLineReporter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        WebSocket webSocket = this.i;
        if (webSocket != null) {
            webSocket.send(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
    }
}
