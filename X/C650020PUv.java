package X;

import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;

/* renamed from: X.0PUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650020PUv implements LiveNetworkBroadcastReceiver.OnNetworkChangeListener {
    public static final C650020PUv LIZ = new C650020PUv();

    @Override // com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver.OnNetworkChangeListener
    public final void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
        C270860Acj c270860AcjRa0;
        InterfaceC655010Pfs interfaceC655010PfsLIZ;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (networkType == NetworkUtils.NetworkType.WIFI) {
            KtvModeOrderSongDataContext.f.getClass();
            InterfaceC271390Ada interfaceC271390AdaLIZIZ = KtvModeOrderSongDataContext.Companion.LIZIZ();
            if (interfaceC271390AdaLIZIZ != null && (c270860AcjRa0 = interfaceC271390AdaLIZIZ.ra0(FirstLevelTab.OrderSongTab.getValue(), "room_hot")) != null && (!c270860AcjRa0.LJFF.isEmpty()) && (interfaceC655010PfsLIZ = KtvModeOrderSongDataContext.Companion.LIZ()) != null) {
                interfaceC655010PfsLIZ.Rg0(c270860AcjRa0);
            }
        } else {
            KtvModeOrderSongDataContext.f.getClass();
            InterfaceC655010Pfs interfaceC655010PfsLIZ2 = KtvModeOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ2 != null) {
                interfaceC655010PfsLIZ2.kr();
            }
        }
        ktvContextLJI.rl1().LIZ(new Object());
    }
}
