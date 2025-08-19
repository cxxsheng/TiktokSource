package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767000Tw7 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C767000Tw7)) {
            return false;
        }
        C767000Tw7 c767000Tw7 = (C767000Tw7) obj;
        return Intrinsics.areEqual(this.LIZ, c767000Tw7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c767000Tw7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c767000Tw7.LIZJ);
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
        sb.append("CanvasBackgroundParams(filePath=");
        sb.append(this.LIZ);
        sb.append(", topColor=");
        sb.append(this.LIZIZ);
        sb.append(", bottomColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C767000Tw7() {
        this(null, null, null);
    }

    public C767000Tw7(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
