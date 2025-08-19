package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

@ABKey("overdraw_opt")
/* renamed from: X.0jBS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275350jBS {
    public static final C1275350jBS LIZ = new C1275350jBS();

    @Group(isDefault = true, value = "default")
    public static final C1275340jBR LIZIZ = new C1275340jBR();
    public static C1275340jBR LIZJ;

    public static boolean LIZJ() {
        return LIZ("open");
    }

    public static C1275340jBR LIZIZ() {
        C1275340jBR c1275340jBR = LIZJ;
        if (c1275340jBR != null) {
            Intrinsics.checkNotNull(c1275340jBR, "null cannot be cast to non-null type com.ss.android.ugc.aweme.opt.rt.OverdrawConfig");
            return c1275340jBR;
        }
        return LIZIZ;
    }

    public static boolean LIZLLL() {
        if (LIZJ() && LIZ("remove_nearby_feed_root_view_bg")) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Keva.getRepo("ab_repo_cold_boot").getBoolean(key, false);
    }
}
