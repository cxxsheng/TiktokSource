package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PJ {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01PJ)) {
            return false;
        }
        C01PJ c01pj = (C01PJ) obj;
        return this.LIZ == c01pj.LIZ && Intrinsics.areEqual(this.LIZIZ, c01pj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01pj.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxBaseEmojiWrapper(iconId=");
        sb.append(this.LIZ);
        sb.append(", localFilePath=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01PJ() {
        this(0, null, null);
    }

    public C01PJ(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
