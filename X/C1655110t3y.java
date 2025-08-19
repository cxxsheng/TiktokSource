package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655110t3y {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public Integer LJFF;
    public long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1655110t3y)) {
            return false;
        }
        C1655110t3y c1655110t3y = (C1655110t3y) obj;
        return Intrinsics.areEqual(this.LIZ, c1655110t3y.LIZ) && this.LIZIZ == c1655110t3y.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1655110t3y.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryPageSelectedParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", wrappedAwemeId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1655110t3y(String str, Aweme aweme, int i) {
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
