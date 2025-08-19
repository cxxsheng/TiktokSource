package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208261BOb {
    public final C1BOX LIZ;

    public final String LIZ() {
        return this.LIZ.LIZIZ();
    }

    public C2208261BOb(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = new C1BOX(data);
    }

    public final boolean LIZIZ(String str) {
        for (Object obj : this.LIZ.LJ()) {
            if (Intrinsics.areEqual(((C1BNK) obj).LIZLLL(), str)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}
