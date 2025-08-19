package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329570kau {
    public Integer LIZ;
    public String LIZIZ;
    public long LIZJ;
    public View.OnClickListener LIZLLL;

    public C1329570kau() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1329570kau)) {
            return false;
        }
        C1329570kau c1329570kau = (C1329570kau) obj;
        return Intrinsics.areEqual(this.LIZ, c1329570kau.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1329570kau.LIZIZ) && this.LIZJ == c1329570kau.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1329570kau.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        View.OnClickListener onClickListener = this.LIZLLL;
        return i + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AttrState(verifyId=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", displayCount=");
        sb.append(this.LIZJ);
        sb.append(", click=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1329570kau(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 0L;
        this.LIZLLL = null;
    }
}
