package com.bytedance.android.livehostapi.business.castscreen.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveCastLiveQualityInfo {
    public List<LiveCastLiveQualityDetail> qualityInfoList = new ArrayList();
    public String targetQualityKey = "";

    public final List<LiveCastLiveQualityDetail> getQualityInfoList() {
        return this.qualityInfoList;
    }

    public final String getTargetQualityKey() {
        return this.targetQualityKey;
    }

    public final void setQualityInfoList(List<LiveCastLiveQualityDetail> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.qualityInfoList = list;
    }

    public final void setTargetQualityKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetQualityKey = str;
    }
}
