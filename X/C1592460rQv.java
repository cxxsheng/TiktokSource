package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592460rQv extends C1594080rTX {
    public final int LIZJ;
    public final Map<String, Object> LIZLLL;
    public final List<C1620110s9W> LJ;

    @Override // X.C1594080rTX
    public final Object LIZJ() {
        return Integer.valueOf(this.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1592460rQv(boolean z, List list, Map statusMap, int i) {
        super(Integer.valueOf(i), z);
        Intrinsics.checkNotNullParameter(statusMap, "statusMap");
        this.LIZJ = i;
        this.LIZLLL = statusMap;
        this.LJ = list;
    }
}
