package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190950gzK {

    @SerializedName("dark_cover_color")
    public final String LIZ;

    @SerializedName("dark_cover_url")
    public final UrlModel LIZIZ;

    @SerializedName("default_cover_color")
    public final String LIZJ;

    @SerializedName("white_cover_url")
    public final UrlModel LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1190950gzK)) {
            return false;
        }
        C1190950gzK c1190950gzK = (C1190950gzK) obj;
        return Intrinsics.areEqual(this.LIZ, c1190950gzK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1190950gzK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1190950gzK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1190950gzK.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel2 = this.LIZLLL;
        return iHashCode3 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileCoverSettingStruct(darkCoverColor=");
        sb.append(this.LIZ);
        sb.append(", darkCoverUrl=");
        sb.append(this.LIZIZ);
        sb.append(", defaultCoverColor=");
        sb.append(this.LIZJ);
        sb.append(", whiteCoverUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final UrlModel LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final UrlModel LIZLLL() {
        return this.LIZLLL;
    }

    public C1190950gzK() {
        UrlModel urlModel = new UrlModel();
        urlModel.setUri("tos-cn-i-k2zgvza1kd/guest_profile_default_dark_cover.png");
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf("https://p3-ky-teen.byteimg.com/tos-cn-i-k2zgvza1kd/guest_profile_default_dark_cover.png~tplv-k2zgvza1kd-image.image"));
        UrlModel urlModel2 = new UrlModel();
        urlModel2.setUri("tos-cn-i-k2zgvza1kd/guest_profile_default_light_cover.png");
        urlModel2.setUrlList(CollectionsKt__CollectionsJVMKt.listOf("https://p3-ky-teen.byteimg.com/tos-cn-i-k2zgvza1kd/guest_profile_default_light_cover.png~tplv-k2zgvza1kd-image.image"));
        this("#21215C", urlModel, "#016FBE", urlModel2);
    }

    public C1190950gzK(String str, UrlModel urlModel, String str2, UrlModel urlModel2) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
        this.LIZJ = str2;
        this.LIZLLL = urlModel2;
    }
}
