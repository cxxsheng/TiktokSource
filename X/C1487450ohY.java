package X;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.core.privacy.av.api.PrivacyConfig;
import com.bytedance.android.live.core.privacy.av.impl.AudioAndVideoCallbackSystemImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487450ohY implements InterfaceC1487440ohX {
    public static final C1487450ohY LIZ = new C1487450ohY();
    public static InterfaceC1487440ohX LIZIZ = new C1487430ohW();
    public static InterfaceC1487540ohh LIZJ = new InterfaceC1487540ohh() { // from class: X.0oha
        @Override // X.InterfaceC1487540ohh
        public final void LIZ(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // X.InterfaceC1487540ohh
        public final void LIZIZ(Exception exc, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // X.InterfaceC1487540ohh
        public final void LIZJ(C1458600nx1 remoteData) {
            Intrinsics.checkNotNullParameter(remoteData, "remoteData");
        }
    };
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static C1487480ohb LJ;

    @Override // X.InterfaceC1487440ohX
    public final void LJI() {
        LIZIZ.LJI();
    }

    @Override // X.InterfaceC1487440ohX
    public final void LIZJ(int i) {
        LIZIZ.LIZJ(i);
    }

    public static void LJII(String biz) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        C1487480ohb c1487480ohb = LJ;
        if (c1487480ohb != null && c1487480ohb.LIZJ.LJ()) {
            c1487480ohb.LJII = false;
            QmiHandler.removeMessages2((Handler) c1487480ohb.LJIIIZ.getValue(), biz.hashCode());
            try {
                CameraManager cameraManager = (CameraManager) c1487480ohb.LIZ.getSystemService("camera");
                C1487490ohc c1487490ohc = c1487480ohb.LJ;
                if (c1487490ohc != null) {
                    if (cameraManager != null) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "AudioAndVideoCheckerImpl_startSystemCheck");
                        cameraManager.registerAvailabilityCallback(c1487490ohc, transmitHandler);
                    }
                    c1487480ohb.LJI = biz;
                }
                InterfaceC1487540ohh interfaceC1487540ohh = c1487480ohb.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startSystemCheck, biz=");
                sb.append(biz);
                interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.pri.av.im.aud17", "stsysch", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJ(long j, String biz) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        C1487480ohb c1487480ohb = LJ;
        if (c1487480ohb != null && c1487480ohb.LIZJ.LJ() && Intrinsics.areEqual(c1487480ohb.LJI, biz)) {
            c1487480ohb.LJII = true;
            ((Handler) c1487480ohb.LJIIIZ.getValue()).sendMessageDelayed(Message.obtain((Handler) c1487480ohb.LJIIIZ.getValue(), biz.hashCode(), biz), j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0ohe, X.0ohk] */
    @JvmStatic
    public static final void LIZ(Context context, PrivacyConfig config) {
        C1487430ohW c1487430ohW;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        if (LIZLLL.compareAndSet(false, true)) {
            if (config.LJ()) {
                C1487500ohd.LJ = config;
                LIZJ = new InterfaceC1487540ohh() { // from class: X.0nx0
                    @Override // X.InterfaceC1487540ohh
                    public final void LIZ(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ALogger.i("AudioAndVideoPrivacy", msg);
                    }

                    public static String LIZLLL(Map map) {
                        Intrinsics.checkNotNullParameter(map, "map");
                        Iterator it = map.entrySet().iterator();
                        if (!it.hasNext()) {
                            return "{}";
                        }
                        StringBuilder sb = new StringBuilder("{");
                        while (true) {
                            Map.Entry entry = (Map.Entry) it.next();
                            String str = (String) entry.getKey();
                            String str2 = (String) entry.getValue();
                            str2.toString();
                            sb.append('\"');
                            sb.append(str);
                            sb.append("\":");
                            sb.append(str2);
                            if (!it.hasNext()) {
                                sb.append('}');
                                String string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                return string;
                            }
                            sb.append(", ");
                        }
                    }

                    @Override // X.InterfaceC1487540ohh
                    public final void LIZJ(C1458600nx1 remoteData) {
                        Object objCreateFailure;
                        Intrinsics.checkNotNullParameter(remoteData, "remoteData");
                        try {
                            C929660aBt c929660aBtLIZ = C929670aBu.LIZ(remoteData.LIZ, "privacy_av");
                            c929660aBtLIZ.LJ = "webcast_client_privacy";
                            c929660aBtLIZ.LJFF = remoteData.LIZIZ;
                            c929660aBtLIZ.LIZIZ(remoteData.LJ, "biz");
                            c929660aBtLIZ.LIZIZ(remoteData.LJFF, "sense");
                            c929660aBtLIZ.LIZIZ(remoteData.LJI, "type");
                            c929660aBtLIZ.LIZIZ(LIZLLL(remoteData.LJII), "params");
                            c929660aBtLIZ.LJIIIZ = Integer.valueOf(remoteData.LIZJ);
                            c929660aBtLIZ.LJIIJ = remoteData.LIZLLL;
                            C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
                            TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
                            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
                            TraceMonitor.LJI(traceMeta, null, null, null);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.co.pri.av.im.pri29", "rem1l", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("upload trace failed:");
                            sb.append(thM1869exceptionOrNullimpl.getMessage());
                            LIZIZ(null, StringBuilderCache.release(sb));
                        }
                    }

                    @Override // X.InterfaceC1487540ohh
                    public final void LIZIZ(Exception exc, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (exc != null) {
                            ALogger.e("AudioAndVideoPrivacy", msg, exc);
                        } else {
                            ALogger.e("AudioAndVideoPrivacy", msg);
                        }
                    }
                };
                C1487480ohb c1487480ohb = new C1487480ohb(context, config, LIZJ);
                LJ = c1487480ohb;
                ?? c1487510ohe = new C1487510ohe(c1487480ohb, new AudioAndVideoCallbackSystemImpl(config, LIZJ), config);
                C1487500ohd.LIZLLL = c1487510ohe;
                c1487430ohW = c1487510ohe;
            } else {
                c1487430ohW = new C1487430ohW();
            }
            LIZIZ = c1487430ohW;
        }
    }

    @Override // X.InterfaceC1487440ohX
    public final int LIZIZ(String biz, String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        return LIZIZ.LIZIZ(biz, sense, params, callback, config);
    }

    @Override // X.InterfaceC1487440ohX
    public final int LIZLLL(String biz, String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        return LIZIZ.LIZLLL(biz, sense, params, callback, config);
    }

    @Override // X.InterfaceC1487440ohX
    public final int LJFF(String biz, String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        return LIZIZ.LJFF(biz, sense, params, callback, config);
    }
}
