package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Amz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277220Amz {

    @SerializedName("use_common_view")
    public final boolean LIZ;

    @SerializedName("end_page")
    public final boolean LIZIZ;

    @SerializedName("inner_card")
    public final boolean LIZJ;

    public final boolean LIZ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }
}
