package X;

import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.IRoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267520ATr {
    public static final long LIZIZ(ILinkReplyResult iLinkReplyResult) {
        Intrinsics.checkNotNullParameter(iLinkReplyResult, "<this>");
        if (iLinkReplyResult.getVersion() > 0) {
            return iLinkReplyResult.getVersion();
        }
        IPreRtcInfo preRtcInfo = iLinkReplyResult.getPreRtcInfo();
        if (preRtcInfo == null) {
            return 0L;
        }
        return preRtcInfo.getVersion();
    }

    public static final IMultiChannelInfo LIZJ(ILinkReplyResult iLinkReplyResult) {
        Intrinsics.checkNotNullParameter(iLinkReplyResult, "<this>");
        IMultiChannelInfoBridge multiChannelInfo = iLinkReplyResult.getMultiChannelInfo();
        if (multiChannelInfo != null) {
            return (IMultiChannelInfo) multiChannelInfo.castTo(IMultiChannelInfo.class);
        }
        return null;
    }

    public static final Map<Long, IRoomLinkerContent> LIZ(ILinkReplyResult iLinkReplyResult) {
        Intrinsics.checkNotNullParameter(iLinkReplyResult, "<this>");
        Map<Long, IRoomLinkerContentBridge> linkerContentMap = iLinkReplyResult.getLinkerContentMap();
        if (linkerContentMap != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkerContentMap.size()));
            Iterator<T> it = linkerContentMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), ((FlexModel) entry.getValue()).castTo(IRoomLinkerContent.class));
            }
            return linkedHashMap;
        }
        return null;
    }
}
