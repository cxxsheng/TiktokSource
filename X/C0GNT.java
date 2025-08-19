package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GNT implements C0GK2 {
    public final List<C0GNQ> LIZ;

    public C0GNT(String pathName) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        this.LIZ = new ArrayList();
    }

    @Override // X.C0GK2
    public final void param(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((ArrayList) this.LIZ).add(new C0GNQ(key, String.valueOf(i)));
    }

    @Override // X.C0GK2
    public final void param(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((ArrayList) this.LIZ).add(new C0GNQ(key, String.valueOf(j)));
    }

    @Override // X.C0GK2
    public final void param(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((ArrayList) this.LIZ).add(new C0GNQ(key, value));
    }
}
