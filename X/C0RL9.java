package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RL9, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RL9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RL9)) {
            return false;
        }
        C0RL9 c0rl9 = (C0RL9) obj;
        return Intrinsics.areEqual(this.LIZ, c0rl9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rl9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0rl9.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundMediaData(videoPath=");
        sb.append(this.LIZ);
        sb.append(", audioPath=");
        sb.append(this.LIZIZ);
        sb.append(", videoOriginPath=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0RL9(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
