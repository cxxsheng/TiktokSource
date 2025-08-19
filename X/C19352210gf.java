package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19352210gf {

    @SerializedName("background_url")
    public final String LIZ;

    @SerializedName("image_url")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("sub_title")
    public final String LIZLLL;

    @SerializedName("positive_btn_text")
    public final String LJ;

    @SerializedName("negative_btn_text")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19352210gf)) {
            return false;
        }
        C19352210gf c19352210gf = (C19352210gf) obj;
        return Intrinsics.areEqual(this.LIZ, c19352210gf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19352210gf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19352210gf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19352210gf.LIZLLL) && Intrinsics.areEqual(this.LJ, c19352210gf.LJ) && Intrinsics.areEqual(this.LJFF, c19352210gf.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedContactPermissionCardUIConfig(backgroundUrl=");
        sb.append(this.LIZ);
        sb.append(", imageUrl=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", positiveBtnText=");
        sb.append(this.LJ);
        sb.append(", negativeBtnText=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C19352210gf() {
        this("https://p3.douyinpic.com/aweme-client-static-resource/feed-contact-permission-card-background.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-client-static-resource/feed-contact-permission-card-image-2.png~tplv-obj.image", "推荐通讯录朋友", "授权通讯录后，将为你推荐通讯录中的朋友，或向他们推荐你。你可以在隐私设置中更改授权。", "开启推荐", "以后再说");
    }

    public C19352210gf(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
