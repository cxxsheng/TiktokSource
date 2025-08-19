package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYZ {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYZ)) {
            return false;
        }
        C0CYZ c0cyz = (C0CYZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyz.LIZ) && this.LIZIZ == c0cyz.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0cyz.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkEntity(extraParamStr=");
        sb.append(this.LIZ);
        sb.append(", feedRefreshMax=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CYZ(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
