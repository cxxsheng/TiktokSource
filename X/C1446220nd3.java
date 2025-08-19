package X;

import android.os.Message;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* renamed from: X.0nd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446220nd3 extends AbstractC1446310ndC {
    public LiveMode LIZ;
    public StartLiveViewModel LIZIZ;

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL c1446400ndL) {
        StartLiveViewModel startLiveViewModel;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtXl1;
        if (((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).checkStartInAvCallFloatWindow().booleanValue()) {
            C639100OvJ.LIZIZ("null", "avCall floatWindow turn on, can not startlive", "AvCallInterceptoravCall floatWindow turn on, can not startlive");
            CoreLinkTrace.LJIIJ("game_broadcast_core_trace_check_params_click_start", "avCall floatWindow turn on, can not startlive", this.LIZ);
            if (C1445910ncY.LIZ.getValue().booleanValue() && (startLiveViewModel = this.LIZIZ) != null && (interfaceC1162204ZtXl1 = startLiveViewModel.Xl1()) != null) {
                StartLiveViewModel.A4.getClass();
                interfaceC1162204ZtXl1.setValue(C1445680ncB.LIZ(10, null));
                return;
            }
            return;
        }
        c1446400ndL.process();
    }
}
