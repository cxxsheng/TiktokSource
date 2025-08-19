package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.161H, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C161H {

    @SerializedName("anchor_id")
    public final String LIZ;

    @SerializedName("commodity_id")
    public final String LIZIZ;

    @SerializedName("commodity_type")
    public final int LIZJ;

    @SerializedName("is_ecom")
    public final String LIZLLL;

    @SerializedName("page_name")
    public final String LJ;

    @SerializedName("source_page")
    public final String LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C161H) {
            return CheckNpe.checkEqual(((C161H) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveCommerceSaveDraftMethod$TrackExtras:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public C161H() {
        this("", "", 0, "", "", "");
    }

    public C161H(String anchorId, String commodityId, int i, String isEcom, String pageName, String sourcePage) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(commodityId, "commodityId");
        Intrinsics.checkNotNullParameter(isEcom, "isEcom");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        this.LIZ = anchorId;
        this.LIZIZ = commodityId;
        this.LIZJ = i;
        this.LIZLLL = isEcom;
        this.LJ = pageName;
        this.LJFF = sourcePage;
    }
}
