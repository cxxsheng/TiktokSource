package X;

import com.bytedance.android.live.base.model.moreliveentrance.DefaultTabPriority;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932460aGP {
    public static boolean LIZLLL;
    public static C950490ajU LJ;
    public static final C950490ajU LJI;
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static String LJFF = "";

    public static boolean LIZ() {
        if (LIZ.length() > 0 || LIZJ.length() > 0) {
            return true;
        }
        return false;
    }

    static {
        C950490ajU c950490ajU = new C950490ajU();
        c950490ajU.l = 1;
        c950490ajU.f2752m = "精选";
        c950490ajU.n = "";
        DefaultTabPriority defaultTabPriority = DefaultTabPriority.RED_POINT;
        Intrinsics.checkNotNullParameter(defaultTabPriority, "<set-?>");
        c950490ajU.d = defaultTabPriority;
        LJI = c950490ajU;
    }

    public static void LIZIZ(int i, String subItemName, String subItemEvent) {
        C950490ajU c950490ajU;
        Intrinsics.checkNotNullParameter(subItemName, "subItemName");
        Intrinsics.checkNotNullParameter(subItemEvent, "subItemEvent");
        if (i > 0 && subItemName.length() > 0 && subItemEvent.length() > 0) {
            c950490ajU = new C950490ajU();
            c950490ajU.l = i;
            c950490ajU.f2752m = subItemName;
            c950490ajU.n = subItemEvent;
            DefaultTabPriority defaultTabPriority = DefaultTabPriority.RED_POINT;
            Intrinsics.checkNotNullParameter(defaultTabPriority, "<set-?>");
            c950490ajU.d = defaultTabPriority;
        } else {
            c950490ajU = LJI;
        }
        LJ = c950490ajU;
    }
}
