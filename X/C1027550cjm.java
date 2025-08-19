package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027550cjm {
    public String LIZ;
    public long LIZIZ;

    public final boolean LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(this.LIZ, type) && System.currentTimeMillis() - this.LIZIZ <= 1000) {
            return false;
        }
        this.LIZ = type;
        this.LIZIZ = System.currentTimeMillis();
        return true;
    }
}
