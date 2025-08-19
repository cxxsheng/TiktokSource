package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.motion.IMotionDetector;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster.motion.GoldShakeServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.motion.IGoldShakeService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250471Cvy implements IGoldShakeService {
    public static final C2250471Cvy LIZIZ = new C2250471Cvy();
    public final /* synthetic */ IGoldShakeService LIZ;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.motion.IGoldShakeService
    public final IMotionDetector LIZ(LifecycleOwner lifecycleOwner, Function0<Unit> onShake) {
        Intrinsics.checkNotNullParameter(onShake, "onShake");
        return this.LIZ.LIZ(lifecycleOwner, onShake);
    }

    public C2250471Cvy() {
        IGoldShakeService iGoldShakeServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldShakeService.class, false);
        if (serviceFromMap != null) {
            iGoldShakeServiceLIZIZ = (IGoldShakeService) serviceFromMap;
        } else {
            iGoldShakeServiceLIZIZ = GoldShakeServiceImpl.LIZIZ();
        }
        this.LIZ = iGoldShakeServiceLIZIZ;
    }
}
