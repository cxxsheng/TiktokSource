package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C439001gX {

    @SerializedName("related_query_list")
    public final List<C1008403qB> LIZ;

    @SerializedName("need_upload_image")
    public final boolean LIZIZ;

    @SerializedName("log_pb")
    public final LogPbBean LIZJ;

    @SerializedName("log_id")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C439001gX)) {
            return false;
        }
        C439001gX c439001gX = (C439001gX) obj;
        return Intrinsics.areEqual(this.LIZ, c439001gX.LIZ) && this.LIZIZ == c439001gX.LIZIZ && Intrinsics.areEqual(this.LIZJ, c439001gX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c439001gX.LIZLLL);
    }

    public final int hashCode() {
        List<C1008403qB> list = this.LIZ;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        LogPbBean logPbBean = this.LIZJ;
        int iHashCode2 = (iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRSResponseData(relatedQueryList=");
        sb.append(this.LIZ);
        sb.append(", needUploadImage=");
        sb.append(this.LIZIZ);
        sb.append(", logPb=");
        sb.append(this.LIZJ);
        sb.append(", logId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C1008403qB> LIZJ() {
        return this.LIZ;
    }

    public C439001gX() {
        this(null, false, null, null);
    }

    public C439001gX(List<C1008403qB> list, boolean z, LogPbBean logPbBean, String str) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = logPbBean;
        this.LIZLLL = str;
    }
}
