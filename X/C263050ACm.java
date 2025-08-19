package X;

import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ACm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263050ACm {
    public static final String LIZ(IMultiChannelInfo iMultiChannelInfo) {
        String str;
        Set<Long> setKeySet;
        Intrinsics.checkNotNullParameter(iMultiChannelInfo, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiChannelInfo{");
        if (iMultiChannelInfo.getUseMultiChannel()) {
            str = "";
        } else {
            str = "useMultiChannel=false,";
        }
        sb.append(str);
        sb.append("channels=");
        Map<Long, String> channelMap = iMultiChannelInfo.getChannelMap();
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
