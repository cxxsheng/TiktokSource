package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Orb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C636800Orb {
    public final String LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        C636800Orb c636800Orb;
        String str = this.LIZ;
        String str2 = null;
        if ((obj instanceof C636800Orb) && (c636800Orb = (C636800Orb) obj) != null) {
            str2 = c636800Orb.LIZ;
        }
        return Intrinsics.areEqual(str, str2);
    }

    public C636800Orb(String id, String path) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = id;
        this.LIZIZ = path;
    }
}
