package X;

import android.os.Bundle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271830AeI extends C04Q7<LiveContext> {
    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Bundle bundle;
        Bundle bundle2;
        boolean z = false;
        if (containerLifecycle == ContainerLifecycle.ON_ACTIVITY_CREATED && (bundle = ((C04JL) c1128804Mx).LIZ) != null && (bundle2 = context.LJIIIIZZ) != null) {
            bundle2.putBoolean("enter_from_dou_plus", bundle.getBoolean("enter_from_dou_plus", false));
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            C1869207Dr.LIZLLL();
            if (C1869207Dr.LIZ) {
                C1869207Dr.LIZ = false;
                HashMap map = (HashMap) C1869407Dt.LIZ;
                map.remove("ecom_retain_data");
                map.remove("ad_reward_retain_data");
            }
            LiveAdLog.inst().clear();
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            if (iLiveDouPlusService != null) {
                iLiveDouPlusService.onLivePagePause();
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_RESUME) {
            ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            InterfaceC272730Afk interfaceC272730Afk = (InterfaceC272730Afk) context.LIZ(InterfaceC272730Afk.class);
            if (iLiveDouPlusService2 != null && interfaceC272730Afk.o1() != null && interfaceC272730Afk.o1().getRootView() != null) {
                iLiveDouPlusService2.tryAddBackThirdAppBtn(interfaceC272730Afk.o1().getRootView(), context.LJIILJJIL);
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_SAVE_INSTANCE_STATE) {
            Bundle bundle3 = ((C04JL) c1128804Mx).LIZ;
            Bundle bundle4 = context.LJIIIIZZ;
            if (bundle4 != null && bundle4.getBoolean("enter_from_dou_plus", false)) {
                z = true;
            }
            bundle3.putBoolean("enter_from_dou_plus", z);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }
}
