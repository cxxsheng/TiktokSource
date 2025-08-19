package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.aweme.ab.PinchScaleConfig;
import com.bytedance.ies.ugc.aweme.ab.PinchScaleScene;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

@ABKey("AWEAlbumPinchKeepScaleConfig")
/* renamed from: X.0AyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284370AyW {
    public static final PinchScaleConfig LIZ;

    static {
        PinchScaleConfig pinchScaleConfig = new PinchScaleConfig(false, -1, true, false, false, null, null);
        PinchScaleConfig pinchScaleConfig2 = (PinchScaleConfig) ABManager.getInstance().getValueSafely(true, "AWEAlbumPinchKeepScaleConfig", 31744, PinchScaleConfig.class, pinchScaleConfig);
        if (pinchScaleConfig2 != null) {
            pinchScaleConfig = pinchScaleConfig2;
        }
        LIZ = pinchScaleConfig;
    }

    public static boolean LIZ(List list, PinchScaleScene pinchScaleScene) {
        if (list == null) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PinchScaleScene pinchScaleScene2 = (PinchScaleScene) it.next();
                if (pinchScaleScene2 != null && pinchScaleScene2.check(pinchScaleScene)) {
                    return true;
                }
            }
        }
        return false;
    }
}
