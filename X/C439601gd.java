package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C439601gd {
    public final List<Aweme> LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C439601gd)) {
            return false;
        }
        C439601gd c439601gd = (C439601gd) obj;
        return Intrinsics.areEqual(this.LIZ, c439601gd.LIZ) && this.LIZIZ == c439601gd.LIZIZ && this.LIZJ == c439601gd.LIZJ && this.LIZLLL == c439601gd.LIZLLL && Intrinsics.areEqual(this.LJ, c439601gd.LJ);
    }

    public final int hashCode() {
        List<Aweme> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        int i = ((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecCompilationFlatMapRes(awemeList=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", statusMsg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C439601gd() {
        this(new ArrayList(), 0L, 0, 0, "");
    }

    public C439601gd(List<Aweme> list, long j, int i, int i2, String str) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
    }
}
