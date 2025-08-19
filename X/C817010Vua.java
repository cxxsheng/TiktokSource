package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817010Vua {

    @SerializedName("author_guide_image_url")
    public final String LIZ;

    @SerializedName("introduce_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C817010Vua)) {
            return false;
        }
        C817010Vua c817010Vua = (C817010Vua) obj;
        return Intrinsics.areEqual(this.LIZ, c817010Vua.LIZ) && Intrinsics.areEqual(this.LIZIZ, c817010Vua.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimilarCommodityParamConfig(authorGuideImageUrl=");
        sb.append(this.LIZ);
        sb.append(", introduceSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C817010Vua() {
        this("https://p3-ecom-search.byteimg.com/tos-cn-i-nwfy1fis1k/a322dbdf1c477211cc4df7345eeb4349.png~tplv-nwfy1fis1k-png.png", "aweme://lynxview/?channel=fe_lynx_ecom_search&bundle=sv_fs_features%2Ftemplate.js&dynamic=1&hide_nav_bar=1");
    }

    public C817010Vua(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
