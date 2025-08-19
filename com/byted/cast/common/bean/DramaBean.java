package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes43.dex */
public class DramaBean {
    public String dramaId;
    public MediaAssetBean mediaAssetBean;
    public List<UrlBean> urlBeans;

    public String getDramaId() {
        return this.dramaId;
    }

    public MediaAssetBean getMediaAssetBean() {
        return this.mediaAssetBean;
    }

    public List<UrlBean> getUrlBeans() {
        return this.urlBeans;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DramaBean{dramaId='");
        sb.append(this.dramaId);
        sb.append('\'');
        sb.append(", urlBeans=");
        sb.append(this.urlBeans);
        sb.append(", mediaAssetBean=");
        sb.append(this.mediaAssetBean);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDramaId(String str) {
        this.dramaId = str;
    }

    public void setMediaAssetBean(MediaAssetBean mediaAssetBean) {
        this.mediaAssetBean = mediaAssetBean;
    }

    public void setUrlBeans(List<UrlBean> list) {
        this.urlBeans = list;
    }
}
