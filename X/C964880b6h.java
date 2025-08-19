package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964880b6h {

    @SerializedName("icon_url")
    public final UrlModel LIZ;

    @SerializedName("vv_total_text")
    public final String LIZIZ;

    @SerializedName("trans_extra")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964880b6h)) {
            return false;
        }
        C964880b6h c964880b6h = (C964880b6h) obj;
        return Intrinsics.areEqual(this.LIZ, c964880b6h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964880b6h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964880b6h.LIZJ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTradeFeedBarDouDiscountResStruct(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", vvTotal=");
        sb.append(this.LIZIZ);
        sb.append(", sortRes=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C964880b6h() {
        this(null, null, null);
    }

    public C964880b6h(UrlModel urlModel, String str, String str2) {
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
