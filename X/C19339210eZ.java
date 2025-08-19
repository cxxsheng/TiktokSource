package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19339210eZ {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19339210eZ)) {
            return false;
        }
        C19339210eZ c19339210eZ = (C19339210eZ) obj;
        return Intrinsics.areEqual(this.LIZ, c19339210eZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19339210eZ.LIZIZ) && this.LIZJ == c19339210eZ.LIZJ && this.LIZLLL == c19339210eZ.LIZLLL && Intrinsics.areEqual(this.LJ, c19339210eZ.LJ) && Intrinsics.areEqual(this.LJFF, c19339210eZ.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockUserRequestModel(uid=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", blockType=");
        sb.append(this.LIZJ);
        sb.append(", source=");
        sb.append(this.LIZLLL);
        sb.append(", from=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19339210eZ(String str, String str2, int i, int i2, String str3) {
        this(str, str2, i, i2, str3, null);
    }

    public C19339210eZ(String uid, String secUid, int i, int i2, String from, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = uid;
        this.LIZIZ = secUid;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = from;
        this.LJFF = str;
    }
}
