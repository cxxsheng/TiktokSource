package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758450vke {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758450vke)) {
            return false;
        }
        C1758450vke c1758450vke = (C1758450vke) obj;
        return this.LIZ == c1758450vke.LIZ && Intrinsics.areEqual(this.LIZIZ, c1758450vke.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OneStageRewardInfo(oneStageAmount=");
        sb.append(this.LIZ);
        sb.append(", postDoneExtra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758450vke() {
        this(0, null);
    }

    public C1758450vke(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
