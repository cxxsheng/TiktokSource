package com.bytedance.android.ec.model.response;

import X.C0A3H;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class CurrentUserInfo implements Serializable {
    public static final C0A3H Companion = new Object() { // from class: X.0A3H
    };
    public static final long serialVersionUID = 1;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("user_name")
    public String userName;

    @SerializedName("user_pic")
    public ECUrlModel userPic;

    public final long getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final ECUrlModel getUserPic() {
        return this.userPic;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public final void setUserPic(ECUrlModel eCUrlModel) {
        this.userPic = eCUrlModel;
    }
}
