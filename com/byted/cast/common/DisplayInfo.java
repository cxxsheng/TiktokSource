package com.byted.cast.common;

import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes54.dex */
public class DisplayInfo {

    @SerializedName("deviceID")
    public String mDeviceID;

    @SerializedName("features")
    public int mFeatures;

    @SerializedName("refreshRate")
    public int mFps;

    @SerializedName("height")
    public int mHeight;

    @SerializedName("width")
    public int mWidth;

    @SerializedName(UserBox.TYPE)
    public String uuid;

    public String getDeviceID() {
        return this.mDeviceID;
    }

    public int getFeatures() {
        return this.mFeatures;
    }

    public int getFps() {
        return this.mFps;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public DisplayInfo() {
        this.mWidth = -1;
        this.mHeight = -1;
        this.mFps = 60;
        this.mDeviceID = "";
        this.mFeatures = 1;
    }

    public DisplayInfo(int i, int i2, int i3, int i4, String str) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mFps = i3;
        this.mFeatures = i4;
        this.mDeviceID = str;
    }
}
