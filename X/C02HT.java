package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02HT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HT {

    @SerializedName("enable_feature_upload")
    public final int LIZ;

    @SerializedName("feature_list")
    public final String[] LIZIZ;

    @SerializedName("feature_list_upload_in_first_request")
    public final String[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02HT)) {
            return false;
        }
        C02HT c02ht = (C02HT) obj;
        return this.LIZ == c02ht.LIZ && Intrinsics.areEqual(this.LIZIZ, c02ht.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02ht.LIZJ);
    }

    public final int hashCode() {
        return (((this.LIZ * 31) + Arrays.hashCode(this.LIZIZ)) * 31) + Arrays.hashCode(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedSingleFeatureReportConfigData(enable=");
        sb.append(this.LIZ);
        sb.append(", featureListNotInFirstReq=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", featureListInFirstReq=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZJ;
    }

    public final String[] LIZJ() {
        return this.LIZIZ;
    }

    public C02HT() {
        this(0, new String[0], new String[0]);
    }

    public C02HT(int i, String[] featureListNotInFirstReq, String[] featureListInFirstReq) {
        Intrinsics.checkNotNullParameter(featureListNotInFirstReq, "featureListNotInFirstReq");
        Intrinsics.checkNotNullParameter(featureListInFirstReq, "featureListInFirstReq");
        this.LIZ = i;
        this.LIZIZ = featureListNotInFirstReq;
        this.LIZJ = featureListInFirstReq;
    }
}
