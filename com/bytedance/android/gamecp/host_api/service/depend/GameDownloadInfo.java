package com.bytedance.android.gamecp.host_api.service.depend;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameDownloadInfo {
    public int callScene;
    public long currentBytes;
    public long downloadId;
    public long downloadTime;
    public String downloadUrl;
    public JSONObject enableFeature;
    public JSONObject extra;
    public int failStatus;
    public String fileName;
    public boolean onlyWifi;
    public long realCurrentBytes;
    public int realPercent;
    public JSONObject reserveInfo;
    public int status;
    public long totalBytes;

    public final GameDownloadInfo copy(int i, long j, long j2, long j3, long j4, String str, int i2, boolean z, JSONObject jSONObject, JSONObject jSONObject2, long j5, String downloadUrl, int i3, int i4, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        return new GameDownloadInfo(i, j, j2, j3, j4, str, i2, z, jSONObject, jSONObject2, j5, downloadUrl, i3, i4, jSONObject3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameDownloadInfo)) {
            return false;
        }
        GameDownloadInfo gameDownloadInfo = (GameDownloadInfo) obj;
        return this.status == gameDownloadInfo.status && this.totalBytes == gameDownloadInfo.totalBytes && this.currentBytes == gameDownloadInfo.currentBytes && this.realCurrentBytes == gameDownloadInfo.realCurrentBytes && this.downloadTime == gameDownloadInfo.downloadTime && Intrinsics.areEqual(this.fileName, gameDownloadInfo.fileName) && this.failStatus == gameDownloadInfo.failStatus && this.onlyWifi == gameDownloadInfo.onlyWifi && Intrinsics.areEqual(this.reserveInfo, gameDownloadInfo.reserveInfo) && Intrinsics.areEqual(this.enableFeature, gameDownloadInfo.enableFeature) && this.downloadId == gameDownloadInfo.downloadId && Intrinsics.areEqual(this.downloadUrl, gameDownloadInfo.downloadUrl) && this.callScene == gameDownloadInfo.callScene && this.realPercent == gameDownloadInfo.realPercent && Intrinsics.areEqual(this.extra, gameDownloadInfo.extra);
    }

    public int hashCode() {
        int i = this.status * 31;
        long j = this.totalBytes;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.currentBytes;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.realCurrentBytes;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.downloadTime;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str = this.fileName;
        int iHashCode = (((((i5 + (str == null ? 0 : str.hashCode())) * 31) + this.failStatus) * 31) + (this.onlyWifi ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.reserveInfo;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.enableFeature;
        int iHashCode3 = jSONObject2 == null ? 0 : jSONObject2.hashCode();
        long j5 = this.downloadId;
        int iHashCode4 = (((((((((iHashCode2 + iHashCode3) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.downloadUrl.hashCode()) * 31) + this.callScene) * 31) + this.realPercent) * 31;
        JSONObject jSONObject3 = this.extra;
        return iHashCode4 + (jSONObject3 != null ? jSONObject3.hashCode() : 0);
    }

    public String toString() {
        return "GameDownloadInfo(status=" + this.status + ", totalBytes=" + this.totalBytes + ", currentBytes=" + this.currentBytes + ", realCurrentBytes=" + this.realCurrentBytes + ", downloadTime=" + this.downloadTime + ", fileName=" + this.fileName + ", failStatus=" + this.failStatus + ", onlyWifi=" + this.onlyWifi + ", reserveInfo=" + this.reserveInfo + ", enableFeature=" + this.enableFeature + ", downloadId=" + this.downloadId + ", downloadUrl=" + this.downloadUrl + ", callScene=" + this.callScene + ", realPercent=" + this.realPercent + ", extra=" + this.extra + ')';
    }

    public final int getCallScene() {
        return this.callScene;
    }

    public final long getCurrentBytes() {
        return this.currentBytes;
    }

    public final long getDownloadId() {
        return this.downloadId;
    }

    public final long getDownloadTime() {
        return this.downloadTime;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final JSONObject getEnableFeature() {
        return this.enableFeature;
    }

    public final JSONObject getExtra() {
        return this.extra;
    }

    public final int getFailStatus() {
        return this.failStatus;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final boolean getOnlyWifi() {
        return this.onlyWifi;
    }

    public final long getRealCurrentBytes() {
        return this.realCurrentBytes;
    }

    public final int getRealPercent() {
        return this.realPercent;
    }

    public final JSONObject getReserveInfo() {
        return this.reserveInfo;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public GameDownloadInfo() {
        this(0, -1L, -1L, -1L, -1L, null, 0, false, null, null, -1L, "", 0, 0, null);
    }

    public final void setCallScene(int i) {
        this.callScene = i;
    }

    public final void setCurrentBytes(long j) {
        this.currentBytes = j;
    }

    public final void setDownloadId(long j) {
        this.downloadId = j;
    }

    public final void setDownloadTime(long j) {
        this.downloadTime = j;
    }

    public final void setEnableFeature(JSONObject jSONObject) {
        this.enableFeature = jSONObject;
    }

    public final void setExtra(JSONObject jSONObject) {
        this.extra = jSONObject;
    }

    public final void setFailStatus(int i) {
        this.failStatus = i;
    }

    public final void setFileName(String str) {
        this.fileName = str;
    }

    public final void setOnlyWifi(boolean z) {
        this.onlyWifi = z;
    }

    public final void setRealCurrentBytes(long j) {
        this.realCurrentBytes = j;
    }

    public final void setRealPercent(int i) {
        this.realPercent = i;
    }

    public final void setReserveInfo(JSONObject jSONObject) {
        this.reserveInfo = jSONObject;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTotalBytes(long j) {
        this.totalBytes = j;
    }

    public final void setDownloadUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadUrl = str;
    }

    public GameDownloadInfo(int i, long j, long j2, long j3, long j4, String str, int i2, boolean z, JSONObject jSONObject, JSONObject jSONObject2, long j5, String downloadUrl, int i3, int i4, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        this.status = i;
        this.totalBytes = j;
        this.currentBytes = j2;
        this.realCurrentBytes = j3;
        this.downloadTime = j4;
        this.fileName = str;
        this.failStatus = i2;
        this.onlyWifi = z;
        this.reserveInfo = jSONObject;
        this.enableFeature = jSONObject2;
        this.downloadId = j5;
        this.downloadUrl = downloadUrl;
        this.callScene = i3;
        this.realPercent = i4;
        this.extra = jSONObject3;
    }
}
