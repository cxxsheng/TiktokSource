package com.bytedance.android.gamecp.business.orderdownload.gameresource.preres;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GResourceDownloadInfo {

    @SerializedName("backup_url")
    public final List<String> backupUrl;

    @SerializedName("download_url")
    public final String downloadUrl;

    @SerializedName("md5")
    public final String md5;

    @SerializedName("pkg")
    public final String pkgFileName;

    @SerializedName("size")
    public final Long size;

    @SerializedName("start_toast")
    public final String startToastMsg;

    public final GResourceDownloadInfo copy(String str, Long l, String str2, String str3, List<String> list, String str4) {
        return new GResourceDownloadInfo(str, l, str2, str3, list, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GResourceDownloadInfo)) {
            return false;
        }
        GResourceDownloadInfo gResourceDownloadInfo = (GResourceDownloadInfo) obj;
        return Intrinsics.areEqual(this.md5, gResourceDownloadInfo.md5) && Intrinsics.areEqual(this.size, gResourceDownloadInfo.size) && Intrinsics.areEqual(this.pkgFileName, gResourceDownloadInfo.pkgFileName) && Intrinsics.areEqual(this.downloadUrl, gResourceDownloadInfo.downloadUrl) && Intrinsics.areEqual(this.backupUrl, gResourceDownloadInfo.backupUrl) && Intrinsics.areEqual(this.startToastMsg, gResourceDownloadInfo.startToastMsg);
    }

    public int hashCode() {
        String str = this.md5;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.size;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.pkgFileName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.downloadUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.backupUrl;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.startToastMsg;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GResourceDownloadInfo(md5=");
        sb.append(this.md5);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", pkgFileName=");
        sb.append(this.pkgFileName);
        sb.append(", downloadUrl=");
        sb.append(this.downloadUrl);
        sb.append(", backupUrl=");
        sb.append(this.backupUrl);
        sb.append(", startToastMsg=");
        sb.append(this.startToastMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBackupUrl() {
        return this.backupUrl;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getPkgFileName() {
        return this.pkgFileName;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getStartToastMsg() {
        return this.startToastMsg;
    }

    public GResourceDownloadInfo(String str, Long l, String str2, String str3, List<String> list, String str4) {
        this.md5 = str;
        this.size = l;
        this.pkgFileName = str2;
        this.downloadUrl = str3;
        this.backupUrl = list;
        this.startToastMsg = str4;
    }
}
