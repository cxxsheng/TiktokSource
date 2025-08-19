package X;

import com.bytedance.android.livesdk.link.model.IMultiAnchorLinkmicRtcLiveCoreData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AUU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AUU {
    public static final IMultiAnchorLinkmicRtcLiveCoreData LIZ(IAnchorJoinChannelResultBridge iAnchorJoinChannelResultBridge) {
        Intrinsics.checkNotNullParameter(iAnchorJoinChannelResultBridge, "<this>");
        IMultiAnchorLinkmicRtcLiveCoreDataBridge rtcLiveCoreData = iAnchorJoinChannelResultBridge.getRtcLiveCoreData();
        if (rtcLiveCoreData != null) {
            return (IMultiAnchorLinkmicRtcLiveCoreData) rtcLiveCoreData.castTo(IMultiAnchorLinkmicRtcLiveCoreData.class);
        }
        return null;
    }
}
