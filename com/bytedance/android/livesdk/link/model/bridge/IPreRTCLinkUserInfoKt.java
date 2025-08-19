package com.bytedance.android.livesdk.link.model.bridge;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IPreRTCLinkUserInfoKt {
    public static final String simpleString(IPreRTCLinkUserInfo iPreRTCLinkUserInfo) {
        Intrinsics.checkNotNullParameter(iPreRTCLinkUserInfo, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreRTCUser{");
        sb.append(iPreRTCLinkUserInfo.getLinkmicIdStr());
        sb.append(": push=");
        sb.append(iPreRTCLinkUserInfo.getRtcPushStream());
        sb.append(",status=");
        sb.append(iPreRTCLinkUserInfo.getLinkStatus());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
