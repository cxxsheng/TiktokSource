package com.bytedance.android.gamecp.business.orderdownload.gameresource.preres;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GResourceInfo {

    @SerializedName("download_list")
    public final List<GResourceDownloadInfo> downloadList;

    @SerializedName("other_path_list")
    public final List<String> otherPathList;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("resource_online_time")
    public Long resourceOnlineTime;

    @SerializedName("resource_status")
    public final Integer resourceStatus;

    @SerializedName("resource_type")
    public final Integer resourceType;

    public final GResourceInfo copy(Integer num, Integer num2, Long l, List<GResourceDownloadInfo> list, String str, List<String> list2) {
        return new GResourceInfo(num, num2, l, list, str, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GResourceInfo)) {
            return false;
        }
        GResourceInfo gResourceInfo = (GResourceInfo) obj;
        return Intrinsics.areEqual(this.resourceStatus, gResourceInfo.resourceStatus) && Intrinsics.areEqual(this.resourceType, gResourceInfo.resourceType) && Intrinsics.areEqual(this.resourceOnlineTime, gResourceInfo.resourceOnlineTime) && Intrinsics.areEqual(this.downloadList, gResourceInfo.downloadList) && Intrinsics.areEqual(this.path, gResourceInfo.path) && Intrinsics.areEqual(this.otherPathList, gResourceInfo.otherPathList);
    }

    public int hashCode() {
        Integer num = this.resourceStatus;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.resourceType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.resourceOnlineTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        List<GResourceDownloadInfo> list = this.downloadList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.path;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.otherPathList;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GResourceInfo(resourceStatus=");
        sb.append(this.resourceStatus);
        sb.append(", resourceType=");
        sb.append(this.resourceType);
        sb.append(", resourceOnlineTime=");
        sb.append(this.resourceOnlineTime);
        sb.append(", downloadList=");
        sb.append(this.downloadList);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", otherPathList=");
        sb.append(this.otherPathList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<GResourceDownloadInfo> getDownloadList() {
        return this.downloadList;
    }

    public final List<String> getOtherPathList() {
        return this.otherPathList;
    }

    public final String getPath() {
        return this.path;
    }

    public final Long getResourceOnlineTime() {
        return this.resourceOnlineTime;
    }

    public final Integer getResourceStatus() {
        return this.resourceStatus;
    }

    public final Integer getResourceType() {
        return this.resourceType;
    }

    public final List<String> getMd5List() {
        ArrayList arrayList = new ArrayList();
        List<GResourceDownloadInfo> list = this.downloadList;
        if (list != null) {
            for (GResourceDownloadInfo gResourceDownloadInfo : list) {
                String md5 = gResourceDownloadInfo.getMd5();
                if (md5 != null && md5.length() != 0) {
                    arrayList.add(gResourceDownloadInfo.getMd5());
                }
            }
        }
        return arrayList;
    }

    public final void setResourceOnlineTime(Long l) {
        this.resourceOnlineTime = l;
    }

    public GResourceInfo(Integer num, Integer num2, Long l, List<GResourceDownloadInfo> list, String str, List<String> list2) {
        this.resourceStatus = num;
        this.resourceType = num2;
        this.resourceOnlineTime = l;
        this.downloadList = list;
        this.path = str;
        this.otherPathList = list2;
    }
}
