package X;

import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328460CnR {
    public static final boolean LIZ(AnchorV4Param anchorV4Param) {
        Boolean boolValueOf;
        String liveRoomId;
        V4NativeParams nativeParams;
        V4NativeParams nativeParams2;
        V4NativeParams nativeParams3;
        String sourcePage = null;
        if (anchorV4Param != null && (nativeParams3 = anchorV4Param.getNativeParams()) != null) {
            boolValueOf = Boolean.valueOf(nativeParams3.getDisableLiveWindow());
        } else {
            boolValueOf = null;
        }
        boolean z = !C337620D5h.LJIIIIZZ(boolValueOf);
        boolean zIsLivePluginInstalled = LiveUtil.INSTANCE.isLivePluginInstalled();
        if (anchorV4Param != null && (nativeParams2 = anchorV4Param.getNativeParams()) != null) {
            liveRoomId = nativeParams2.getLiveRoomId();
        } else {
            liveRoomId = null;
        }
        boolean zLIZJ = C337620D5h.LIZJ(liveRoomId);
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            sourcePage = nativeParams.getSourcePage();
        }
        boolean zAreEqual = Intrinsics.areEqual(sourcePage, "live");
        if (z && zIsLivePluginInstalled) {
            if (zLIZJ || zAreEqual) {
                return true;
            }
            return false;
        }
        return false;
    }
}
