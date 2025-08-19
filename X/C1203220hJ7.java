package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.t2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203220hJ7 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName(alternate = {"queryTemplate"}, value = "query_template")
    public final String LIZIZ;

    @SerializedName(alternate = {"detailList"}, value = "detail_list")
    public final List<t2> LIZJ;
    public Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1203220hJ7)) {
            return false;
        }
        C1203220hJ7 c1203220hJ7 = (C1203220hJ7) obj;
        return Intrinsics.areEqual(this.LIZ, c1203220hJ7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1203220hJ7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1203220hJ7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1203220hJ7.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<t2> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requirement(title=");
        sb.append(this.LIZ);
        sb.append(", queryTemplate=");
        sb.append(this.LIZIZ);
        sb.append(", detailList=");
        sb.append(this.LIZJ);
        sb.append(", selectedDetailIndex=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<t2> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1203220hJ7() {
        this(null, null, null, null);
    }

    public C1203220hJ7(String str, String str2, List<t2> list, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = num;
    }
}
