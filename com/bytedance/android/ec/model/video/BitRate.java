package com.bytedance.android.ec.model.video;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes50.dex */
public final class BitRate implements Serializable {

    @SerializedName("bit_rate")
    public int bitRate;

    @SerializedName("FPS")
    public Long fps;

    @SerializedName("gear_name")
    public String gearName;

    @SerializedName("HDR_bit")
    public String hdrBit;

    @SerializedName("HDR_type")
    public String hdrType;

    @SerializedName("is_bytevc1")
    public Integer isBytevc1;

    @SerializedName("is_h265")
    public int isH265;

    @SerializedName("play_addr")
    public UrlModel playAddr;

    @SerializedName("play_addr_265")
    public UrlModel playAddr265;

    @SerializedName("play_addr_bytevc1")
    public UrlModel playAddrBytevc1;

    @SerializedName("quality_type")
    public int qualityType;

    public final int getBitRate() {
        return this.bitRate;
    }

    public final Long getFps() {
        return this.fps;
    }

    public final String getGearName() {
        return this.gearName;
    }

    public final String getHdrBit() {
        return this.hdrBit;
    }

    public final String getHdrType() {
        return this.hdrType;
    }

    public final UrlModel getPlayAddr() {
        return this.playAddr;
    }

    public final UrlModel getPlayAddr265() {
        return this.playAddr265;
    }

    public final UrlModel getPlayAddrBytevc1() {
        return this.playAddrBytevc1;
    }

    public final int getQualityType() {
        return this.qualityType;
    }

    public final Integer isBytevc1() {
        return this.isBytevc1;
    }

    public final int isH265() {
        return this.isH265;
    }

    public final void setBitRate(int i) {
        this.bitRate = i;
    }

    public final void setBytevc1(Integer num) {
        this.isBytevc1 = num;
    }

    public final void setFps(Long l) {
        this.fps = l;
    }

    public final void setGearName(String str) {
        this.gearName = str;
    }

    public final void setH265(int i) {
        this.isH265 = i;
    }

    public final void setHdrBit(String str) {
        this.hdrBit = str;
    }

    public final void setHdrType(String str) {
        this.hdrType = str;
    }

    public final void setPlayAddr(UrlModel urlModel) {
        this.playAddr = urlModel;
    }

    public final void setPlayAddr265(UrlModel urlModel) {
        this.playAddr265 = urlModel;
    }

    public final void setPlayAddrBytevc1(UrlModel urlModel) {
        this.playAddrBytevc1 = urlModel;
    }

    public final void setQualityType(int i) {
        this.qualityType = i;
    }
}
