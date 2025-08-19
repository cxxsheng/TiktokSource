package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028350cl4 {

    @SerializedName("icon")
    public final ECUrlModel LIZ;

    @SerializedName("tip")
    public final String LIZIZ;

    @SerializedName("result_type")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1028350cl4)) {
            return false;
        }
        C1028350cl4 c1028350cl4 = (C1028350cl4) obj;
        return Intrinsics.areEqual(this.LIZ, c1028350cl4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1028350cl4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1028350cl4.LIZJ);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketToast(icon=");
        sb.append(this.LIZ);
        sb.append(", tip=");
        sb.append(this.LIZIZ);
        sb.append(", resultType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1028350cl4() {
        this(null, null, null);
    }

    public C1028350cl4(ECUrlModel eCUrlModel, String str, String str2) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
