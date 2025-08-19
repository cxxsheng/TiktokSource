package com.bytedance.android.livehostapi.business.castscreen.bean;

import X.C2388971IXc;
import X.C2388981IXd;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class LiveCastLiveInfo {
    public static final C2388971IXc Companion = new Object() { // from class: X.1IXc
    };
    public long cameraId;
    public boolean enableSeek;
    public boolean fromChangeCameraPos;
    public int orientation;
    public long roomId;
    public long roomStartTime;
    public String streamData = "";
    public String source = "";
    public String h265StreamData = "";
    public List<C2388981IXd> cameraPosInfoList = new ArrayList();
    public String targetCameraPos = "";
    public LiveCastLiveQualityInfo qualityInfo = new LiveCastLiveQualityInfo();
    public String dirUrl = "";

    public final long getCameraId() {
        return this.cameraId;
    }

    public final List<C2388981IXd> getCameraPosInfoList() {
        return this.cameraPosInfoList;
    }

    public final String getDirUrl() {
        return this.dirUrl;
    }

    public final boolean getEnableSeek() {
        return this.enableSeek;
    }

    public final boolean getFromChangeCameraPos() {
        return this.fromChangeCameraPos;
    }

    public final String getH265StreamData() {
        return this.h265StreamData;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final LiveCastLiveQualityInfo getQualityInfo() {
        return this.qualityInfo;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final long getRoomStartTime() {
        return this.roomStartTime;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getStreamData() {
        return this.streamData;
    }

    public final String getTargetCameraPos() {
        return this.targetCameraPos;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCastLiveInfo(roomId=");
        sb.append(this.roomId);
        sb.append(", streamData='");
        sb.append(this.streamData);
        sb.append("', orientation=");
        sb.append(this.orientation);
        sb.append(", source='");
        sb.append(this.source);
        sb.append("', h265StreamData='");
        sb.append(this.h265StreamData);
        sb.append("', cameraPosInfoList=");
        sb.append(this.cameraPosInfoList);
        sb.append(", targetCameraPos='");
        sb.append(this.targetCameraPos);
        sb.append("', fromChangeCameraPos=");
        sb.append(this.fromChangeCameraPos);
        sb.append(", enableSeek=");
        sb.append(this.enableSeek);
        sb.append(", roomStartTime=");
        sb.append(this.roomStartTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCameraId(long j) {
        this.cameraId = j;
    }

    public final void setEnableSeek(boolean z) {
        this.enableSeek = z;
    }

    public final void setFromChangeCameraPos(boolean z) {
        this.fromChangeCameraPos = z;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final void setRoomStartTime(long j) {
        this.roomStartTime = j;
    }

    public final void setCameraPosInfoList(List<C2388981IXd> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cameraPosInfoList = list;
    }

    public final void setDirUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dirUrl = str;
    }

    public final void setH265StreamData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h265StreamData = str;
    }

    public final void setQualityInfo(LiveCastLiveQualityInfo liveCastLiveQualityInfo) {
        Intrinsics.checkNotNullParameter(liveCastLiveQualityInfo, "<set-?>");
        this.qualityInfo = liveCastLiveQualityInfo;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }

    public final void setStreamData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.streamData = str;
    }

    public final void setTargetCameraPos(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetCameraPos = str;
    }
}
