package X;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771850w6G {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1795780wir.LIZ().getMonitorService().e("moment_camera", msg);
    }

    @JvmStatic
    public static final void LJFF(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        C1795780wir.LIZ().getMonitorService().LIZ(t2);
    }

    @JvmStatic
    public static final void LJII(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1795780wir.LIZ().getMonitorService().i("moment_camera", msg);
    }

    @JvmStatic
    public static final void LJIIIIZZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            C1795780wir.LIZ().getMonitorService().i("moment_camera.publish", msg);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.uti.CloseLog", "logPublish", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LJIIIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1795780wir.LIZ().getMonitorService().i("moment_camera.shoot", msg);
    }

    @JvmStatic
    public static final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CukaieManifest.LIZJ();
    }

    @JvmStatic
    public static final void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1771890w6K monitorService = C1795780wir.LIZ().getMonitorService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moment_camera.");
        sb.append(tag);
        monitorService.e(StringBuilderCache.release(sb), msg);
    }

    @JvmStatic
    public static final void LJ(String tag, Throwable t2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(t2, "t");
        InterfaceC1771890w6K monitorService = C1795780wir.LIZ().getMonitorService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moment_camera.");
        sb.append(tag);
        String strRelease = StringBuilderCache.release(sb);
        String stackTraceString = Log.getStackTraceString(t2);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        monitorService.e(strRelease, stackTraceString);
    }

    @JvmStatic
    public static final void LJI(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1771890w6K monitorService = C1795780wir.LIZ().getMonitorService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moment_camera.");
        sb.append(tag);
        monitorService.i(StringBuilderCache.release(sb), msg);
    }

    @JvmStatic
    public static final void LJIIJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1771890w6K monitorService = C1795780wir.LIZ().getMonitorService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moment_camera.");
        sb.append(tag);
        monitorService.w(StringBuilderCache.release(sb), msg);
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String msg, Throwable t2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t2, "t");
        InterfaceC1771890w6K monitorService = C1795780wir.LIZ().getMonitorService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moment_camera.");
        sb.append(tag);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(msg);
        sb2.append(": ");
        sb2.append(Log.getStackTraceString(t2));
        monitorService.e(strRelease, StringBuilderCache.release(sb2));
    }
}
