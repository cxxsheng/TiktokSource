package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964890b6i {

    @SerializedName("bubble_resource_url_light")
    public UrlModel LIZ;

    @SerializedName("bubble_resource_url_dark")
    public UrlModel LIZIZ;

    @SerializedName("bubble_resource_url_light_main_state")
    public UrlModel LIZJ;

    @SerializedName("bubble_resource_url_dark_main_state")
    public UrlModel LIZLLL;

    @SerializedName("resource_config")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964890b6i)) {
            return false;
        }
        C964890b6i c964890b6i = (C964890b6i) obj;
        return Intrinsics.areEqual(this.LIZ, c964890b6i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964890b6i.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964890b6i.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964890b6i.LIZLLL) && Intrinsics.areEqual(this.LJ, c964890b6i.LJ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        UrlModel urlModel4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel4 == null ? 0 : urlModel4.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceStruct(peerBubbleBgUrlLight=");
        sb.append(this.LIZ);
        sb.append(", peerBubbleBgUrlDark=");
        sb.append(this.LIZIZ);
        sb.append(", selfBubbleBgUrlLight=");
        sb.append(this.LIZJ);
        sb.append(", selfBubbleBgUrlDark=");
        sb.append(this.LIZLLL);
        sb.append(", resourceConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final UrlModel LIZJ() {
        return this.LIZJ;
    }

    public C964890b6i() {
        this(null, null, null, null, null);
    }

    public C964890b6i(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4, String str) {
        this.LIZ = urlModel;
        this.LIZIZ = urlModel2;
        this.LIZJ = urlModel3;
        this.LIZLLL = urlModel4;
        this.LJ = str;
    }
}
