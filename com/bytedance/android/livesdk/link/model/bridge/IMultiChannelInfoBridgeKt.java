package com.bytedance.android.livesdk.link.model.bridge;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IMultiChannelInfoBridgeKt {
    public static final String toSimpleString(IMultiChannelInfoBridge iMultiChannelInfoBridge) {
        String str;
        Set<Long> setKeySet;
        Intrinsics.checkNotNullParameter(iMultiChannelInfoBridge, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiChannelInfo{");
        if (iMultiChannelInfoBridge.getUseMultiChannel()) {
            str = "";
        } else {
            str = "useMultiChannel=false,";
        }
        sb.append(str);
        sb.append("channels=");
        Map<Long, String> channelMap = iMultiChannelInfoBridge.getChannelMap();
        if (channelMap != null) {
            setKeySet = channelMap.keySet();
        } else {
            setKeySet = null;
        }
        sb.append(setKeySet);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
