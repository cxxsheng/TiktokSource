package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604970NhM {

    @SerializedName("status_label")
    public final ECUrlModel LIZ;

    @SerializedName("status_type")
    public final Integer LIZIZ;

    @SerializedName("status_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C604970NhM)) {
            return false;
        }
        C604970NhM c604970NhM = (C604970NhM) obj;
        return Intrinsics.areEqual(this.LIZ, c604970NhM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c604970NhM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c604970NhM.LIZJ);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentStatusInfo(label=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C604970NhM() {
        this(null, null, null);
    }

    public final String LIZ() {
        Integer num = this.LIZIZ;
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 6) {
                if (num.intValue() == 2) {
                    return "live_explain";
                }
                if (num.intValue() == 3) {
                    return "video_explain";
                }
                if (num.intValue() == 4) {
                    return "video_cart";
                }
                if (num.intValue() == 5) {
                    return "video_upload";
                }
                return "";
            }
            return "live_cart";
        }
        return "";
    }

    public C604970NhM(ECUrlModel eCUrlModel, Integer num, String str) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
