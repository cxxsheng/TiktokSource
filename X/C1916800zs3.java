package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

@ABKey("poi_ugc_rate_list_optimize")
/* renamed from: X.0zs3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916800zs3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && (aBManager.getIntValue(true, "poi_ugc_rate_list_optimize", 31744, 63) & 4) != 0) {
            C1916850zs8.LIZ("poi_ugc_jato_gc_block");
        }
    }

    public static void LIZIZ() {
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && (aBManager.getIntValue(true, "poi_ugc_rate_list_optimize", 31744, 63) & 4) != 0) {
            C1916850zs8.LIZIZ("poi_ugc_jato_gc_block");
        }
    }

    public static void LIZJ() {
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && (aBManager.getIntValue(true, "poi_ugc_rate_list_optimize", 31744, 63) & 16) != 0) {
            C1916840zs7.LIZ();
        }
    }

    public static void LIZLLL() {
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && (aBManager.getIntValue(true, "poi_ugc_rate_list_optimize", 31744, 63) & 16) != 0) {
            C1916840zs7.LIZIZ();
        }
    }

    public static void LJ() {
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && (aBManager.getIntValue(true, "poi_ugc_rate_list_optimize", 31744, 63) & 8) != 0) {
            C1917040zsR.LIZIZ(PageSessionHandleDelay.DEFAULT);
        }
    }
}
