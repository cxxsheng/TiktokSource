package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B01, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B01 {
    public static final C1B01 LIZIZ = new C1B01("timeout");
    public static final C1B01 LIZJ = new C1B01("conflict");
    public static final C1B01 LIZLLL = new C1B01("cancel");
    public static final C1B01 LJ = new C1B01("consumed");
    public static final C1B01 LJFF = new C1B01("detach");
    public static final C1B01 LJI = new C1B01("show_error");
    public static final C1B01 LJII = new C1B01("track_change");
    public final String LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DismissReason[");
        sb.append(this.LIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1B01(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = reason;
    }

    public final boolean equals(Object obj) {
        C1B01 c1b01;
        String str = null;
        if ((obj instanceof C1B01) && (c1b01 = (C1B01) obj) != null) {
            str = c1b01.LIZ;
        }
        return Intrinsics.areEqual(str, this.LIZ);
    }
}
