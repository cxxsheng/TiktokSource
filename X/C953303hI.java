package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C953303hI {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C953303hI)) {
            return false;
        }
        C953303hI c953303hI = (C953303hI) obj;
        return Intrinsics.areEqual(this.LIZ, c953303hI.LIZ) && this.LIZIZ == c953303hI.LIZIZ && this.LIZJ == c953303hI.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecialFollowModel(uid=");
        sb.append(this.LIZ);
        sb.append(", specialFollowStatus=");
        sb.append(this.LIZIZ);
        sb.append(", fromAction=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C953303hI(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
