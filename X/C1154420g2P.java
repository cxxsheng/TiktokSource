package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.LynxViewContainerManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g2P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154420g2P {
    public static boolean LIZ;
    public static BulletContainerView LIZIZ;
    public static volatile boolean LIZJ;
    public static final TransmitHandler LIZLLL;
    public static final RunnableC1154440g2R LJ;
    public static final C1154430g2Q LJFF;
    public static final C1154410g2O LJI;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0g2Q] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0g2O] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LynxBackOptManager_<clinit>_handler");
        LIZLLL = transmitHandler;
        LJ = RunnableC1154440g2R.a;
        LJFF = new JsEventSubscriber() { // from class: X.0g2Q
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                String string;
                String sessionId;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("luckycatTaskPageBackEvent is called, get Js Event, jsEvent is ");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb));
                XReadableMap params2 = jsEvent.getParams();
                boolean z = C1154420g2P.LIZ;
                String str = "";
                if (params2 == null || (string = params2.getString("instance_id")) == null) {
                    string = "";
                }
                BulletContainerView bulletContainerView = C1154420g2P.LIZIZ;
                if (bulletContainerView != null && (sessionId = bulletContainerView.getSessionId()) != null) {
                    str = sessionId;
                }
                if (!C1154420g2P.LIZ(string, str)) {
                    return;
                }
                ALog.i("LynxViewContainerManager", "luckycatTaskPageBackEvent is called");
                C1154420g2P.LIZ = true;
            }
        };
        LJI = new JsEventSubscriber() { // from class: X.0g2O
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                String string;
                String sessionId;
                String string2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("luckycatTaskPageTriggerBackEvent is called, get Js Event, jsEvent is ");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb));
                XReadableMap params2 = jsEvent.getParams();
                boolean z = C1154420g2P.LIZ;
                String str = "";
                if (params2 == null || (string = params2.getString("instance_id")) == null) {
                    string = "";
                }
                BulletContainerView bulletContainerView = C1154420g2P.LIZIZ;
                if (bulletContainerView == null || (sessionId = bulletContainerView.getSessionId()) == null) {
                    sessionId = "";
                }
                if (!C1154420g2P.LIZ(string, sessionId)) {
                    return;
                }
                if (LynxViewContainerManager.LJI() && LynxViewContainerManager.LJII(LynxViewContainerManager.LIZIZ())) {
                    if (params2 != null && (string2 = params2.getString("status")) != null) {
                        str = string2;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("luckycatTaskPageTriggerBackEvent is called, status = ");
                    sb2.append(str);
                    ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(str, "cancel")) {
                        QmiHandler.removeCallbacks2(C1154420g2P.LIZLLL, C1154420g2P.LJ);
                        return;
                    } else {
                        if (!Intrinsics.areEqual(str, "close")) {
                            return;
                        }
                        TransmitHandler transmitHandler2 = C1154420g2P.LIZLLL;
                        RunnableC1154440g2R runnableC1154440g2R = C1154420g2P.LJ;
                        QmiHandler.removeCallbacks2(transmitHandler2, runnableC1154440g2R);
                        transmitHandler2.post(runnableC1154440g2R);
                        return;
                    }
                }
                ALog.i("LynxViewContainerManager", "is not show.");
            }
        };
    }

    public static boolean LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkContainerId is called, containerIdFromFe = ");
        sb.append(str);
        sb.append(", containerIdFromClient = ");
        sb.append(str2);
        ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb));
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(str)) {
            return Intrinsics.areEqual(str, str2);
        }
        return true;
    }
}
