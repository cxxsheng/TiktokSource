package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Np7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609780Np7 {

    @SerializedName("level")
    public final Integer LIZ;

    @SerializedName("category_name")
    public final String LIZIZ;

    @SerializedName("level_image")
    public final ECUrlModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609780Np7)) {
            return false;
        }
        C609780Np7 c609780Np7 = (C609780Np7) obj;
        return Intrinsics.areEqual(this.LIZ, c609780Np7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609780Np7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609780Np7.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        return iHashCode2 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowLevelInfoDTO(level=");
        sb.append(this.LIZ);
        sb.append(", categoryName=");
        sb.append(this.LIZIZ);
        sb.append(", levelImage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C609780Np7() {
        this(null, null, null);
    }

    public C609780Np7(Integer num, String str, ECUrlModel eCUrlModel) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = eCUrlModel;
    }
}
