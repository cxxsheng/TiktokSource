package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703270RbW {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C703270RbW)) {
            return false;
        }
        C703270RbW c703270RbW = (C703270RbW) obj;
        return Intrinsics.areEqual(this.LIZ, c703270RbW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c703270RbW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c703270RbW.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConcatIntermediateProduct(concatIntermediateVideoPath=");
        sb.append(this.LIZ);
        sb.append(", concatIntermediateAudioPath=");
        sb.append(this.LIZIZ);
        sb.append(", dirName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C703270RbW(String str, String str2, String dirName) {
        Intrinsics.checkNotNullParameter(dirName, "dirName");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = dirName;
    }
}
