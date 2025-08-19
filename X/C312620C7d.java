package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0C7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312620C7d {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IPerformanceManager) iServiceLJIIJ).onMultiModuleStop("link_mic_ui_layout");
    }

    @JvmStatic
    public static final void LIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IPerformanceManager) iServiceLJIIJ).onMultiModuleStop("link_mic_user_count");
        LIZIZ();
        IService iServiceLJIIJ2 = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ2, "requireService(...)");
        ((IPerformanceManager) iServiceLJIIJ2).onMultiModuleStop("interactive_scene");
    }

    @JvmStatic
    public static final void LIZJ(int i) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IPerformanceManager) iServiceLJIIJ).onMultiModuleStart("interactive_scene", i);
    }

    @JvmStatic
    public static final void LIZLLL(int i) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IPerformanceManager) iServiceLJIIJ).onMultiModuleStart("link_mic_ui_layout", i);
    }

    @JvmStatic
    public static final void LJ(int i) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IPerformanceManager) iServiceLJIIJ).onMultiModuleStart("link_mic_user_count", i);
    }

    @JvmStatic
    public static final void LJFF(int[] playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IPerformanceManager) iServiceLJIIJ).onMultiModuleStop("play_mode");
        IService iServiceLJIIJ2 = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ2, "requireService(...)");
        IPerformanceManager iPerformanceManager = (IPerformanceManager) iServiceLJIIJ2;
        JSONArray jSONArray = new JSONArray();
        for (int i : playMode) {
            jSONArray.put(i);
        }
        iPerformanceManager.onMultiModuleStart("play_mode", jSONArray);
    }
}
