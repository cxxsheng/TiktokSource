package com.bytedance.android.livesdk.chatroom.model;

import X.C1454520nqR;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes25.dex */
public final class AnchorApmMonitorConfig {
    public static final C1454520nqR Companion = new Object() { // from class: X.0nqR
    };

    @SerializedName("record_cnt")
    public int recordCount = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("mic_seq")
    public int micSeqMs = 100;

    @SerializedName("mic_error_time")
    public int micErrorTime = 10;

    @SerializedName("temp_hot_time")
    public int tempHotTime = 30;

    @SerializedName("temp_hot_push_time")
    public int tempHotPushTime = 60;

    @SerializedName("mic_level_1")
    public int micLevel1 = 49;

    @SerializedName("mic_level_2")
    public int micLevel2 = 58;

    @SerializedName("mic_level_3")
    public int micLevel3 = 61;

    @SerializedName("mic_level_4")
    public int micLevel4 = 69;

    @SerializedName("temp_level_1")
    public int tempLevel1 = 38;

    @SerializedName("temp_level_2")
    public int tempLevel2 = 40;

    @SerializedName("net_level_1")
    public int netLevel1 = 6;

    @SerializedName("net_level_2")
    public int netLevel2 = 5;

    @SerializedName("net_level_3")
    public int netLevel3 = 2;

    @SerializedName("temp_net_interval_s")
    public int tempNetInterval = 10;

    public final int getMicErrorTime() {
        return this.micErrorTime;
    }

    public final int getMicLevel1() {
        return this.micLevel1;
    }

    public final int getMicLevel2() {
        return this.micLevel2;
    }

    public final int getMicLevel3() {
        return this.micLevel3;
    }

    public final int getMicLevel4() {
        return this.micLevel4;
    }

    public final int getMicSeqMs() {
        return this.micSeqMs;
    }

    public final int getNetLevel1() {
        return this.netLevel1;
    }

    public final int getNetLevel2() {
        return this.netLevel2;
    }

    public final int getNetLevel3() {
        return this.netLevel3;
    }

    public final int getRecordCount() {
        return this.recordCount;
    }

    public final int getTempHotPushTime() {
        return this.tempHotPushTime;
    }

    public final int getTempHotTime() {
        return this.tempHotTime;
    }

    public final int getTempLevel1() {
        return this.tempLevel1;
    }

    public final int getTempLevel2() {
        return this.tempLevel2;
    }

    public final int getTempNetInterval() {
        return this.tempNetInterval;
    }

    public final void setMicErrorTime(int i) {
        this.micErrorTime = i;
    }

    public final void setMicLevel1(int i) {
        this.micLevel1 = i;
    }

    public final void setMicLevel2(int i) {
        this.micLevel2 = i;
    }

    public final void setMicLevel3(int i) {
        this.micLevel3 = i;
    }

    public final void setMicLevel4(int i) {
        this.micLevel4 = i;
    }

    public final void setMicSeqMs(int i) {
        this.micSeqMs = i;
    }

    public final void setNetLevel1(int i) {
        this.netLevel1 = i;
    }

    public final void setNetLevel2(int i) {
        this.netLevel2 = i;
    }

    public final void setNetLevel3(int i) {
        this.netLevel3 = i;
    }

    public final void setRecordCount(int i) {
        this.recordCount = i;
    }

    public final void setTempHotPushTime(int i) {
        this.tempHotPushTime = i;
    }

    public final void setTempHotTime(int i) {
        this.tempHotTime = i;
    }

    public final void setTempLevel1(int i) {
        this.tempLevel1 = i;
    }

    public final void setTempLevel2(int i) {
        this.tempLevel2 = i;
    }

    public final void setTempNetInterval(int i) {
        this.tempNetInterval = i;
    }
}
