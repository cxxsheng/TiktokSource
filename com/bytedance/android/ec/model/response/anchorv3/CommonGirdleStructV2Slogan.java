package com.bytedance.android.ec.model.response.anchorv3;

import X.C340450DGe;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class CommonGirdleStructV2Slogan implements Serializable {
    public static final C340450DGe Companion = new Object() { // from class: X.0DGe
    };

    @SerializedName("pic")
    public final ECUrlModel pic;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final Long type;

    public final ECUrlModel getPic() {
        return this.pic;
    }

    public final String getText() {
        return this.text;
    }

    public final Long getType() {
        return this.type;
    }
}
