package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Np9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609800Np9 {

    @SerializedName("icon_url")
    public final ECUrlModel LIZ;

    @SerializedName("click_scheme")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609800Np9)) {
            return false;
        }
        C609800Np9 c609800Np9 = (C609800Np9) obj;
        return Intrinsics.areEqual(this.LIZ, c609800Np9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609800Np9.LIZIZ);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowGoodAuthorImgDTO(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", clickSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final ECUrlModel LIZLLL() {
        return this.LIZ;
    }

    public C609800Np9() {
        this(null, null);
    }

    public C609800Np9(ECUrlModel eCUrlModel, String str) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = str;
    }
}
