package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539950Kzm {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C539950Kzm)) {
            return false;
        }
        C539950Kzm c539950Kzm = (C539950Kzm) obj;
        return this.LIZ == c539950Kzm.LIZ && Intrinsics.areEqual(this.LIZIZ, c539950Kzm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c539950Kzm.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraInfo(coverSource=");
        sb.append(this.LIZ);
        sb.append(", photoFrom=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C539950Kzm() {
        this(0, "", "");
    }

    public C539950Kzm(int i, String photoFrom, String str) {
        Intrinsics.checkNotNullParameter(photoFrom, "photoFrom");
        this.LIZ = i;
        this.LIZIZ = photoFrom;
        this.LIZJ = str;
    }
}
