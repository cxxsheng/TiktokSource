package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020M {

    @SerializedName("pre_resume_time")
    public final Long LIZ;

    @SerializedName("unexposed_item_type")
    public final List<String> LIZIZ;

    @SerializedName("unexposed_id")
    public final List<String> LIZJ;

    @SerializedName("page_name")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C020M)) {
            return false;
        }
        C020M c020m = (C020M) obj;
        return Intrinsics.areEqual(this.LIZ, c020m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c020m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c020m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c020m.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GulExposureForPitaya(preExposureTime=");
        sb.append(this.LIZ);
        sb.append(", unExposureItemType=");
        sb.append(this.LIZIZ);
        sb.append(", unExposureId=");
        sb.append(this.LIZJ);
        sb.append(", pageName=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C020M() {
        this(null, null, null, null);
    }

    public C020M(Long l, List<String> list, List<String> list2, String str) {
        this.LIZ = l;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = str;
    }
}
