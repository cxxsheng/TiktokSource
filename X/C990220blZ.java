package X;

import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990220blZ {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    @JvmStatic
    public static final boolean LIZ() {
        if (!C989930bl6.LIZJ()) {
            return SimpleLocationHelper.Companion.isLocationEnabled();
        }
        if (LIZJ.get()) {
            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(NearbyPageType.TAB_GROUP_BUY);
            if (nearbyC2FmpManagerLIZIZ == null || !nearbyC2FmpManagerLIZIZ.LJJIL) {
                return LIZ.get();
            }
        }
        return SimpleLocationHelper.Companion.isLocationEnabled();
    }

    @JvmStatic
    public static final void LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!C989930bl6.LIZJ()) {
            return;
        }
        AtomicBoolean atomicBoolean = LIZ;
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        atomicBoolean.set(companion.isLocationEnabled());
        LIZIZ.set(companion.isLocationPermissionsGranted());
        LIZJ.set(true);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NearbyLocationHelper_onNearbyC2FragmentOnCreate");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0blf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C990220blZ.LIZJ.getAndSet(false);
            }
        }, 3500L);
    }
}
