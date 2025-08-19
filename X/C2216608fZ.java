package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08fZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2216608fZ {

    @SerializedName("redirect_url")
    public final String LIZ;

    @SerializedName("icon_url")
    public final UrlModel LIZIZ;

    @SerializedName("width")
    public final Integer LIZJ;

    @SerializedName("height")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2216608fZ)) {
            return false;
        }
        C2216608fZ c2216608fZ = (C2216608fZ) obj;
        return Intrinsics.areEqual(this.LIZ, c2216608fZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2216608fZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2216608fZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2216608fZ.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateToolbarRightIcon(redirectUrl=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(", height=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final UrlModel LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public C2216608fZ() {
        this(null, null, null, null);
    }

    public C2216608fZ(String str, UrlModel urlModel, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
