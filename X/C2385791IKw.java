package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385791IKw {
    public boolean LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;

    public C2385791IKw() {
        this(null);
    }

    public C2385791IKw(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.LIZ = false;
        this.LIZIZ = arrayList;
        this.LIZJ = arrayList2;
    }

    public final C1097050eXs LIZ(C2385751IKs interactionInfo) {
        Object next;
        Intrinsics.checkNotNullParameter(interactionInfo, "interactionInfo");
        String str = (String) CollectionsKt___CollectionsKt.lastOrNull((List) this.LIZIZ);
        if (str == null) {
            return new C1097050eXs("_no_report_before", Long.MAX_VALUE);
        }
        Iterator<T> it = interactionInfo.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1097050eXs) next).LIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1097050eXs c1097050eXs = (C1097050eXs) next;
        if (c1097050eXs != null) {
            return c1097050eXs;
        }
        return new C1097050eXs(str, Long.MAX_VALUE);
    }

    public final C1097050eXs LIZIZ(C2385751IKs interactionInfo) {
        Object next;
        Intrinsics.checkNotNullParameter(interactionInfo, "interactionInfo");
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ);
        if (str == null) {
            return new C1097050eXs("_no_report_before", Long.MAX_VALUE);
        }
        Iterator<T> it = interactionInfo.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1097050eXs) next).LIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1097050eXs c1097050eXs = (C1097050eXs) next;
        if (c1097050eXs != null) {
            return c1097050eXs;
        }
        return new C1097050eXs(str, Long.MAX_VALUE);
    }
}
