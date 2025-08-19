package X;

import android.view.Window;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19655911oY {
    public static final IHostMonitorService LIZ = HostProxy.getHostService().getHostMonitorService();
    public static WeakReference<Window> LIZIZ;

    public static void LIZJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        IHostMonitorService iHostMonitorService = LIZ;
        if (iHostMonitorService != null) {
            iHostMonitorService.LLIIIILZ(scene);
        }
    }

    public static void LIZIZ(String scene) {
        Window window;
        Intrinsics.checkNotNullParameter(scene, "scene");
        IHostMonitorService iHostMonitorService = LIZ;
        if (iHostMonitorService != null) {
            WeakReference<Window> weakReference = LIZIZ;
            if (weakReference != null) {
                window = weakReference.get();
            } else {
                window = null;
            }
            iHostMonitorService.LLIIJLIL(window, scene);
        }
    }

    public static void LIZ(Throwable throwable, String message) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(message, "message");
        IHostMonitorService iHostMonitorService = LIZ;
        if (iHostMonitorService != null) {
            iHostMonitorService.LJJJJI("gamecp_business", message, throwable);
        }
    }
}
