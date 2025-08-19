package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572400MQh extends AbstractC1123630fEk {
    public final List<C0LUG<?>> LIZJ;
    public final C572430MQk LIZLLL;

    public C572400MQh() {
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C572400MQh(String pageName, List list, C572430MQk c572430MQk, Map map, int i) {
        c572430MQk = (i & 4) != 0 ? null : c572430MQk;
        map = (i & 8) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        super(pageName, map);
        this.LIZJ = list;
        this.LIZLLL = c572430MQk;
    }
}
