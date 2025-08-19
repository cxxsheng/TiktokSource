package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19vR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21737019vR {
    public final byte[] LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C21737019vR() {
        this(0, 0, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C21737019vR.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.olive_decoder.mpf.MpfItem");
        }
        C21737019vR c21737019vR = (C21737019vR) obj;
        return Arrays.equals(this.LIZ, c21737019vR.LIZ) && this.LIZIZ == c21737019vR.LIZIZ && this.LIZJ == c21737019vR.LIZJ;
    }

    public final int hashCode() {
        return (((Arrays.hashCode(this.LIZ) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MpfItem(typeCode=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", offset=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21737019vR(int i, int i2, int i3) {
        byte[] typeCode;
        if ((i3 & 1) != 0) {
            typeCode = C1HW1.LJIIIZ;
        } else {
            typeCode = null;
        }
        i = (i3 & 2) != 0 ? 0 : i;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        Intrinsics.checkNotNullParameter(typeCode, "typeCode");
        this.LIZ = typeCode;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
