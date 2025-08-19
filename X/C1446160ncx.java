package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ncx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446160ncx {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (str != null && str.length() > 0) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C0ACJ) next).b, str)) {
                    if (next != null && (!(list instanceof Collection) || !list.isEmpty())) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(((C0ACJ) it2.next()).b, str)) {
                                if (!Intrinsics.areEqual(str, "uhd") || C1447490nf6.LIZ.getValue().booleanValue()) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
