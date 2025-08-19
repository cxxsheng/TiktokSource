package com.bytedance.android.live.profit.privilege.model.touch;

import X.C21228817vf;
import X.C966470b9G;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PrivilegeEntranceInfo {
    public final IText awardTips;
    public final IImageModel bubbleBackgroundImg;
    public final IText bubbleText;
    public final String bubbleUrl;
    public final C21228817vf dynamicInfo;
    public final Map<String, String> extra;
    public final C966470b9G lightInfo;
    public final Long metaId;
    public final IText panelDetail;
    public final String panelUrl;

    public final PrivilegeEntranceInfo copy(Long l, IText iText, String str, IText iText2, IImageModel iImageModel, String str2, IText iText3, C966470b9G c966470b9G, C21228817vf c21228817vf, Map<String, String> map) {
        return new PrivilegeEntranceInfo(l, iText, str, iText2, iImageModel, str2, iText3, c966470b9G, c21228817vf, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivilegeEntranceInfo)) {
            return false;
        }
        PrivilegeEntranceInfo privilegeEntranceInfo = (PrivilegeEntranceInfo) obj;
        return Intrinsics.areEqual(this.metaId, privilegeEntranceInfo.metaId) && Intrinsics.areEqual(this.panelDetail, privilegeEntranceInfo.panelDetail) && Intrinsics.areEqual(this.panelUrl, privilegeEntranceInfo.panelUrl) && Intrinsics.areEqual(this.bubbleText, privilegeEntranceInfo.bubbleText) && Intrinsics.areEqual(this.bubbleBackgroundImg, privilegeEntranceInfo.bubbleBackgroundImg) && Intrinsics.areEqual(this.bubbleUrl, privilegeEntranceInfo.bubbleUrl) && Intrinsics.areEqual(this.awardTips, privilegeEntranceInfo.awardTips) && Intrinsics.areEqual(this.lightInfo, privilegeEntranceInfo.lightInfo) && Intrinsics.areEqual(this.dynamicInfo, privilegeEntranceInfo.dynamicInfo) && Intrinsics.areEqual(this.extra, privilegeEntranceInfo.extra);
    }

    public int hashCode() {
        Long l = this.metaId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        IText iText = this.panelDetail;
        int iHashCode2 = (iHashCode + (iText == null ? 0 : iText.hashCode())) * 31;
        String str = this.panelUrl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        IText iText2 = this.bubbleText;
        int iHashCode4 = (iHashCode3 + (iText2 == null ? 0 : iText2.hashCode())) * 31;
        IImageModel iImageModel = this.bubbleBackgroundImg;
        int iHashCode5 = (iHashCode4 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        String str2 = this.bubbleUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        IText iText3 = this.awardTips;
        int iHashCode7 = (iHashCode6 + (iText3 == null ? 0 : iText3.hashCode())) * 31;
        C966470b9G c966470b9G = this.lightInfo;
        int iHashCode8 = (iHashCode7 + (c966470b9G == null ? 0 : c966470b9G.hashCode())) * 31;
        C21228817vf c21228817vf = this.dynamicInfo;
        int iHashCode9 = (iHashCode8 + (c21228817vf == null ? 0 : c21228817vf.hashCode())) * 31;
        Map<String, String> map = this.extra;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivilegeEntranceInfo(metaId=");
        sb.append(this.metaId);
        sb.append(", panelDetail=");
        sb.append(this.panelDetail);
        sb.append(", panelUrl=");
        sb.append(this.panelUrl);
        sb.append(", bubbleText=");
        sb.append(this.bubbleText);
        sb.append(", bubbleBackgroundImg=");
        sb.append(this.bubbleBackgroundImg);
        sb.append(", bubbleUrl=");
        sb.append(this.bubbleUrl);
        sb.append(", awardTips=");
        sb.append(this.awardTips);
        sb.append(", lightInfo=");
        sb.append(this.lightInfo);
        sb.append(", dynamicInfo=");
        sb.append(this.dynamicInfo);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IText getAwardTips() {
        return this.awardTips;
    }

    public final IImageModel getBubbleBackgroundImg() {
        return this.bubbleBackgroundImg;
    }

    public final IText getBubbleText() {
        return this.bubbleText;
    }

    public final String getBubbleUrl() {
        return this.bubbleUrl;
    }

    public final C21228817vf getDynamicInfo() {
        return this.dynamicInfo;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final C966470b9G getLightInfo() {
        return this.lightInfo;
    }

    public final Long getMetaId() {
        return this.metaId;
    }

    public final IText getPanelDetail() {
        return this.panelDetail;
    }

    public final String getPanelUrl() {
        return this.panelUrl;
    }

    public PrivilegeEntranceInfo() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final boolean canShowBgPop() {
        List<String> urls;
        IImageModel iImageModel = this.bubbleBackgroundImg;
        if (iImageModel == null || (urls = iImageModel.getUrls()) == null || urls.size() <= 0) {
            return false;
        }
        return true;
    }

    public PrivilegeEntranceInfo(Long l, IText iText, String str, IText iText2, IImageModel iImageModel, String str2, IText iText3, C966470b9G c966470b9G, C21228817vf c21228817vf, Map<String, String> map) {
        this.metaId = l;
        this.panelDetail = iText;
        this.panelUrl = str;
        this.bubbleText = iText2;
        this.bubbleBackgroundImg = iImageModel;
        this.bubbleUrl = str2;
        this.awardTips = iText3;
        this.lightInfo = c966470b9G;
        this.dynamicInfo = c21228817vf;
        this.extra = map;
    }
}
