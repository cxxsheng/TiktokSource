package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2132508Gy {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("notice_list_v2")
    public List<? extends BaseNotice> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2132508Gy)) {
            return false;
        }
        C2132508Gy c2132508Gy = (C2132508Gy) obj;
        return this.LIZ == c2132508Gy.LIZ && Intrinsics.areEqual(this.LIZIZ, c2132508Gy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2132508Gy.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<? extends BaseNotice> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeBatchDetailResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<BaseNotice> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C2132508Gy() {
        this(0, "", null);
    }

    public C2132508Gy(int i, String str, List<? extends BaseNotice> list) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
