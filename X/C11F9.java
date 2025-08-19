package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.11F9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11F9 {

    @SerializedName("alert_title_detail_page")
    public String LIZ;

    @SerializedName("alert_title_after_publish")
    public String LIZIZ;

    @SerializedName("alert_content_detail_page")
    public String LIZJ;

    @SerializedName("alert_content_after_publish")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C11F9() {
        this("开启设置以获得更多点赞", "开启设置以获得更多点赞", "开启「把我推荐给可能认识的人」开关，可以帮助你收获更多的粉丝和点赞。", "开启「把我推荐给可能认识的人」开关，可以帮助你收获更多的粉丝和点赞。");
    }

    public C11F9(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
