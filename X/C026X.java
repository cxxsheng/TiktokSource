package X;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.026X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C026X<VALUE> {
    public final C026Y<VALUE> LIZ = new C026Y<>();

    public final VALUE LIZIZ(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trimStart(str, '/'), new char[]{'/'}, false, 0, 6, (Object) null);
        C026W c026w = new C026W();
        LIZJ(listSplit$default, 0, this.LIZ, c026w);
        C026Y<T> c026y = c026w.LIZ;
        if (c026y != 0) {
            return c026y.LIZJ;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Object obj, String str) {
        C026Y<VALUE> c026y = this.LIZ;
        for (Object obj2 : StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trimStart(str, '/'), new char[]{'/'}, false, 0, 6, (Object) null)) {
            C026Y<VALUE> c026y2 = (C026Y) ((LinkedHashMap) c026y.LIZ).get(obj2);
            if (c026y2 == null) {
                c026y2 = new C026Y<>();
                c026y.LIZ.put(obj2, c026y2);
            }
            c026y = c026y2;
        }
        c026y.LIZJ = obj;
        c026y.LIZLLL = true;
        c026y.LIZIZ = str;
    }

    public static void LIZJ(List list, int i, C026Y c026y, C026W c026w) {
        if (c026w.LIZ != null) {
            return;
        }
        if (i == list.size()) {
            if (c026y.LIZLLL) {
                c026w.LIZ = c026y;
                return;
            }
            return;
        }
        C026Y c026y2 = (C026Y) ((LinkedHashMap) c026y.LIZ).get(list.get(i));
        if (c026y2 != null) {
            LIZJ(list, i + 1, c026y2, c026w);
        }
        C026Y c026y3 = (C026Y) ((LinkedHashMap) c026y.LIZ).get("*");
        if (c026y3 != null) {
            LIZJ(list, i + 1, c026y3, c026w);
        }
        C026Y<T> c026y4 = (C026Y) ((LinkedHashMap) c026y.LIZ).get("**");
        if (c026y4 != 0 && c026w.LIZ == null) {
            c026w.LIZ = c026y4;
        }
    }
}
