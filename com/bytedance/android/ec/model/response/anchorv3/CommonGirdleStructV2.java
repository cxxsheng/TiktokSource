package com.bytedance.android.ec.model.response.anchorv3;

import X.C340440DGd;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class CommonGirdleStructV2 implements Serializable {
    public static final C340440DGd Companion = new Object() { // from class: X.0DGd
    };

    @SerializedName("bg_pic")
    public final ECUrlModel bgPic;

    @SerializedName("countdown")
    public final CountDown countdown;

    @SerializedName("girdle_type")
    public final String girdleType;

    @SerializedName("name_pic")
    public final ECUrlModel namePic;

    @SerializedName("slogan")
    public final CommonGirdleStructV2Slogan slogan;

    @SerializedName("url")
    public final String url;

    public final ECUrlModel getBgPic() {
        return this.bgPic;
    }

    public final CountDown getCountdown() {
        return this.countdown;
    }

    public final String getGirdleType() {
        return this.girdleType;
    }

    public final ECUrlModel getNamePic() {
        return this.namePic;
    }

    public final CommonGirdleStructV2Slogan getSlogan() {
        return this.slogan;
    }

    public final String getUrl() {
        return this.url;
    }
}
