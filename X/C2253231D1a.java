package X;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253231D1a extends C1D0Z implements C1D24 {
    public final C1D2C a;
    public final Set<String> b;

    @Override // X.C1D24
    public final C1D2C getUserData() {
        return this.a;
    }

    @Override // X.C1D24
    public final boolean LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.b.contains(id);
    }

    @Override // X.C1D24
    public final void LJL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.b.add(id);
    }

    public C2253231D1a(C1D2C data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        this.b = new LinkedHashSet();
    }
}
