package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;

@ABKey("mute_aweme_function")
/* renamed from: X.0HU0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HU0 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "mute_aweme_function", 31744, true);
        IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
        if (iPadCommonServiceLIZJ != null && iPadCommonServiceLIZJ.isPad()) {
            C011B.LIZ.getClass();
            if (!C011B.LIZIZ || !booleanValue) {
                z = false;
            }
        } else {
            z = booleanValue;
        }
        LIZ = z;
    }
}
