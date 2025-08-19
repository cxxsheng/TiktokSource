package com.bytedance.android.live.liveinteract.plantform.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class IMicPosTagInfoKt {
    public static final boolean isAnchorLabel(IMicPosTagInfo iMicPosTagInfo) {
        Intrinsics.checkNotNullParameter(iMicPosTagInfo, "<this>");
        if (iMicPosTagInfo.getTagType() != 3 && iMicPosTagInfo.getTagTypeId() != 3) {
            return false;
        }
        return true;
    }
}
