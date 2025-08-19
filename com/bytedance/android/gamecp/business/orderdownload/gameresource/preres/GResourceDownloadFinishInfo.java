package com.bytedance.android.gamecp.business.orderdownload.gameresource.preres;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GResourceDownloadFinishInfo {

    @SerializedName("type")
    public final int downloadFromType;

    @SerializedName("resource_download_info")
    public final GResourceDownloadInfo downloadInfo;

    @SerializedName("download_status")
    public int downloadStatus;

    @SerializedName("game_id")
    public final String gameId;

    @SerializedName("game_name")
    public final String gameName;

    @SerializedName(Constants.PACKAGE_NAME)
    public final String gamePackageName;

    @SerializedName("only_wifi")
    public final boolean onlyWifi;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("token")
    public final int token;

    @SerializedName("user_id")
    public final String userId;

    public final GResourceDownloadFinishInfo copy(int i, String str, String str2, int i2, GResourceDownloadInfo gResourceDownloadInfo, String gamePackageName, String gameName, boolean z, int i3, String userId) {
        Intrinsics.checkNotNullParameter(gamePackageName, "gamePackageName");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new GResourceDownloadFinishInfo(i, str, str2, i2, gResourceDownloadInfo, gamePackageName, gameName, z, i3, userId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GResourceDownloadFinishInfo)) {
            return false;
        }
        GResourceDownloadFinishInfo gResourceDownloadFinishInfo = (GResourceDownloadFinishInfo) obj;
        return this.downloadFromType == gResourceDownloadFinishInfo.downloadFromType && Intrinsics.areEqual(this.path, gResourceDownloadFinishInfo.path) && Intrinsics.areEqual(this.gameId, gResourceDownloadFinishInfo.gameId) && this.downloadStatus == gResourceDownloadFinishInfo.downloadStatus && Intrinsics.areEqual(this.downloadInfo, gResourceDownloadFinishInfo.downloadInfo) && Intrinsics.areEqual(this.gamePackageName, gResourceDownloadFinishInfo.gamePackageName) && Intrinsics.areEqual(this.gameName, gResourceDownloadFinishInfo.gameName) && this.onlyWifi == gResourceDownloadFinishInfo.onlyWifi && this.token == gResourceDownloadFinishInfo.token && Intrinsics.areEqual(this.userId, gResourceDownloadFinishInfo.userId);
    }

    public int hashCode() {
        int i = this.downloadFromType * 31;
        String str = this.path;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gameId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.downloadStatus) * 31;
        GResourceDownloadInfo gResourceDownloadInfo = this.downloadInfo;
        return ((((((((((iHashCode2 + (gResourceDownloadInfo != null ? gResourceDownloadInfo.hashCode() : 0)) * 31) + this.gamePackageName.hashCode()) * 31) + this.gameName.hashCode()) * 31) + (this.onlyWifi ? 1231 : 1237)) * 31) + this.token) * 31) + this.userId.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GResourceDownloadFinishInfo(downloadFromType=");
        sb.append(this.downloadFromType);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", gameId=");
        sb.append(this.gameId);
        sb.append(", downloadStatus=");
        sb.append(this.downloadStatus);
        sb.append(", downloadInfo=");
        sb.append(this.downloadInfo);
        sb.append(", gamePackageName=");
        sb.append(this.gamePackageName);
        sb.append(", gameName=");
        sb.append(this.gameName);
        sb.append(", onlyWifi=");
        sb.append(this.onlyWifi);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(", userId=");
        sb.append(this.userId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDownloadFromType() {
        return this.downloadFromType;
    }

    public final GResourceDownloadInfo getDownloadInfo() {
        return this.downloadInfo;
    }

    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final String getGamePackageName() {
        return this.gamePackageName;
    }

    public final boolean getOnlyWifi() {
        return this.onlyWifi;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getToken() {
        return this.token;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setDownloadStatus(int i) {
        this.downloadStatus = i;
    }

    public GResourceDownloadFinishInfo(int i, String str, String str2, int i2, GResourceDownloadInfo gResourceDownloadInfo, String gamePackageName, String gameName, boolean z, int i3, String userId) {
        Intrinsics.checkNotNullParameter(gamePackageName, "gamePackageName");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.downloadFromType = i;
        this.path = str;
        this.gameId = str2;
        this.downloadStatus = i2;
        this.downloadInfo = gResourceDownloadInfo;
        this.gamePackageName = gamePackageName;
        this.gameName = gameName;
        this.onlyWifi = z;
        this.token = i3;
        this.userId = userId;
    }
}
