package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197432126h extends C12A3 {
    public final String LIZ;
    public final C126Z LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C197432126h)) {
            return false;
        }
        C197432126h c197432126h = (C197432126h) obj;
        return Intrinsics.areEqual(this.LIZ, c197432126h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c197432126h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c197432126h.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C126Z c126z = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c126z == null ? 0 : c126z.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateUnlimitedPlayInfo(source=");
        sb.append(this.LIZ);
        sb.append(", enjoyPlayInfo=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C197432126h(String source, C126Z c126z, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = c126z;
        this.LIZJ = str;
    }
}
