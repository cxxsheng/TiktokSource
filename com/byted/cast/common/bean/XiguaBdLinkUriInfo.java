package com.byted.cast.common.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes21.dex */
public class XiguaBdLinkUriInfo {

    @SerializedName("play_info")
    public XiguaPlayInfo playInfo;

    public static class XiguaPlayInfo {

        @SerializedName("resolution_info_list")
        public List<XiguaResolutionInfo> resolutionInfoList;

        @SerializedName("target_resolution")
        public String targetResolution;

        public List<XiguaResolutionInfo> getResolutionInfoList() {
            return this.resolutionInfoList;
        }

        public String getTargetResolution() {
            return this.targetResolution;
        }

        public String getTargetResolutionUrl() {
            List<XiguaResolutionInfo> list = this.resolutionInfoList;
            if (list != null && !list.isEmpty()) {
                if (TextUtils.isEmpty(this.targetResolution)) {
                    return this.resolutionInfoList.get(0).getUrl();
                }
                for (XiguaResolutionInfo xiguaResolutionInfo : this.resolutionInfoList) {
                    if (this.targetResolution.equals(xiguaResolutionInfo.getResolution())) {
                        return xiguaResolutionInfo.getUrl();
                    }
                }
                return this.resolutionInfoList.get(0).getUrl();
            }
            return "";
        }

        public void setResolutionInfoList(List<XiguaResolutionInfo> list) {
            this.resolutionInfoList = list;
        }

        public void setTargetResolution(String str) {
            this.targetResolution = str;
        }
    }

    public static class XiguaResolutionInfo {
        public String resolution;
        public String url;

        public String getResolution() {
            return this.resolution;
        }

        public String getUrl() {
            return this.url;
        }

        public void setResolution(String str) {
            this.resolution = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public XiguaPlayInfo getPlayInfo() {
        return this.playInfo;
    }

    public String getTargetResolutionUrl() {
        XiguaPlayInfo xiguaPlayInfo = this.playInfo;
        if (xiguaPlayInfo == null) {
            return "";
        }
        return xiguaPlayInfo.getTargetResolutionUrl();
    }

    public void setPlayInfo(XiguaPlayInfo xiguaPlayInfo) {
        this.playInfo = xiguaPlayInfo;
    }
}
