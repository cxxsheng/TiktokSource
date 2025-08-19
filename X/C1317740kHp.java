package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317740kHp {

    @SerializedName("toast")
    public final List<C1317690kHk> LIZ;

    @SerializedName("weak_notice_video")
    public final List<C1317690kHk> LIZIZ;

    @SerializedName("notice_video")
    public final List<C1317690kHk> LIZJ;

    @SerializedName("on_time_video")
    public final List<C1317690kHk> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1317740kHp)) {
            return false;
        }
        C1317740kHp c1317740kHp = (C1317740kHp) obj;
        return Intrinsics.areEqual(this.LIZ, c1317740kHp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1317740kHp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1317740kHp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1317740kHp.LIZLLL);
    }

    public final int hashCode() {
        List<C1317690kHk> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C1317690kHk> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1317690kHk> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C1317690kHk> list4 = this.LIZLLL;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionWeekLimit(toast=");
        sb.append(this.LIZ);
        sb.append(", weakNoticeVideo=");
        sb.append(this.LIZIZ);
        sb.append(", noticeVideo=");
        sb.append(this.LIZJ);
        sb.append(", onTimeVideo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1317690kHk> LIZ() {
        return this.LIZJ;
    }

    public final List<C1317690kHk> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C1317690kHk> LIZJ() {
        return this.LIZ;
    }

    public C1317740kHp() {
        this(null, null, null, null);
    }

    public C1317740kHp(List<C1317690kHk> list, List<C1317690kHk> list2, List<C1317690kHk> list3, List<C1317690kHk> list4) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
    }
}
