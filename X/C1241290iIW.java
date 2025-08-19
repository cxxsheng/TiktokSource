package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0iIW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241290iIW {
    public final C1241300iIX LIZ = new C1241300iIX("head");
    public final List<C01XH> LIZIZ = new ArrayList();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickLink(header=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String str, C01XH c01xh) {
        boolean z;
        String strDropLast = str;
        if (StringsKt___StringsKt.last(strDropLast) == '*') {
            strDropLast = StringsKt___StringsKt.dropLast(strDropLast, 1);
            z = true;
        } else {
            z = false;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(strDropLast, "*", "", false, 4, (Object) null), new String[]{"/"}, false, 0, 6, (Object) null);
        if ((!listSplit$default.isEmpty()) && ((CharSequence) listSplit$default.get(listSplit$default.size() - 1)).length() == 0) {
            listSplit$default = CollectionsKt___CollectionsKt.dropLast(listSplit$default, 1);
        }
        C1241300iIX c1241300iIXLIZJ = LIZJ(this.LIZ, listSplit$default, 0);
        c1241300iIXLIZJ.LIZJ = c01xh;
        c1241300iIXLIZJ.LIZLLL = z;
        ((ArrayList) this.LIZIZ).add(c01xh);
    }

    public static C1241300iIX LIZIZ(C1241300iIX c1241300iIX, List list, int i) {
        Map<String, C1241300iIX> map;
        C1241300iIX c1241300iIX2;
        if (list.size() <= i) {
            return c1241300iIX;
        }
        Map<String, C1241300iIX> map2 = c1241300iIX.LIZIZ;
        C1241300iIX c1241300iIXLIZIZ = null;
        if ((((map2 == null || (c1241300iIX2 = map2.get(list.get(i))) == null) && ((map = c1241300iIX.LIZIZ) == null || (c1241300iIX2 = map.get("#dynamic#")) == null)) || (c1241300iIXLIZIZ = LIZIZ(c1241300iIX2, list, i + 1)) == null) && c1241300iIX.LIZLLL) {
            return c1241300iIX;
        }
        return c1241300iIXLIZIZ;
    }

    public static C1241300iIX LIZJ(C1241300iIX c1241300iIX, List list, int i) {
        C1241300iIX c1241300iIX2;
        if (list.size() <= i) {
            return c1241300iIX;
        }
        String str = (String) list.get(i);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "{", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null)) {
            str = "#dynamic#";
        }
        Map<String, C1241300iIX> map = c1241300iIX.LIZIZ;
        if (map == null || (c1241300iIX2 = map.get(str)) == null) {
            c1241300iIX2 = new C1241300iIX(str);
            if (c1241300iIX.LIZIZ == null) {
                c1241300iIX.LIZIZ = new HashMap(4);
            }
            Map<String, C1241300iIX> map2 = c1241300iIX.LIZIZ;
            if (map2 != null) {
                map2.put(str, c1241300iIX2);
            }
        }
        return LIZJ(c1241300iIX2, list, i + 1);
    }
}
