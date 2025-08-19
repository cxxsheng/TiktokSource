package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721450umy extends AbstractC1721480un1 {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1721450umy)) {
            return false;
        }
        C1721450umy c1721450umy = (C1721450umy) obj;
        return Intrinsics.areEqual(this.LIZ, c1721450umy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1721450umy.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Both(video=");
        sb.append(this.LIZ);
        sb.append(", audio=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1721450umy() {
        this(Integer.valueOf(R.drawable.im_ic_titlebar_video), Integer.valueOf(R.drawable.im_ic_titlebar_audio));
    }

    public C1721450umy(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
