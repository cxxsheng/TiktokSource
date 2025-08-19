package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.13Eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20019713Eq {
    public static final ConcurrentHashMap<String, C20019913Es> LIZ = new ConcurrentHashMap<>();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"==", "!=", "<>", ">=", "<=", ">", "<", "=", "&&", "||", "(", ")", " and ", " or ", "|", "&", "{", "}", "$"});

    public static boolean LIZIZ(String str) {
        Iterator<String> it = LIZIZ.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public static String LIZLLL(String str) {
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.trim((CharSequence) str).toString(), "$", "", false, 4, (Object) null);
        if (strReplace$default.length() >= 2 && StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "'", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strReplace$default, "'", false, 2, null)) {
            strReplace$default = strReplace$default.substring(1, strReplace$default.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strReplace$default, "substring(...)");
        }
        if (strReplace$default.length() >= 2 && StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "(", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strReplace$default, ")", false, 2, null)) {
            strReplace$default = strReplace$default.substring(1, strReplace$default.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strReplace$default, "substring(...)");
        }
        if (strReplace$default.length() >= 2 && StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "{", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strReplace$default, "}", false, 2, null)) {
            String strSubstring = strReplace$default.substring(1, strReplace$default.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return strReplace$default;
    }

    public static C20019913Es LIZ(String filter) {
        List<String> list = C20019813Er.LJFF;
        Intrinsics.checkNotNullParameter(filter, "filter");
        String strLIZLLL = LIZLLL(filter);
        String str = "";
        int i = -1;
        for (String str2 : C20019813Er.LJFF) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZLLL, str2, 0, false, 6, (Object) null);
            if (iIndexOf$default != -1 && (i == -1 || iIndexOf$default < i)) {
                i = iIndexOf$default;
                str = str2;
            }
        }
        Number numberLIZJ = null;
        if (i != -1) {
            String strSubstring = strLIZLLL.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strLIZLLL2 = LIZLLL(strSubstring);
            String strSubstring2 = strLIZLLL.substring(i + str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strLIZLLL3 = LIZLLL(strSubstring2);
            if (strLIZLLL2.length() > 0 && strLIZLLL3.length() > 0) {
                C20020013Et c20020013Et = new C20020013Et(str, strLIZLLL2, strLIZLLL3);
                C20019913Es c20019913EsLIZ = LIZ(LIZLLL(c20020013Et.LIZIZ));
                C20019913Es c20019913EsLIZ2 = LIZ(LIZLLL(c20020013Et.LIZJ));
                if (c20019913EsLIZ != null && c20019913EsLIZ2 != null) {
                    return new C20019813Er(filter, c20020013Et.LIZ, c20019913EsLIZ, c20019913EsLIZ2);
                }
            }
        }
        List<String> list2 = C20019513Eo.LJI;
        String strLIZLLL4 = LIZLLL(filter);
        Iterator<String> it = C20019513Eo.LJI.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZLLL4, (CharSequence) next, false, 2, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZLLL4, new String[]{next}, false, 0, 6, (Object) null);
                if (next != null && listSplit$default != null && listSplit$default.size() == 2) {
                    String strLIZLLL5 = LIZLLL((String) listSplit$default.get(0));
                    String strLIZLLL6 = LIZLLL((String) listSplit$default.get(1));
                    if (LIZIZ(strLIZLLL5) && LIZIZ(strLIZLLL6)) {
                        if (C20019513Eo.LJII.contains(next)) {
                            numberLIZJ = C620002Nf.LIZJ(strLIZLLL6);
                        }
                        return new C20019513Eo(strLIZLLL4, next, strLIZLLL5, strLIZLLL6, numberLIZJ);
                    }
                }
            }
        }
        String strLIZLLL7 = LIZLLL(filter);
        if (!StringsKt__StringsJVMKt.equals(strLIZLLL7, "false", true) && !StringsKt__StringsJVMKt.equals(strLIZLLL7, "true", true) && !Intrinsics.areEqual(strLIZLLL7, "0") && !Intrinsics.areEqual(strLIZLLL7, ProfileManager.VERSION)) {
            return null;
        }
        return new C20019913Es(strLIZLLL7);
    }

    public static boolean LIZJ(String str, C19948512ue c19948512ue) {
        if (str != null) {
            ConcurrentHashMap<String, C20019913Es> concurrentHashMap = LIZ;
            C20019913Es c20019913EsLIZ = concurrentHashMap.get(str);
            if (c20019913EsLIZ == null) {
                c20019913EsLIZ = LIZ(str);
                if (c20019913EsLIZ == null) {
                    c20019913EsLIZ = new C20019913Es(str);
                }
                concurrentHashMap.put(str, c20019913EsLIZ);
            }
            return c20019913EsLIZ.LIZ(c19948512ue);
        }
        return true;
    }
}
