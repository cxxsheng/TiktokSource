package com.byted.cast.sink.a;

import O.O;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.DeviceInfoManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.MD5;
import com.byted.cast.common.api.IAudioDataListener;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.ISinkDataListener;
import com.byted.cast.common.bean.SourceDeviceInfo;
import com.byted.cast.common.bean.chromecast.MessageBean;
import com.byted.cast.common.sink.ISourceDeviceInfoListener;
import com.byted.cast.common.utils.GsonUtils;
import com.byted.cast.sdk.IRTCEngineEventListener;
import com.byted.cast.sdk.RTCEngine;
import com.byted.cast.sdk.RTCSetting;
import com.byted.cast.sdk.RTCStatistics;
import com.byted.cast.sdk.utils.Utils;
import com.byted.cast.sdk.view.IRenderView;
import com.byted.cast.sdk.view.SurfaceRenderView;
import com.byted.cast.sdk.view.VideoGLSurfaceView;
import com.byted.cast.sink.api.CastInfo;
import com.byted.cast.sink.api.ClientInfo;
import com.byted.cast.sink.api.IOnLogMonitor;
import com.byted.cast.sink.api.IPreemptListener;
import com.byted.cast.sink.api.IServerListener;
import com.byted.cast.sink.api.ServerInfo;
import com.byted.cast.sink.api.multiple.IMultipleActiveControl;
import com.byted.cast.sink.api.multiple.IMultipleLoader;
import com.byted.cast.sink.api.multiple.IMultipleReverseControl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class a {
    public String A;
    public String B;
    public boolean C;
    public ContextManager.CastContext E;
    public CastLogger F;
    public String G;
    public ISourceDeviceInfoListener H;
    public Context a;
    public String b;
    public int c;
    public RTCEngine e;
    public RTCSetting f;
    public IServerListener g;
    public IMultipleReverseControl h;
    public IOnLogMonitor i;
    public IPreemptListener j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5229m;
    public boolean n;
    public Handler u;
    public String y;
    public String z;
    public Point d = new Point();
    public boolean o = false;
    public ConcurrentSkipListMap<String, ClientInfo> p = new ConcurrentSkipListMap<>();
    public Map<String, CastInfo> q = new HashMap();
    public Map<String, IRenderView> r = new HashMap();
    public Map<String, ViewGroup> s = new HashMap();

    /* renamed from: t, reason: collision with root package name */
    public int f5230t = 0;
    public int v = 3230;
    public boolean w = true;
    public int x = 0;
    public boolean D = false;
    public IMultipleLoader I = new C0046a();

    /* renamed from: J, reason: collision with root package name */
    public IMultipleActiveControl f5228J = new b();
    public IRTCEngineEventListener K = new c();
    public IRenderView.IRenderCallback L = new d();

    /* renamed from: com.byted.cast.sink.a.a$a, reason: collision with other inner class name */
    public class C0046a implements IMultipleLoader {
        public C0046a() {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleLoader
        public void loadAudio(String str, Context context, FrameLayout frameLayout) {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleLoader
        public void loadMirror(String str, Context context, FrameLayout frameLayout) {
            CastLogger castLogger = a.this.F;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadMirror ");
            sb.append(str);
            sb.append(", gitInfo:");
            sb.append("1.5dccba2");
            castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
            for (String str2 : a.this.q.keySet()) {
                CastInfo castInfo = (CastInfo) a.this.q.get(str2);
                CastLogger castLogger2 = a.this.F;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mUserCastMap ");
                sb2.append(castInfo.clientID);
                castLogger2.i("ByteLinkSinkImpl", StringBuilderCache.release(sb2));
                if (castInfo.clientID == str) {
                    a.this.s.put(str, frameLayout);
                    a.this.a(context, str2, frameLayout);
                }
            }
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleLoader
        public void loadPhoto(String str, Context context, FrameLayout frameLayout) {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleLoader
        public void loadVideo(String str, Context context, FrameLayout frameLayout) {
        }
    }

    public class b implements IMultipleActiveControl {
        public b() {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleActiveControl
        public float getPlayerVolume(String str) {
            return 0.0f;
        }

        @Override // com.byted.cast.sink.api.IActiveControl
        public void pause(String str) {
        }

        @Override // com.byted.cast.sink.api.multiple.IMultipleActiveControl
        public void setPlayerVolume(String str, float f) {
            for (Map.Entry entry : a.this.q.entrySet()) {
                if (((CastInfo) entry.getValue()).clientID.equals(str)) {
                    a.this.e.setPlayerVolume((String) entry.getKey(), f);
                    return;
                }
            }
        }

        @Override // com.byted.cast.sink.api.IActiveControl
        public void start(String str) {
        }

        @Override // com.byted.cast.sink.api.IActiveControl
        public void stop(String str, boolean z) {
            CastLogger castLogger = a.this.F;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop from user, clientId:");
            sb.append(str);
            sb.append(", paramBoolean:");
            sb.append(z);
            castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
            Iterator it = a.this.p.keySet().iterator();
            ClientInfo clientInfo = null;
            while (true) {
                if (it.hasNext()) {
                    clientInfo = (ClientInfo) a.this.p.get(it.next());
                    if (clientInfo.clientID == str) {
                        break;
                    }
                } else if (clientInfo == null) {
                    return;
                }
            }
            if (clientInfo.clientID == str) {
                a.this.a(clientInfo, true, RTCEngine.ExitReason.REASON_DISCONNECT, true);
            }
        }

        @Override // com.byted.cast.sink.api.IActiveControl
        public void updateVolume(String str) {
        }
    }

    public class c implements IRTCEngineEventListener {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            a.this.H.onSuccess(DeviceInfoManager.getInstance().getSourceDeviceInfo());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(CastInfo castInfo) {
            if (a.this.g != null) {
                CastLogger castLogger = a.this.F;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCast start, castInfo:");
                sb.append(castInfo);
                castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
                CastInfo castInfo2 = new CastInfo(castInfo);
                castInfo2.infoType = 100;
                a.this.g.onCast(3, castInfo2);
                CastInfo castInfo3 = new CastInfo(castInfo);
                castInfo3.infoType = 101;
                a.this.g.onCast(3, castInfo3);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(ClientInfo clientInfo, String str) {
            ViewGroup viewGroup = (ViewGroup) a.this.s.get(clientInfo.clientID);
            if (viewGroup != null) {
                ((IRenderView) a.this.r.get(str)).removeRenderCallback(a.this.L);
                a.this.r.remove(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                a.this.s.remove(clientInfo.clientID);
                viewGroup.setKeepScreenOn(false);
                a.this.F.i("ByteLinkSinkImpl", "onIntoBackground, container.removeAllViews");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(CastInfo castInfo) {
            if (a.this.g != null) {
                CastLogger castLogger = a.this.F;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCast pause, castInfo:");
                sb.append(castInfo);
                castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
                CastInfo castInfo2 = new CastInfo(castInfo);
                castInfo2.infoType = 104;
                a.this.g.onCast(3, castInfo2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(CastInfo castInfo) {
            if (a.this.g != null) {
                CastLogger castLogger = a.this.F;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCast resume, castInfo:");
                sb.append(castInfo);
                castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
                CastInfo castInfo2 = new CastInfo(castInfo);
                castInfo2.infoType = 105;
                a.this.g.onCast(3, castInfo2);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void OnVideoSizeChanged(String str, final int i, final int i2, int i3) {
            a.this.F.i("ByteLinkSinkImpl", "OnVideoSizeChanged: userId=" + str + " width=" + i + " height" + i2 + " rotation=" + i3);
            final IRenderView iRenderView = (IRenderView) a.this.r.get(str);
            if (iRenderView != null) {
                a.this.u.post(new Runnable() { // from class: X.1Bc3
                    @Override // java.lang.Runnable
                    public final void run() {
                        iRenderView.setVideoSize(i, i2);
                    }
                });
            } else {
                a.this.F.e("ByteLinkSinkImpl", "OnVideoSizeChanged: error");
            }
            if (a.this.g != null) {
                CastInfo castInfo = (CastInfo) a.this.q.get(str);
                if (castInfo == null) {
                    a.this.F.e("ByteLinkSinkImpl", "OnVideoSizeChanged");
                    return;
                }
                castInfo.infoType = 103;
                CastInfo.SizeInfo sizeInfo = new CastInfo.SizeInfo();
                castInfo.sizeInfo = sizeInfo;
                sizeInfo.width = i;
                sizeInfo.height = i2;
                castInfo.rotation = i3;
                a.this.g.onCast(3, castInfo);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onAudioSetVolume(String str, float f, float f2) {
            if (a.this.h != null) {
                a.this.h.setVolume(((ClientInfo) a.this.p.get(str)).clientID, (int) (f * 100.0f));
                a.this.F.i("ByteLinkSinkImpl", "onAudioSetVolume");
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onCancelRequest(String str) {
            a.this.F.i("ByteLinkSinkImpl", O.C("onCancelRequest ", str, ", gitInfo:1.5dccba2"));
            ClientInfo clientInfo = (ClientInfo) a.this.p.get(str);
            if (clientInfo == null) {
                a.this.F.e("ByteLinkSinkImpl", O.C("onCancelRequest ", str, " has been already disconnected?"));
            } else {
                a.this.a(clientInfo, false, RTCEngine.ExitReason.REASON_DISCONNECT, false);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onCancelSuccess() {
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onCastControl(int i, int i2) {
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public boolean onCastRequest(String str, String str2) {
            CastLogger castLogger;
            StringBuilder sb;
            String str3;
            a.this.F.i("ByteLinkSinkImpl", "onCastRequest " + str + ", gitInfo:1.5dccba2");
            ClientInfo clientInfo = (ClientInfo) a.this.p.get(str);
            if (clientInfo == null) {
                castLogger = a.this.F;
                sb = new StringBuilder();
                sb.append(str);
                str3 = " has not been connected?";
            } else {
                if (a.this.q.get(str) == null) {
                    final CastInfo castInfo = new CastInfo();
                    castInfo.clientID = clientInfo.clientID;
                    castInfo.token = str2;
                    castInfo.castType = 2;
                    castInfo.audioSessionId = a.this.e.getAudioSessionId(str);
                    castInfo.rotation = 1;
                    castInfo.mimeType = 102;
                    a.this.q.put(str, castInfo);
                    a.this.u.postDelayed(new Runnable() { // from class: X.1Bc6
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a(castInfo);
                        }
                    }, 200L);
                    return true;
                }
                castLogger = a.this.F;
                sb = new StringBuilder();
                sb.append(str);
                str3 = " has already casted";
            }
            sb.append(str3);
            castLogger.e("ByteLinkSinkImpl", sb.toString());
            return false;
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onCastSuccess() {
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onConnect(String str, String str2) {
            a.this.F.i("ByteLinkSinkImpl", O.C("onConnect ", str, ", gitInfo:1.5dccba2"));
            if (a.this.p.get(str) != null) {
                CastLogger castLogger = a.this.F;
                new StringBuilder();
                castLogger.e("ByteLinkSinkImpl", O.C(str, " has been already connected?"));
                return;
            }
            ClientInfo clientInfo = new ClientInfo();
            clientInfo.ip = str;
            clientInfo.name = str2;
            clientInfo.clientID = a.this.a(str);
            a.this.p.put(str, clientInfo);
            if (a.this.g != null) {
                a.this.g.onConnect(3, clientInfo);
                if (a.this.j != null) {
                    a.this.j.onPreempt(clientInfo);
                }
            }
            if (TextUtils.equals("bytelink-remote-mirror", str) || !a.this.C) {
                return;
            }
            a.this.F.i("ByteLinkSinkImpl", "onConnect: leave RTC room when bytelink connection established");
            a.this.i();
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onConnectStateChanged(RTCEngine.ConnectState connectState) {
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onConnectSuccess(int i, int i2, int i3) {
            if (a.this.g != null) {
                ClientInfo clientInfo = new ClientInfo();
                clientInfo.name = "ReverseConnection";
                clientInfo.clientID = "ReverseConnection";
                clientInfo.ip = "ReverseConnection";
                clientInfo.sourceType = 101;
                a.this.g.onConnect(3, clientInfo);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onDisconnect(RTCEngine.ExitReason exitReason, String str) {
            if (a.this.g != null) {
                ClientInfo clientInfo = new ClientInfo();
                clientInfo.name = "ReverseConnection";
                clientInfo.clientID = "ReverseConnection";
                clientInfo.ip = "ReverseConnection";
                clientInfo.sourceType = 101;
                a.this.g.onDisconnect(3, clientInfo);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onDisconnect(String str, RTCEngine.ExitReason exitReason, String str2) {
            a.this.F.i("ByteLinkSinkImpl", "onDisconnect " + str + ", reason:" + exitReason + ", message:" + str2 + ", gitInfo:1.5dccba2");
            ClientInfo clientInfo = (ClientInfo) a.this.p.get(str);
            if (clientInfo != null) {
                a.this.a(clientInfo, false, exitReason, true);
                if (!a.this.C || exitReason == RTCEngine.ExitReason.REASON_DISCONNECT) {
                    return;
                }
                a.this.F.i("ByteLinkSinkImpl", "onDisconnect: join RTC room when bytelink connection lost");
                a.this.e.sinkInitAndJoinRoom(a.this.A, a.this.B, a.this.y, a.this.z);
                return;
            }
            if (!TextUtils.equals("bytelink-remote-mirror", str)) {
                a.this.F.e("ByteLinkSinkImpl", str + " has been already disconnected?");
                return;
            }
            a.this.F.i("ByteLinkSinkImpl", "onDisconnect: fail to join rtc room");
            ClientInfo clientInfo2 = new ClientInfo();
            clientInfo2.ip = str;
            clientInfo2.name = str;
            clientInfo2.clientID = a.this.a(str);
            if (a.this.g != null) {
                a.this.g.onDisconnect(3, clientInfo2);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onError(int i, String str) {
            CastLogger castLogger = a.this.F;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError: code=");
            sb.append(i);
            sb.append(", description=");
            sb.append(str);
            castLogger.e("ByteLinkSinkImpl", StringBuilderCache.release(sb));
            if (a.this.g != null) {
                a.this.g.onError(3, 1000, i, str);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onFirstVideoFrame(String str) {
            if (a.this.g != null) {
                a.this.g.onFirstVideoFrame(str);
            }
            CastInfo castInfo = (CastInfo) a.this.q.get(str);
            if (castInfo != null) {
                castInfo.infoType = 108;
                if (a.this.g != null) {
                    a.this.F.i("ByteLinkSinkImpl", "onFirstVideoFrame, onCastSuccess:" + castInfo);
                    a.this.g.onCast(3, castInfo);
                }
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onIntoBackground(final String str) {
            a.this.F.i("ByteLinkSinkImpl", O.C("onIntoBackground, userId:", str));
            final ClientInfo clientInfo = (ClientInfo) a.this.p.get(str);
            if (clientInfo == null) {
                CastLogger castLogger = a.this.F;
                new StringBuilder();
                castLogger.e("ByteLinkSinkImpl", O.C(str, " has not been connected?"));
                return;
            }
            CastInfo castInfo = (CastInfo) a.this.q.get(str);
            final CastInfo castInfo2 = new CastInfo();
            castInfo2.clientID = clientInfo.clientID;
            if (castInfo != null) {
                castInfo2.token = castInfo.token;
            }
            castInfo2.castType = 2;
            castInfo2.audioSessionId = a.this.e.getAudioSessionId(str);
            castInfo2.rotation = 1;
            castInfo2.mimeType = 102;
            a.this.u.post(new Runnable() { // from class: X.1Bc4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(castInfo2);
                }
            });
            a.this.u.post(new Runnable() { // from class: X.1Bc5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(clientInfo, str);
                }
            });
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onIntoForeground(String str) {
            a.this.F.i("ByteLinkSinkImpl", O.C("onIntoForeground, userId:", str));
            ClientInfo clientInfo = (ClientInfo) a.this.p.get(str);
            if (clientInfo == null) {
                CastLogger castLogger = a.this.F;
                new StringBuilder();
                castLogger.e("ByteLinkSinkImpl", O.C(str, " has not been connected?"));
                return;
            }
            CastInfo castInfo = (CastInfo) a.this.q.get(str);
            final CastInfo castInfo2 = new CastInfo();
            castInfo2.clientID = clientInfo.clientID;
            if (castInfo != null) {
                castInfo2.token = castInfo.token;
            }
            castInfo2.castType = 2;
            castInfo2.audioSessionId = a.this.e.getAudioSessionId(str);
            castInfo2.rotation = 1;
            castInfo2.mimeType = 102;
            a.this.u.post(new Runnable() { // from class: X.1Bc7
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(castInfo2);
                }
            });
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onKilled() {
            a.this.F.w("ByteLinkSinkImpl", "sink mirror is killed");
            a.this.g();
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onLogMonitor(String str, String[][] strArr) {
            if (a.this.i != null) {
                a.this.i.onLogMonitor(str, strArr);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onMonitorEvent(String str, String str2) {
            if (a.this.g != null) {
                a.this.g.onMonitorEvent(str, str2);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onPaused() {
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onRecvMetaData(String str) {
            CastLogger castLogger = a.this.F;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRecvMetaData, json:");
            sb.append(str);
            castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
            if (a.this.g != null) {
                ClientInfo clientInfo = new ClientInfo();
                clientInfo.name = "ReverseConnection";
                clientInfo.clientID = "ReverseConnection";
                clientInfo.ip = "ReverseConnection";
                clientInfo.sourceType = 102;
                a.this.g.onRecvMetaData(1, clientInfo, str);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onRecvMetaData(String str, String str2) {
            int i;
            a.this.F.i("ByteLinkSinkImpl", "onRecvMetaData, userId:" + str + ", json:" + str2);
            MessageBean messageBean = (MessageBean) GsonUtils.fromJsonIgnoreException(str2, MessageBean.class);
            if (messageBean != null && ((i = messageBean.type) == 1 || i == 2)) {
                SourceDeviceInfo sourceDeviceInfo = (SourceDeviceInfo) GsonUtils.fromJsonIgnoreException(messageBean.content, SourceDeviceInfo.class);
                Iterator it = a.this.p.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str3 = (String) it.next();
                    if (!TextUtils.isEmpty(str3) && str3.contains(str)) {
                        a.this.F.i("ByteLinkSinkImpl", "saveSourceDeviceInfo key:".concat(str3));
                        DeviceInfoManager.getInstance().saveSourceDeviceInfo(str3, sourceDeviceInfo);
                        break;
                    }
                }
                a.this.a(str, GsonUtils.toJsonIgnoreException(new MessageBean(messageBean.type, messageBean.id, GsonUtils.toJsonIgnoreException(DeviceInfoManager.getInstance().getLocalDeviceInfo()))));
                if (messageBean.type == 2 && a.this.H != null) {
                    Dispatcher.getInstance().runOnMainThread(new Runnable() { // from class: X.1Bc8
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a();
                        }
                    });
                }
            }
            if (a.this.g == null) {
                a.this.F.i("ByteLinkSinkImpl", "onRecvMetaData: No mServerListener");
                return;
            }
            ClientInfo clientInfo = (ClientInfo) a.this.p.get(str);
            a.this.F.i("ByteLinkSinkImpl", "onRecvMetaData: " + clientInfo);
            if (clientInfo != null) {
                a.this.g.onRecvMetaData(1, clientInfo, str2);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onResumed() {
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onSinkLatencyStat(String str, String str2) {
            if (a.this.g != null) {
                a.this.g.onSinkLatencyStat(3, str, str2);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onSinkStuckStat(String str, String str2) {
            if (a.this.g != null) {
                a.this.g.onSinkStuckStat(3, str, str2);
            }
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onStat(String str) {
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onStopped() {
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onStuckStat(String str) {
        }

        @Override // com.byted.cast.sdk.IRTCEngineEventListener
        public void onVideoEncoder(String str, int i, int i2, int i3, int i4, boolean z, int i5) {
        }
    }

    /* loaded from: classes30.dex */
    public class d implements IRenderView.IRenderCallback {
        public d() {
        }

        @Override // com.byted.cast.sdk.view.IRenderView.IRenderCallback
        public void onSurfaceChanged(IRenderView.ISurfaceHolder iSurfaceHolder, int i, int i2, int i3) {
            CastLogger castLogger = a.this.F;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceChanged: w=");
            sb.append(i2);
            sb.append(" h=");
            sb.append(i3);
            castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
        }

        @Override // com.byted.cast.sdk.view.IRenderView.IRenderCallback
        public void onSurfaceCreated(IRenderView.ISurfaceHolder iSurfaceHolder, int i, int i2) {
            a.this.F.i("ByteLinkSinkImpl", "onSurfaceCreated");
            for (Map.Entry entry : a.this.r.entrySet()) {
                Object value = entry.getValue();
                String str = (String) entry.getKey();
                if (value != null && iSurfaceHolder.getRenderView() == value) {
                    if (iSurfaceHolder.getSurfaceHolder() != null) {
                        a.this.e.setVideoSurface(str, iSurfaceHolder.getSurfaceHolder().getSurface());
                        return;
                    }
                    return;
                }
            }
        }

        @Override // com.byted.cast.sdk.view.IRenderView.IRenderCallback
        public void onSurfaceDestroyed(IRenderView.ISurfaceHolder iSurfaceHolder) {
            a.this.F.i("ByteLinkSinkImpl", "onSurfaceDestroyed");
        }

        @Override // com.byted.cast.sdk.view.IRenderView.IRenderCallback
        public void onSurfaceTextureCreated(IRenderView iRenderView, Surface surface) {
            CastLogger castLogger;
            String str;
            for (String str2 : a.this.r.keySet()) {
                Object obj = a.this.r.get(str2);
                if (obj != null && iRenderView == obj) {
                    if (a.this.f.getAVSyncType() == RTCSetting.AVSYNC_TYPE.SYNC_NORMAL) {
                        castLogger = a.this.F;
                        str = "setSurface: SYNC_NORMAL";
                    } else {
                        castLogger = a.this.F;
                        str = "setSurface: SYNC_LOW_LATENCY";
                    }
                    castLogger.i("ByteLinkSinkImpl", str);
                    a.this.e.setVideoSurface(str2, surface);
                    return;
                }
            }
        }
    }

    public a(ContextManager.CastContext castContext) {
        this.E = castContext;
        this.F = ContextManager.getLogger(castContext);
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.byted.cast.sdk.view.VideoGLSurfaceView] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.byted.cast.sink.a.a] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object] */
    public IRenderView a(Context context, String str, FrameLayout frameLayout) {
        SurfaceRenderView videoGLSurfaceView;
        CastLogger castLogger = this.F;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createRenderView: userId=");
        sb.append(str);
        sb.append(" container=");
        sb.append((Object) frameLayout);
        castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
        int i = this.f5230t;
        if (i != 0) {
            videoGLSurfaceView = i != 1 ? null : new VideoGLSurfaceView(context);
        } else {
            this.F.i("ByteLinkSinkImpl", "new SurfaceRenderView:");
            videoGLSurfaceView = new SurfaceRenderView(context, this.E);
        }
        a(str, videoGLSurfaceView);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(videoGLSurfaceView, layoutParams);
        frameLayout.setKeepScreenOn(true);
        return videoGLSurfaceView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        return str + "_" + MD5.hexdigest(str + System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(CastInfo castInfo, String str) {
        ViewGroup viewGroup = this.s.get(castInfo.clientID);
        if (viewGroup != null) {
            this.r.get(str).removeRenderCallback(this.L);
            this.r.remove(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) this.r.get(str));
            this.s.remove(castInfo.clientID);
            viewGroup.setKeepScreenOn(false);
            this.F.i("ByteLinkSinkImpl", "kickOutSource, container.removeAllViews");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ClientInfo clientInfo, String str) {
        ViewGroup viewGroup = this.s.get(clientInfo.clientID);
        if (viewGroup != null) {
            this.r.get(str).removeRenderCallback(this.L);
            this.r.remove(str);
            this.s.remove(clientInfo.clientID);
            viewGroup.setKeepScreenOn(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.byted.cast.sink.api.ClientInfo r9, boolean r10, com.byted.cast.sdk.RTCEngine.ExitReason r11, boolean r12) {
        /*
            r8 = this;
            com.byted.cast.common.CastLogger r2 = r8.F
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "kickOutSource, active:"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", reason:"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = ", disconnect:"
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = ","
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = "ByteLinkSinkImpl"
            r2.i(r6, r0)
            if (r9 == 0) goto L9a
            java.lang.String r2 = r9.ip
            if (r2 == 0) goto L9a
            java.lang.String r1 = "/"
            java.lang.String r0 = ""
            java.lang.String r5 = r2.replace(r1, r0)
            java.util.Map<java.lang.String, com.byted.cast.sink.api.CastInfo> r0 = r8.q
            java.lang.Object r4 = r0.get(r5)
            com.byted.cast.sink.api.CastInfo r4 = (com.byted.cast.sink.api.CastInfo) r4
            r3 = 3
            if (r4 == 0) goto L85
            r1 = 102(0x66, float:1.43E-43)
            r4.infoType = r1
            r7 = 1
            java.lang.String r2 = "kickOutSource, onCast stop:"
            if (r10 == 0) goto L9b
            com.byted.cast.sink.api.CastInfo$StopInfo r1 = new com.byted.cast.sink.api.CastInfo$StopInfo
            r0 = 101(0x65, float:1.42E-43)
            r1.<init>(r7, r0)
            r4.stopInfo = r1
            com.byted.cast.sink.api.IServerListener r0 = r8.g
            if (r0 == 0) goto L76
        L5e:
            com.byted.cast.common.CastLogger r1 = r8.F
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.i(r6, r0)
            com.byted.cast.sink.api.IServerListener r0 = r8.g
            r0.onCast(r3, r4)
        L76:
            android.os.Handler r1 = r8.u
            X.1Bc2 r0 = new X.1Bc2
            r0.<init>()
            r1.post(r0)
            java.util.Map<java.lang.String, com.byted.cast.sink.api.CastInfo> r0 = r8.q
            r0.remove(r5)
        L85:
            if (r10 == 0) goto L8c
            com.byted.cast.sdk.RTCEngine r0 = r8.e
            r0.kickOutSource(r5)
        L8c:
            if (r12 == 0) goto L9a
            java.util.concurrent.ConcurrentSkipListMap<java.lang.String, com.byted.cast.sink.api.ClientInfo> r0 = r8.p
            r0.remove(r5)
            com.byted.cast.sink.api.IServerListener r0 = r8.g
            if (r0 == 0) goto L9a
            r0.onDisconnect(r3, r9)
        L9a:
            return
        L9b:
            com.byted.cast.sdk.RTCEngine$ExitReason r0 = com.byted.cast.sdk.RTCEngine.ExitReason.REASON_DISCONNECT
            if (r11 == r0) goto Lb1
            com.byted.cast.sdk.RTCEngine$ExitReason r0 = com.byted.cast.sdk.RTCEngine.ExitReason.REASON_KICK_OUT
            if (r11 == r0) goto Lb1
            com.byted.cast.sink.api.CastInfo$StopInfo r1 = new com.byted.cast.sink.api.CastInfo$StopInfo
            r0 = 104(0x68, float:1.46E-43)
            r1.<init>(r3, r0)
            r4.stopInfo = r1
            com.byted.cast.sink.api.IServerListener r0 = r8.g
            if (r0 == 0) goto L76
            goto L5e
        Lb1:
            if (r12 != 0) goto L76
            com.byted.cast.sink.api.CastInfo$StopInfo r0 = new com.byted.cast.sink.api.CastInfo$StopInfo
            r0.<init>(r7, r1)
            r4.stopInfo = r0
            com.byted.cast.sink.api.IServerListener r0 = r8.g
            if (r0 == 0) goto L76
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sink.a.a.a(com.byted.cast.sink.api.ClientInfo, boolean, com.byted.cast.sdk.RTCEngine$ExitReason, boolean):void");
    }

    private void a(String str, Surface surface) {
        for (Map.Entry<String, CastInfo> entry : this.q.entrySet()) {
            if (entry.getValue().clientID.equals(str)) {
                this.e.setVideoSurface(entry.getKey(), surface);
                return;
            }
        }
    }

    private void a(String str, IRenderView iRenderView) {
        CastLogger castLogger = this.F;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRenderView: userId=");
        sb.append(str);
        sb.append(" renderView=");
        sb.append(iRenderView);
        castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
        if (iRenderView == null) {
            return;
        }
        if (this.r.get(str) != null) {
            this.r.get(str).removeRenderCallback(this.L);
        }
        this.r.put(str, iRenderView);
        CastLogger castLogger2 = this.F;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addRenderCallback:");
        sb2.append(this.L);
        castLogger2.i("ByteLinkSinkImpl", StringBuilderCache.release(sb2));
        this.r.get(str).addRenderCallback(this.L);
    }

    private void f() {
        RTCSetting rTCSetting = new RTCSetting(this.E);
        this.f = rTCSetting;
        rTCSetting.setDecodeType(RTCSetting.DECODE_TYPE.DECODE_TYPE_HW);
        this.f.setAVSyncType(RTCSetting.AVSYNC_TYPE.SYNC_LOW_LATENCY);
        this.f.setPort(this.v);
        int arch = Utils.getArch();
        float oSVersionF = Utils.getOSVersionF();
        CastLogger castLogger = this.F;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initConfig, cpuarch:");
        sb.append(arch);
        sb.append(", osVersionF:");
        sb.append(oSVersionF);
        castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
        this.F.i("ByteLinkSinkImpl", "initConfig, disable native video decoder!");
        this.f.setEnableVideoNativeDecode(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        for (Map.Entry<String, ClientInfo> entry : this.p.entrySet()) {
            if (!"bytelink-remote-mirror".equals(entry.getKey())) {
                a(entry.getValue(), true, RTCEngine.ExitReason.REASON_DISCONNECT, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        for (final String str : this.p.keySet()) {
            CastLogger castLogger = this.F;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopRemoteMirror cur userId=");
            sb.append(str);
            castLogger.i("ByteLinkSinkImpl", StringBuilderCache.release(sb));
            if ("bytelink-remote-mirror".equals(str)) {
                final ClientInfo clientInfo = this.p.get(str);
                CastInfo castInfo = this.q.get(str);
                if (castInfo != null) {
                    castInfo.infoType = 102;
                    castInfo.stopInfo = new CastInfo.StopInfo(1, 101);
                    if (this.g != null) {
                        CastLogger castLogger2 = this.F;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("kickOutSources, onCast stop:");
                        sb2.append(castInfo);
                        castLogger2.i("ByteLinkSinkImpl", StringBuilderCache.release(sb2));
                        this.g.onCast(3, castInfo);
                    }
                }
                this.e.kickOutSource(str);
                this.p.remove(str);
                this.q.remove(str);
                this.u.post(new Runnable() { // from class: X.1Bc1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a(clientInfo, str);
                    }
                });
                IServerListener iServerListener = this.g;
                if (iServerListener != null) {
                    iServerListener.onDisconnect(3, clientInfo);
                }
            }
        }
    }

    public Object a(int i, Object... objArr) {
        if (i != 32) {
            return null;
        }
        return "6.72.0.15";
    }

    public void a() {
        j();
        g();
        RTCEngine rTCEngine = this.e;
        if (rTCEngine != null) {
            rTCEngine.destroy();
        }
        RTCEngine.deinit(this.E);
        Handler handler = this.u;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
            this.u = null;
        }
        this.a = null;
    }

    public void a(int i) {
        RTCSetting rTCSetting;
        RTCSetting.AVSYNC_TYPE avsync_type;
        if (i == 0) {
            rTCSetting = this.f;
            avsync_type = RTCSetting.AVSYNC_TYPE.SYNC_LOW_LATENCY;
        } else {
            if (i != 1) {
                return;
            }
            rTCSetting = this.f;
            avsync_type = RTCSetting.AVSYNC_TYPE.SYNC_NORMAL;
        }
        rTCSetting.setAVSyncType(avsync_type);
    }

    public void a(int i, int i2) {
        RTCEngine rTCEngine = this.e;
        if (rTCEngine != null) {
            rTCEngine.dumpMediaData(i, i2);
        }
    }

    public void a(Application application) {
        RTCEngine rTCEngine = this.e;
        if (rTCEngine != null) {
            rTCEngine.setApplication(application);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0075, code lost:
    
        if (r0 > 1080) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0077, code lost:
    
        r1 = r1 / 2;
        r0 = r0 / 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0135, code lost:
    
        if (r0 > 1080) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x013f, code lost:
    
        if (r0 > 1080) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Context r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sink.a.a.a(android.content.Context, java.lang.String):void");
    }

    public void a(ILibraryLoader iLibraryLoader) {
        RTCEngine.setLibraryLoader(this.E, iLibraryLoader);
    }

    public void a(ILogger iLogger) {
        RTCEngine.setLogger(this.E, iLogger);
    }

    public void a(ISourceDeviceInfoListener iSourceDeviceInfoListener) {
        this.H = iSourceDeviceInfoListener;
    }

    public void a(IOnLogMonitor iOnLogMonitor) {
        this.i = iOnLogMonitor;
    }

    public void a(IPreemptListener iPreemptListener) {
        this.j = iPreemptListener;
    }

    public void a(IServerListener iServerListener) {
        this.g = iServerListener;
    }

    public void a(IMultipleReverseControl iMultipleReverseControl) {
        this.h = iMultipleReverseControl;
    }

    public void a(String str, String str2) {
        boolean z = false;
        if (this.e != null) {
            this.F.d("ByteLinkSinkImpl", O.C("sendMetaData: id=", str, " meta=", str2));
            for (String str3 : this.p.keySet()) {
                ClientInfo clientInfo = this.p.get(str3);
                if (clientInfo != null && clientInfo.clientID.startsWith(str)) {
                    this.e.sendMetaData(str3, str2);
                    z = true;
                }
            }
            if (z) {
                return;
            }
        }
        this.F.e("ByteLinkSinkImpl", O.C("sendMetaData: id=", str, " NOT found!!!"));
    }

    public void a(boolean z) {
        RTCEngine.setFileLogEnabled(this.E, z);
    }

    public boolean a(String str, int i) {
        this.e.connect(str, i, "", "");
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r0 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        r7 = r0.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        if (r0 != null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(boolean r6, com.byted.cast.sink.api.ClientInfo r7) {
        /*
            r5 = this;
            com.byted.cast.common.CastLogger r2 = r5.F
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "notifyPreempt: allow="
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = " clientInfo="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = r1.toString()
            java.lang.String r4 = "ByteLinkSinkImpl"
            r2.i(r4, r0)
            r5.n = r6
            r3 = 1
            if (r6 == 0) goto L58
            java.util.concurrent.ConcurrentSkipListMap<java.lang.String, com.byted.cast.sink.api.ClientInfo> r0 = r5.p
            int r0 = r0.size()
            if (r0 <= 0) goto L5d
            int r1 = r5.x
            if (r1 != r3) goto L5f
            java.util.concurrent.ConcurrentSkipListMap<java.lang.String, com.byted.cast.sink.api.ClientInfo> r0 = r5.p
            java.util.Map$Entry r0 = r0.firstEntry()
            if (r0 == 0) goto L5d
            java.lang.Object r2 = r0.getValue()
            com.byted.cast.sink.api.ClientInfo r2 = (com.byted.cast.sink.api.ClientInfo) r2
            java.lang.String r1 = r2.ip
            java.lang.String r0 = r7.ip
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L85
            java.util.concurrent.ConcurrentSkipListMap<java.lang.String, com.byted.cast.sink.api.ClientInfo> r1 = r5.p
            java.lang.String r0 = r2.ip
            java.util.Map$Entry r0 = r1.higherEntry(r0)
            if (r0 == 0) goto L85
        L50:
            java.lang.Object r7 = r0.getValue()
            com.byted.cast.sink.api.ClientInfo r7 = (com.byted.cast.sink.api.ClientInfo) r7
        L56:
            if (r7 == 0) goto L5d
        L58:
            com.byted.cast.sdk.RTCEngine$ExitReason r0 = com.byted.cast.sdk.RTCEngine.ExitReason.REASON_DISCONNECT
            r5.a(r7, r3, r0, r3)
        L5d:
            r0 = 0
            return r0
        L5f:
            r0 = 2
            if (r1 != r0) goto L87
            java.util.concurrent.ConcurrentSkipListMap<java.lang.String, com.byted.cast.sink.api.ClientInfo> r0 = r5.p
            java.util.Map$Entry r0 = r0.lastEntry()
            if (r0 == 0) goto L5d
            java.lang.Object r2 = r0.getValue()
            com.byted.cast.sink.api.ClientInfo r2 = (com.byted.cast.sink.api.ClientInfo) r2
            java.lang.String r1 = r2.ip
            java.lang.String r0 = r7.ip
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L85
            java.util.concurrent.ConcurrentSkipListMap<java.lang.String, com.byted.cast.sink.api.ClientInfo> r1 = r5.p
            java.lang.String r0 = r2.ip
            java.util.Map$Entry r0 = r1.lowerEntry(r0)
            if (r0 == 0) goto L85
            goto L50
        L85:
            r7 = r2
            goto L58
        L87:
            r0 = 3
            if (r1 != r0) goto L5d
            java.util.concurrent.ConcurrentSkipListMap<java.lang.String, com.byted.cast.sink.api.ClientInfo> r0 = r5.p
            int r0 = r0.size()
            if (r0 == r3) goto L5d
            com.byted.cast.common.CastLogger r2 = r5.F
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "notifyPreempt: oneSessionMode toKickClient="
            r1.<init>(r0)
            r1.append(r7)
            java.lang.String r0 = r1.toString()
            r2.i(r4, r0)
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sink.a.a.a(boolean, com.byted.cast.sink.api.ClientInfo):boolean");
    }

    public IMultipleActiveControl b() {
        return this.f5228J;
    }

    public void b(int i) {
        RTCEngine rTCEngine = this.e;
        if (rTCEngine != null) {
            rTCEngine.setAudioMaxDelayByMs(i);
        }
    }

    public void b(int i, int i2) {
        RTCEngine rTCEngine = this.e;
        if (rTCEngine != null) {
            rTCEngine.setAudioDropPolicyByMs(i, i2);
        }
    }

    public void b(int i, Object... objArr) {
        CastLogger castLogger;
        StringBuilder sb;
        if (i == 2) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                String[] strArrSplit = ((String) obj).split("\\*");
                if (strArrSplit.length != 2) {
                    return;
                }
                this.k = Integer.parseInt(strArrSplit[0]);
                this.l = Integer.parseInt(strArrSplit[1]);
                RTCSetting rTCSetting = this.f;
                if (rTCSetting == null || this.e == null) {
                    return;
                }
                rTCSetting.getScreenProfile().setResolution(this.k, this.l);
                this.e.setScreenProfile(this.f.getScreenProfile());
                return;
            }
            return;
        }
        if (i == 25) {
            this.f.setbEnableAudioMixer(false);
            this.f.setbEnableAudioCallback(true);
            this.o = true;
            return;
        }
        if (i == 10066) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Integer) {
                this.f.setLatencyMs(((Integer) obj2).intValue());
                return;
            }
            return;
        }
        if (i != 10091) {
            if (i == 10021) {
                Object obj3 = objArr[0];
                if (obj3 instanceof String) {
                    Object obj4 = objArr[1];
                    if (obj4 instanceof Surface) {
                        a((String) obj3, (Surface) obj4);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 10022) {
                Object obj5 = objArr[0];
                if (obj5 instanceof Boolean) {
                    a(((Boolean) obj5).booleanValue());
                    return;
                }
                return;
            }
            if (i == 10025) {
                Object obj6 = objArr[0];
                if (obj6 instanceof Boolean) {
                    Object obj7 = objArr[1];
                    if (obj7 instanceof Boolean) {
                        Boolean bool = (Boolean) obj6;
                        Boolean bool2 = (Boolean) obj7;
                        RTCEngine rTCEngine = this.e;
                        if (rTCEngine != null) {
                            rTCEngine.setSinkDataListenerAudio(bool, bool2);
                            return;
                        }
                        return;
                    }
                }
            } else {
                if (i == 10026) {
                    Object obj8 = objArr[0];
                    if (obj8 instanceof Boolean) {
                        Object obj9 = objArr[1];
                        if (obj9 instanceof IAudioDataListener) {
                            Boolean bool3 = (Boolean) obj8;
                            IAudioDataListener iAudioDataListener = (IAudioDataListener) obj9;
                            RTCEngine rTCEngine2 = this.e;
                            if (rTCEngine2 != null) {
                                rTCEngine2.setAudioDataListener(bool3, iAudioDataListener);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                switch (i) {
                    case 10028:
                        Object obj10 = objArr[0];
                        if (obj10 instanceof Boolean) {
                            Object obj11 = objArr[1];
                            if (obj11 instanceof Boolean) {
                                Object obj12 = objArr[2];
                                if (obj12 instanceof ISinkDataListener) {
                                    Boolean bool4 = (Boolean) obj10;
                                    Boolean bool5 = (Boolean) obj11;
                                    ISinkDataListener iSinkDataListener = (ISinkDataListener) obj12;
                                    RTCEngine rTCEngine3 = this.e;
                                    if (rTCEngine3 != null) {
                                        rTCEngine3.setSinkDataListener(bool4, bool5, iSinkDataListener);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 10029:
                        break;
                    case 10030:
                        Object obj13 = objArr[0];
                        if (obj13 instanceof String) {
                            Object obj14 = objArr[1];
                            if (obj14 instanceof Long) {
                                this.e.decodeOutput((String) obj13, ((Long) obj14).longValue());
                                return;
                            }
                            return;
                        }
                        return;
                    case 10031:
                        Object obj15 = objArr[0];
                        if (obj15 instanceof String) {
                            Object obj16 = objArr[1];
                            if (obj16 instanceof Long) {
                                this.e.render((String) obj15, ((Long) obj16).longValue());
                                return;
                            }
                            return;
                        }
                        return;
                    case 10032:
                        Object obj17 = objArr[0];
                        if (obj17 instanceof Boolean) {
                            this.f.setEnableVideoNativeDecode(((Boolean) obj17).booleanValue());
                            int arch = Utils.getArch();
                            float oSVersionF = Utils.getOSVersionF();
                            if (arch != 32 || oSVersionF >= 5.0f) {
                                return;
                            }
                            this.f.setEnableVideoNativeDecode(false);
                            return;
                        }
                        return;
                    default:
                        switch (i) {
                            case 10069:
                                Object obj18 = objArr[0];
                                if (obj18 instanceof String) {
                                    Object obj19 = objArr[1];
                                    if (obj19 instanceof String) {
                                        Object obj20 = objArr[2];
                                        if (obj20 instanceof String) {
                                            Object obj21 = objArr[3];
                                            if (obj21 instanceof String) {
                                                String str = (String) obj18;
                                                this.y = str;
                                                String str2 = (String) obj19;
                                                this.z = str2;
                                                String str3 = (String) obj20;
                                                this.A = str3;
                                                String str4 = (String) obj21;
                                                this.B = str4;
                                                this.e.sinkInitAndJoinRoom(str3, str4, str, str2);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 10070:
                                i();
                                return;
                            case 10071:
                                Object obj22 = objArr[0];
                                if (obj22 instanceof String) {
                                    Object obj23 = objArr[1];
                                    if (obj23 instanceof String) {
                                        Object obj24 = objArr[2];
                                        if (obj24 instanceof String) {
                                            Object obj25 = objArr[3];
                                            if (obj25 instanceof String) {
                                                Object obj26 = objArr[4];
                                                if (obj26 instanceof Boolean) {
                                                    this.y = (String) obj22;
                                                    this.z = (String) obj23;
                                                    this.A = (String) obj24;
                                                    this.B = (String) obj25;
                                                    this.C = ((Boolean) obj26).booleanValue();
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                switch (i) {
                                    case 10075:
                                        Object obj27 = objArr[0];
                                        if (obj27 instanceof Boolean) {
                                            this.f.setDecodedByUser(((Boolean) obj27).booleanValue());
                                            return;
                                        }
                                        return;
                                    case 10076:
                                        Object obj28 = objArr[0];
                                        if (obj28 instanceof Boolean) {
                                            this.w = ((Boolean) obj28).booleanValue();
                                            return;
                                        }
                                        return;
                                    case 10077:
                                        Object obj29 = objArr[0];
                                        if (obj29 instanceof Integer) {
                                            this.x = ((Integer) obj29).intValue();
                                            castLogger = this.F;
                                            sb = new StringBuilder("OPTION_SET_PREEMPT_POLICY:");
                                            sb.append(this.x);
                                            break;
                                        } else {
                                            return;
                                        }
                                    default:
                                        switch (i) {
                                            case 100041:
                                                Object obj30 = objArr[0];
                                                if (obj30 instanceof ILibraryLoader) {
                                                    a((ILibraryLoader) obj30);
                                                    break;
                                                }
                                                break;
                                            case 100042:
                                                Object obj31 = objArr[0];
                                                if (obj31 instanceof ILogger) {
                                                    a((ILogger) obj31);
                                                    break;
                                                }
                                                break;
                                        }
                                        return;
                                }
                        }
                }
            }
            Object obj32 = objArr[0];
            if (obj32 instanceof String) {
                Object obj33 = objArr[1];
                if (obj33 instanceof Long) {
                    this.e.decodeInput((String) obj32, ((Long) obj33).longValue());
                    return;
                }
                return;
            }
            return;
        }
        Object obj34 = objArr[0];
        if (!(obj34 instanceof Boolean)) {
            return;
        }
        this.D = ((Boolean) obj34).booleanValue();
        castLogger = this.F;
        sb = new StringBuilder("OPTION_ENABLE_BYTELINK_BROWSE:");
        sb.append(this.D);
        castLogger.i("ByteLinkSinkImpl", sb.toString());
    }

    public void b(String str) {
        if (this.e != null) {
            this.F.i("ByteLinkSinkImpl", O.C("requestIdrFromSource, sessionId:", str));
            for (String str2 : this.p.keySet()) {
                ClientInfo clientInfo = this.p.get(str2);
                this.F.i("ByteLinkSinkImpl", O.C("requestIdrFromSource, clientId:", clientInfo.clientID));
                if (clientInfo.clientID == str) {
                    this.e.requestIdrFromSource(str2);
                }
            }
        }
    }

    public IMultipleLoader c() {
        return this.I;
    }

    public void c(int i) {
        RTCEngine.setLogLevel(this.E, i);
    }

    public boolean c(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cmd", "invite");
            jSONObject.put("port", this.v);
            jSONObject.put("msg", str);
            this.e.sendMetaData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return true;
        } catch (JSONException e) {
            e.printStackTrace();
            return true;
        }
    }

    public ServerInfo d() {
        this.F.i("ByteLinkSinkImpl", "getServerInfo, mServerPort:" + this.v);
        ServerInfo serverInfo = new ServerInfo();
        serverInfo.deviceName = this.b;
        serverInfo.serverPort = this.v;
        serverInfo.width = this.k;
        serverInfo.height = this.l;
        serverInfo.fps = this.c;
        serverInfo.features = 1;
        serverInfo.deviceID = this.G;
        return serverInfo;
    }

    public void d(int i) {
        this.f5230t = i;
    }

    public void d(String str) {
        this.F.i("ByteLinkSinkImpl", O.C("startServer serviceName: ", str, ", gitInfo:1.5dccba2"));
        Context context = this.a;
        if (context == null) {
            this.F.e("ByteLinkSinkImpl", "context is null, you should init with context first!");
            return;
        }
        this.b = str;
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(this.d);
        this.c = this.o ? 30 : 60;
        if (this.g != null) {
            ServerInfo serverInfo = new ServerInfo();
            serverInfo.deviceName = str;
            serverInfo.serverPort = this.v;
            this.g.onStart(3, serverInfo);
        }
    }

    public RTCStatistics e() {
        RTCStatistics statistics = this.e.getStatistics();
        for (RTCStatistics.NetworkStatistics networkStatistics : statistics.nx) {
            ClientInfo clientInfo = this.p.get(networkStatistics.userId);
            if (clientInfo != null) {
                networkStatistics.userId = clientInfo.clientID;
            }
        }
        return statistics;
    }

    public boolean h() {
        this.e.disconnect();
        return true;
    }

    public void j() {
        this.F.i("ByteLinkSinkImpl", "stopServer, gitInfo:1.5dccba2");
        if (this.g != null) {
            this.F.w("ByteLinkSinkImpl", "stopServer, onStop, serviceId:3");
            this.g.onStop(3);
        }
    }
}
