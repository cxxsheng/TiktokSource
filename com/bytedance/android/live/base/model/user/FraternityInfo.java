package com.bytedance.android.live.base.model.user;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.User.BrotherhoodInfo")
/* loaded from: classes51.dex */
public class FraternityInfo {

    @SerializedName("background")
    public ImageModel background;

    @SerializedName("font_color")
    public String fontColor;

    @SerializedName("level")
    public long level;

    @SerializedName("name")
    public String name;

    public ImageModel getBackground() {
        return this.background;
    }

    public String getFontColor() {
        return this.fontColor;
    }

    public long getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.name) && this.level > 0 && this.background != null) {
            return true;
        }
        return false;
    }

    public void setBackground(ImageModel imageModel) {
        this.background = imageModel;
    }

    public void setFontColor(String str) {
        this.fontColor = str;
    }

    public void setLevel(long j) {
        this.level = j;
    }

    public void setName(String str) {
        this.name = str;
    }
}
