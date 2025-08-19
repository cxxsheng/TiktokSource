package X;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113070exi {
    public static final C1113070exi LIZ = new C1113070exi();

    public static String LJFF(String str) {
        if (str == null || str.length() == 0) {
            return "snssdk1128://mall/xtab";
        }
        return str;
    }

    public static int LJII(C1113220exx c1113220exx) {
        C1113060exh c1113060exh;
        Integer numLIZLLL;
        List<C1113060exh> list = c1113220exx.LIZIZ;
        if (list == null || (c1113060exh = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || (numLIZLLL = c1113060exh.LIZLLL()) == null) {
            return 0;
        }
        return numLIZLLL.intValue();
    }

    public static String LIZ(C1113160exr c1113160exr) {
        long jLongValue;
        C1113170exs c1113170exsLIZIZ;
        C1113190exu c1113190exuLIZJ;
        Long lLJFF;
        C1113170exs c1113170exsLIZIZ2;
        C1113190exu c1113190exuLIZJ2;
        String strLIZ;
        C1113170exs c1113170exsLIZIZ3;
        C1113190exu c1113190exuLIZJ3;
        Long lLIZLLL;
        if (c1113160exr != null && (c1113170exsLIZIZ3 = c1113160exr.LIZIZ()) != null && (c1113190exuLIZJ3 = c1113170exsLIZIZ3.LIZJ()) != null && (lLIZLLL = c1113190exuLIZJ3.LIZLLL()) != null) {
            jLongValue = lLIZLLL.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue == 2) {
            if (c1113160exr == null || (c1113170exsLIZIZ2 = c1113160exr.LIZIZ()) == null || (c1113190exuLIZJ2 = c1113170exsLIZIZ2.LIZJ()) == null || (strLIZ = c1113190exuLIZJ2.LIZ()) == null) {
                return "";
            }
            return strLIZ;
        }
        if (c1113160exr != null && (c1113170exsLIZIZ = c1113160exr.LIZIZ()) != null && (c1113190exuLIZJ = c1113170exsLIZIZ.LIZJ()) != null && (lLJFF = c1113190exuLIZJ.LJFF()) != null) {
            long jLongValue2 = lLJFF.longValue();
            if (jLongValue2 != 0) {
                String str = new SimpleDateFormat("yyyy.MM.dd").format(new Date(jLongValue2 * 1000));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
        }
        return "";
    }

    public static String LIZIZ(C1113220exx c1113220exx) {
        long jLongValue;
        C1113170exs c1113170exsLIZIZ;
        C1113190exu c1113190exuLIZJ;
        Long lLJFF;
        C1113170exs c1113170exsLIZIZ2;
        C1113190exu c1113190exuLIZJ2;
        String strLIZ;
        C1113170exs c1113170exsLIZIZ3;
        C1113190exu c1113190exuLIZJ3;
        Long lLIZLLL;
        C1113160exr c1113160exr = c1113220exx.LIZLLL;
        if (c1113160exr != null && (c1113170exsLIZIZ3 = c1113160exr.LIZIZ()) != null && (c1113190exuLIZJ3 = c1113170exsLIZIZ3.LIZJ()) != null && (lLIZLLL = c1113190exuLIZJ3.LIZLLL()) != null) {
            jLongValue = lLIZLLL.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue == 2) {
            C1113160exr c1113160exr2 = c1113220exx.LIZLLL;
            if (c1113160exr2 == null || (c1113170exsLIZIZ2 = c1113160exr2.LIZIZ()) == null || (c1113190exuLIZJ2 = c1113170exsLIZIZ2.LIZJ()) == null || (strLIZ = c1113190exuLIZJ2.LIZ()) == null) {
                return "";
            }
            return strLIZ;
        }
        C1113160exr c1113160exr3 = c1113220exx.LIZLLL;
        if (c1113160exr3 != null && (c1113170exsLIZIZ = c1113160exr3.LIZIZ()) != null && (c1113190exuLIZJ = c1113170exsLIZIZ.LIZJ()) != null && (lLJFF = c1113190exuLIZJ.LJFF()) != null) {
            long jLongValue2 = lLJFF.longValue();
            if (jLongValue2 != 0) {
                String str = new SimpleDateFormat("yyyy.MM.dd").format(new Date(jLongValue2 * 1000));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
        }
        return "";
    }

    public static String LIZJ(C1113220exx c1113220exx, int i) {
        boolean z;
        List<C1113060exh> list;
        C1113060exh c1113060exh;
        String strLIZIZ;
        C1113060exh c1113060exh2;
        String strLIZIZ2;
        List<C1113060exh> list2 = c1113220exx.LIZIZ;
        if (list2 != null && (c1113060exh2 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null && (strLIZIZ2 = c1113060exh2.LIZIZ()) != null && strLIZIZ2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (list = c1113220exx.LIZIZ) == null || (c1113060exh = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || (strLIZIZ = c1113060exh.LIZIZ()) == null) {
            return "snssdk1128://mall/xtab";
        }
        return strLIZIZ;
    }

    public static String LJI(C1113220exx c1113220exx, int i) {
        boolean z;
        List<C1113060exh> list;
        C1113060exh c1113060exh;
        String strLIZ;
        C1113060exh c1113060exh2;
        String strLIZ2;
        List<C1113060exh> list2 = c1113220exx.LIZIZ;
        if (list2 != null && (c1113060exh2 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null && (strLIZ2 = c1113060exh2.LIZ()) != null && strLIZ2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (list = c1113220exx.LIZIZ) == null || (c1113060exh = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || (strLIZ = c1113060exh.LIZ()) == null) {
            return "top_unknow";
        }
        return strLIZ;
    }

    public static String LIZLLL(C1113220exx c1113220exx, int i, String defaultvalue) {
        C1113060exh c1113060exh;
        String strLJFF;
        Intrinsics.checkNotNullParameter(defaultvalue, "defaultvalue");
        List<C1113060exh> list = c1113220exx.LIZIZ;
        if (list != null && (c1113060exh = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (strLJFF = c1113060exh.LJFF()) != null) {
            return strLJFF;
        }
        return defaultvalue;
    }

    public static String LJ(C1113070exi c1113070exi, C1113220exx c1113220exx, int i) {
        C1113060exh c1113060exh;
        String strLIZJ;
        c1113070exi.getClass();
        List<C1113060exh> list = c1113220exx.LIZIZ;
        if (list == null || (c1113060exh = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || (strLIZJ = c1113060exh.LIZJ()) == null) {
            return "";
        }
        return strLIZJ;
    }
}
