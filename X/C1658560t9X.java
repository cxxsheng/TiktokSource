package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t9X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658560t9X {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1658560t9X)) {
            return false;
        }
        C1658560t9X c1658560t9X = (C1658560t9X) obj;
        return this.LIZ == c1658560t9X.LIZ && this.LIZIZ == c1658560t9X.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1658560t9X.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryMobParams(fromIndex=");
        sb.append(this.LIZ);
        sb.append(", currentIndex=");
        sb.append(this.LIZIZ);
        sb.append(", folderId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1658560t9X() {
        this(-1, -1, null);
    }

    public C1658560t9X(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
