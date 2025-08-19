package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019570cWu {

    @SerializedName("full_lazy_view_list")
    public final List<String> LIZ;

    @SerializedName("half_lazy_view_list")
    public final List<String> LIZIZ;

    @SerializedName("lazy_max_time")
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1019570cWu)) {
            return false;
        }
        C1019570cWu c1019570cWu = (C1019570cWu) obj;
        return Intrinsics.areEqual(this.LIZ, c1019570cWu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1019570cWu.LIZIZ) && this.LIZJ == c1019570cWu.LIZJ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiViewLazyLoadConfig(fullViewList=");
        sb.append(this.LIZ);
        sb.append(", halfViewList=");
        sb.append(this.LIZIZ);
        sb.append(", lazyTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public C1019570cWu() {
        this(new ArrayList(), new ArrayList(), PageSessionHandleDelay.DEFAULT);
    }

    public C1019570cWu(List<String> list, List<String> list2, long j) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = j;
    }
}
