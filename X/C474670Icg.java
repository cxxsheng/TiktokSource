package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Icg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474670Icg {
    public final String LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C474670Icg)) {
            return false;
        }
        C474670Icg c474670Icg = (C474670Icg) obj;
        return Intrinsics.areEqual(this.LIZ, c474670Icg.LIZ) && this.LIZIZ == c474670Icg.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QRDecodeResult(qrText=");
        sb.append(this.LIZ);
        sb.append(", decodeDuration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C474670Icg(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
