package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ElementBlock implements Serializable {

    @SerializedName("avatars")
    public ECUrlModel avatars;

    @SerializedName("blank_width")
    public long blankWidth;

    @SerializedName("countdown")
    public CountDown countDown;

    @SerializedName("image")
    public ECUrlModel image;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public String textColor;

    @SerializedName("element_type")
    public int type;

    public final ECUrlModel getAvatars() {
        return this.avatars;
    }

    public final long getBlankWidth() {
        return this.blankWidth;
    }

    public final CountDown getCountDown() {
        return this.countDown;
    }

    public final ECUrlModel getImage() {
        return this.image;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final int getType() {
        return this.type;
    }

    public final void setAvatars(ECUrlModel eCUrlModel) {
        this.avatars = eCUrlModel;
    }

    public final void setBlankWidth(long j) {
        this.blankWidth = j;
    }

    public final void setCountDown(CountDown countDown) {
        this.countDown = countDown;
    }

    public final void setImage(ECUrlModel eCUrlModel) {
        this.image = eCUrlModel;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
