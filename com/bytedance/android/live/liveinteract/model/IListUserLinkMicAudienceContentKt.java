package com.bytedance.android.live.liveinteract.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IListUserLinkMicAudienceContentKt {
    public static final List<String> getRankUidList(IListUserLinkMicAudienceContent iListUserLinkMicAudienceContent) {
        Intrinsics.checkNotNullParameter(iListUserLinkMicAudienceContent, "<this>");
        return iListUserLinkMicAudienceContent.getRankUserIds();
    }
}
