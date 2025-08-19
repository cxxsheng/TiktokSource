package com.bytedance.android.livesdk.link.model.bridge;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IAnchorLinkUserBridgeKt {
    public static final IAnchorLinkMicIdInfoBridge getAnchorLinkMicIdInfo(IAnchorLinkUserBridge iAnchorLinkUserBridge) {
        IListUserLinkmicContentBridge linkMicContent;
        Intrinsics.checkNotNullParameter(iAnchorLinkUserBridge, "<this>");
        IListUserContentBridge content = iAnchorLinkUserBridge.getContent();
        if (content != null && (linkMicContent = content.getLinkMicContent()) != null) {
            return linkMicContent.getAnchorLinkMicIdInfo();
        }
        return null;
    }
}
