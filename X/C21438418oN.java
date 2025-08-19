package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18oN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21438418oN {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21438418oN)) {
            return false;
        }
        C21438418oN c21438418oN = (C21438418oN) obj;
        return Intrinsics.areEqual(this.LIZ, c21438418oN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21438418oN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21438418oN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21438418oN.LIZLLL) && Intrinsics.areEqual(this.LJ, c21438418oN.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoUploadConfig(accessKey=");
        sb.append(this.LIZ);
        sb.append(", secretKey=");
        sb.append(this.LIZIZ);
        sb.append(", secretToken=");
        sb.append(this.LIZJ);
        sb.append(", spaceName=");
        sb.append(this.LIZLLL);
        sb.append(", videoUploadExtra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21438418oN(String accessKey, String secretKey, String secretToken, String spaceName, String str) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(secretToken, "secretToken");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        this.LIZ = accessKey;
        this.LIZIZ = secretKey;
        this.LIZJ = secretToken;
        this.LIZLLL = spaceName;
        this.LJ = str;
    }
}
