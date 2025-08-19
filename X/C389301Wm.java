package X;

import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleV2Config;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C389301Wm {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String enterFrom, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Lazy lazy = SearchInputStyleV2Config.LIZ;
        Lazy lazy2 = SearchInputStyleV2Config.LIZIZ;
        if (lazy2.getValue() != null) {
            C389401Wn c389401Wn = (C389401Wn) lazy2.getValue();
            Intrinsics.checkNotNull(c389401Wn);
            List<C389201Wl> listLIZ = c389401Wn.LIZ();
            if (listLIZ == null || !listLIZ.isEmpty()) {
                C389401Wn c389401Wn2 = (C389401Wn) lazy2.getValue();
                Intrinsics.checkNotNull(c389401Wn2);
                List<C389201Wl> listLIZ2 = c389401Wn2.LIZ();
                if (listLIZ2 != null) {
                    Iterator<T> it = listLIZ2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C389201Wl) next).LIZJ(), enterFrom)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C389201Wl c389201Wl = (C389201Wl) next;
                    if (c389201Wl != null) {
                        if (str != null && str.length() != 0) {
                            List<String> listLIZ3 = c389201Wl.LIZ();
                            if (listLIZ3 != null && !listLIZ3.isEmpty()) {
                                return c389201Wl.LIZ().contains(str);
                            }
                            List<String> listLIZIZ = c389201Wl.LIZIZ();
                            if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                                return !c389201Wl.LIZIZ().contains(str);
                            }
                            return true;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
