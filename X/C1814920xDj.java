package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xr.fusion.FeatureFunctionMask;
import com.bytedance.android.xr.fusion.FusionFeatureManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814920xDj {
    public static final C1814920xDj LIZ = new C1814920xDj();
    public static WeakReference<XrRoomInfo> LIZIZ;

    public static boolean LIZ() {
        XrRoomInfo xrRoomInfo;
        MutableLiveData<Long> mutableLiveData;
        long jLongValue;
        Long value;
        WeakReference<XrRoomInfo> weakReference = LIZIZ;
        if (weakReference != null && (xrRoomInfo = weakReference.get()) != null) {
            FusionFeatureManager fusionFeatureManagerLJIIJJI = xrRoomInfo.LJIIJJI();
            FusionFeatureManager.FusionFeature feature = FusionFeatureManager.FusionFeature.EFFECT_PLAY;
            fusionFeatureManagerLJIIJJI.getClass();
            Intrinsics.checkNotNullParameter(feature, "feature");
            if (fusionFeatureManagerLJIIJJI.LIZIZ.keySet().contains(feature)) {
                mutableLiveData = fusionFeatureManagerLJIIJJI.LIZIZ.get(feature);
            } else {
                mutableLiveData = null;
            }
            if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null) {
                jLongValue = value.longValue();
            } else {
                jLongValue = 0;
            }
            if ((jLongValue & FeatureFunctionMask.FORBID.getValue()) != 0 || xrRoomInfo.LJIILJJIL() > 2) {
                return true;
            }
            return false;
        }
        return false;
    }
}
