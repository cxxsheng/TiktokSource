package com.bytedance.android.livesdk.link.model.bridge;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IPreRtcInfoKt {
    public static final String simpleString(IPreRtcInfo iPreRtcInfo) {
        Intrinsics.checkNotNullParameter(iPreRtcInfo, "<this>");
        StringBuilder sb = new StringBuilder("PreRtcInfo{");
        Map<Long, IPreRTCLinkUserInfo> preRtcUserInfo = iPreRtcInfo.getPreRtcUserInfo();
        if (preRtcUserInfo != null) {
            for (Map.Entry<Long, IPreRTCLinkUserInfo> entry : preRtcUserInfo.entrySet()) {
                sb.append("[");
                sb.append(entry.getKey().longValue());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(entry.getValue().getLinkmicIdStr());
                sb.append(",push=");
                sb.append(entry.getValue().getRtcPushStream());
                sb.append(",status=");
                sb.append(entry.getValue().getLinkStatus());
                sb.append("]");
            }
        }
        sb.append(" pre_join=");
        sb.append(iPreRtcInfo.getRtcJoinChannel());
        sb.append(" version=");
        sb.append(iPreRtcInfo.getVersion());
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
