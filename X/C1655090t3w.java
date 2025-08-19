package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655090t3w {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1655090t3w)) {
            return false;
        }
        C1655090t3w c1655090t3w = (C1655090t3w) obj;
        return Intrinsics.areEqual(this.LIZ, c1655090t3w.LIZ) && this.LIZIZ == c1655090t3w.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1655090t3w.LIZJ) && this.LIZLLL == c1655090t3w.LIZLLL;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryListPageSelectedParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", wrappedAwemeId=");
        sb.append(this.LIZJ);
        sb.append(", isSelected=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1655090t3w(int i, Aweme aweme, String str, boolean z) {
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = z;
    }
}
