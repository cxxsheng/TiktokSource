package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.01QA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QA {

    @SerializedName("contribution_template_list")
    public List<C1836010xlk> LIZ;

    @SerializedName("business_info_url")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<C1836010xlk> LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the showDataStructList ");
        List<C1836010xlk> list = this.LIZ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" businessWeeklyUrl ");
        sb.append(this.LIZIZ);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }
}
