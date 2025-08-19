package X;

import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QX5, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QX5 {

    @SerializedName("intro_change_frequency")
    public final double LIZ;

    @SerializedName("intro_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QX5)) {
            return false;
        }
        C0QX5 c0qx5 = (C0QX5) obj;
        return Double.compare(this.LIZ, c0qx5.LIZ) == 0 && Intrinsics.areEqual(this.LIZIZ, c0qx5.LIZIZ);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZ);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("F2fInnerIntro(introChangeFrequency=");
        sb.append(this.LIZ);
        sb.append(", introList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final double LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C0QX5() {
        this(3.0d, CollectionsKt__CollectionsKt.mutableListOf(ApplicationHolder.getApplication().getString(R.string.__res_0x7f112c9a), "面对面一起抖，就能添加对方为抖音朋友哦..."));
    }

    public C0QX5(double d, List<String> list) {
        this.LIZ = d;
        this.LIZIZ = list;
    }
}
