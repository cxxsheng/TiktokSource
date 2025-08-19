package com.bytedance.android.ec.hybrid.list.holder;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PreloadStatus {
    public final String LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadStatus)) {
            return false;
        }
        PreloadStatus preloadStatus = (PreloadStatus) obj;
        return Intrinsics.areEqual(this.LIZ, preloadStatus.LIZ) && this.LIZIZ == preloadStatus.LIZIZ && this.LIZJ == preloadStatus.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        return ((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadStatus(scheme=");
        sb.append(this.LIZ);
        sb.append(", isNativeCard=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PreloadStatus(String str, boolean z, long j) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = j;
    }
}
