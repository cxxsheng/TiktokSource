package X;

import android.net.Uri;
import android.view.View;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176270gbe implements ISearchContext {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static Map<String, String> LJII;
    public static int LJIIIZ;
    public static boolean LJIIJJI;
    public static int LJIIL;
    public static int LJIILIIL;
    public static Uri LJIILJJIL;
    public static String LJIJI;
    public static boolean LJIJJ;
    public static C1172320gVH LJIJJLI;
    public static String LJIL;
    public static String LIZLLL = "";
    public static String LJ = "";
    public static String LJFF = "";
    public static int LJI = -1;
    public static final Map<Integer, Long> LJIIIIZZ = new LinkedHashMap();
    public static boolean LJIIJ = true;
    public static String LJIILL = "";
    public static String LJIILLIIL = "";
    public static String LJIIZILJ = "";
    public static String LJIJ = "";
    public static final Map<String, String> LJJ = new LinkedHashMap();

    public static String LIZIZ() {
        return LJIILL;
    }

    public static C1172320gVH LIZJ() {
        C1172320gVH c1172320gVH = LJIJJLI;
        if (c1172320gVH != null && System.currentTimeMillis() - c1172320gVH.LIZJ < 1800000) {
            return c1172320gVH;
        }
        return null;
    }

    @Deprecated(message = "SearchMobParamService.getCurrentParamProvider()?.getCurrentMobParam()?.searchId")
    public static String LIZLLL() {
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ.LIZ) == null) {
            return "";
        }
        return str;
    }

    public static void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LJIILLIIL = str;
    }

    public static void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LJIIZILJ = str;
    }

    public static void LJI(boolean z) {
        LIZJ = z;
        if (!z) {
            LIZLLL = "";
        }
    }

    public static void LIZ(int i, String str, View view) {
        if (view == null) {
            return;
        }
        LJFF = C1184410gom.LIZ(view).LJ;
        if (str == null) {
            str = "";
        }
        LJ = str;
        LJI = i;
    }
}
