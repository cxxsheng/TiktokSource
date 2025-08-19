package com.bytedance.android.ec.model.playback;

import X.C620640OFv;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PlaybackEventExtraData implements Serializable {
    public static final C620640OFv Companion = new Object() { // from class: X.0OFv
    };
    public static final long serialVersionUID = 1;
    public String awemeId;
    public String commodityType;
    public String followStatus;
    public final String fromLive;
    public final Integer modelType;
    public final Integer replayStartTime;
    public String shareSearchPlayerId;
    public String userId;
    public String withSku;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCommodityType() {
        return this.commodityType;
    }

    public final String getFollowStatus() {
        return this.followStatus;
    }

    public final String getFromLive() {
        return this.fromLive;
    }

    public final Integer getModelType() {
        return this.modelType;
    }

    public final Integer getReplayStartTime() {
        return this.replayStartTime;
    }

    public final String getShareSearchPlayerId() {
        return this.shareSearchPlayerId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getWithSku() {
        return this.withSku;
    }

    public PlaybackEventExtraData() {
        this("", null, null, null, null, null, null, null, 0);
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCommodityType(String str) {
        this.commodityType = str;
    }

    public final void setFollowStatus(String str) {
        this.followStatus = str;
    }

    public final void setShareSearchPlayerId(String str) {
        this.shareSearchPlayerId = str;
    }

    public final void setWithSku(String str) {
        this.withSku = str;
    }

    public final void setUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userId = str;
    }

    public PlaybackEventExtraData(String userId, String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.userId = userId;
        this.followStatus = str;
        this.withSku = str2;
        this.commodityType = str3;
        this.fromLive = str4;
        this.shareSearchPlayerId = str5;
        this.awemeId = str6;
        this.modelType = num;
        this.replayStartTime = num2;
    }
}
