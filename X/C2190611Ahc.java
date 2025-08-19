package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ahc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2190611Ahc implements InterfaceC411250Fxg {
    public final String LIZ;

    @Override // X.InterfaceC411250Fxg
    public final String getId() {
        return this.LIZ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C2190611Ahc(String entityId) {
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        this.LIZ = entityId;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2190611Ahc)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZ, ((C2190611Ahc) obj).LIZ);
    }
}
