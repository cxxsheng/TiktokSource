package X;

import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.preview.StartLiveAuthorizeService;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.0ndK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446390ndK extends AbstractC1446310ndC {
    public StartLiveViewModel LIZ;
    public final StartLiveAuthorizeService LIZIZ = new StartLiveAuthorizeService();

    @Override // X.AbstractC1446310ndC, X.InterfaceC1446410ndM
    public final void onInterceptFinish() {
        StartLiveAuthorizeService startLiveAuthorizeService = this.LIZIZ;
        FragmentActivity fragmentActivity = startLiveAuthorizeService.LIZ;
        if (fragmentActivity != null) {
            startLiveAuthorizeService.LIZLLL.removeObservers(fragmentActivity);
        }
        startLiveAuthorizeService.LIZ = null;
        startLiveAuthorizeService.LIZIZ = null;
        startLiveAuthorizeService.LIZLLL.postValue(null);
    }

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(final C1446400ndL c1446400ndL) throws JSONException, Resources.NotFoundException {
        Context context;
        C1446260nd7 c1446260nd7 = c1446400ndL.LIZJ;
        if (c1446260nd7 != null && (context = c1446260nd7.LIZ) != null) {
            StartLiveAuthorizeService startLiveAuthorizeService = this.LIZIZ;
            startLiveAuthorizeService.LIZ = (FragmentActivity) context;
            startLiveAuthorizeService.LIZIZ = new InterfaceC1446500ndV() { // from class: X.0nd1
                @Override // X.InterfaceC1446500ndV
                public final void LIZ() {
                    LiveMode value;
                    InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
                    InterfaceC1162204Zt<Message> interfaceC1162204ZtXl1;
                    ALogger.e("VcdAuthorizeInterceptor", "onAuthInterrupted");
                    StartLiveViewModel startLiveViewModel = this.LIZ.LIZ;
                    if (startLiveViewModel != null && (interfaceC1162204ZtXl1 = startLiveViewModel.Xl1()) != null) {
                        StartLiveViewModel.A4.getClass();
                        interfaceC1162204ZtXl1.setValue(C1445680ncB.LIZ(10, null));
                    }
                    StartLiveViewModel startLiveViewModel2 = this.LIZ.LIZ;
                    if (startLiveViewModel2 == null || (interfaceC1162204ZtVl1 = startLiveViewModel2.vl1()) == null || (value = interfaceC1162204ZtVl1.getValue()) == null) {
                        value = LiveMode.VIDEO;
                    }
                    C639100OvJ.LIZIZ(value.name(), "onAuthInterrupted", "VcdAuthorizeInterceptoronAuthInterrupted");
                }

                @Override // X.InterfaceC1446500ndV
                public final void LIZIZ() {
                    LiveMode value;
                    InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
                    ALogger.e("VcdAuthorizeInterceptor", "onAuthFinish");
                    HashMap map = new HashMap();
                    StartLiveViewModel startLiveViewModel = this.LIZ.LIZ;
                    if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
                        value = interfaceC1162204ZtVl1.getValue();
                    } else {
                        value = null;
                    }
                    map.put("live_type", C0C7G.LIZ(value));
                    map.put("vcd_check", String.valueOf(System.currentTimeMillis()));
                    C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_create_room_duration", map, new Object[0]);
                    c1446400ndL.process();
                }
            };
            if (C672390QIw.LIZ.getValue().booleanValue()) {
                StartLiveAuthorizeService startLiveAuthorizeService2 = this.LIZIZ;
                startLiveAuthorizeService2.getClass();
                AObjectS167S0100000_30 aObjectS167S0100000_30 = new AObjectS167S0100000_30(startLiveAuthorizeService2, 20);
                FragmentActivity fragmentActivity = startLiveAuthorizeService2.LIZ;
                if (fragmentActivity != null) {
                    if (startLiveAuthorizeService2.LIZJ) {
                        startLiveAuthorizeService2.LIZLLL.observe(fragmentActivity, aObjectS167S0100000_30);
                        return;
                    }
                    if (startLiveAuthorizeService2.LIZLLL.getValue() != null) {
                        C941030aUE<C1449110nhi> value = startLiveAuthorizeService2.LIZLLL.getValue();
                        if (value == null) {
                            return;
                        }
                        aObjectS167S0100000_30.onChanged(value);
                        return;
                    }
                    startLiveAuthorizeService2.LIZJ();
                    return;
                }
                startLiveAuthorizeService2.LIZ();
                return;
            }
            this.LIZIZ.LIZJ();
        }
    }
}
