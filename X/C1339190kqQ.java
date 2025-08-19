package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339190kqQ {
    public final Music LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;

    public C1339190kqQ() {
        this(null, null, null, false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1339190kqQ)) {
            return false;
        }
        C1339190kqQ c1339190kqQ = (C1339190kqQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1339190kqQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1339190kqQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1339190kqQ.LIZJ) && this.LIZLLL == c1339190kqQ.LIZLLL;
    }

    public final int hashCode() {
        Music music = this.LIZ;
        int iHashCode = (music == null ? 0 : music.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicChartItem(music=");
        sb.append(this.LIZ);
        sb.append(", heat=");
        sb.append(this.LIZIZ);
        sb.append(", rank=");
        sb.append(this.LIZJ);
        sb.append(", isPlaceHolder=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1339190kqQ(Music music, Integer num, Integer num2, boolean z, int i) {
        music = (i & 1) != 0 ? null : music;
        num = (i & 2) != 0 ? null : num;
        num2 = (i & 4) != 0 ? null : num2;
        z = (i & 8) != 0 ? false : z;
        this.LIZ = music;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = z;
    }
}
