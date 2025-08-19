package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960430azW {
    public final String LIZ;
    public final int LIZIZ;

    public C960430azW() {
        this(null, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960430azW) {
            return CheckNpe.checkEqual(((C960430azW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ErrorParam:%s,%s", LIZ());
    }

    public C960430azW(String msg, int i) {
        int i2;
        msg = (i & 1) != 0 ? "" : msg;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
        this.LIZIZ = i2;
    }
}
