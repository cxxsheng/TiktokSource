package Y;

import X.AbstractBinderC1450780nkP;
import X.C1450730nkK;
import X.C1450800nkR;
import X.C1450890nka;
import X.C289910BHu;
import X.InterfaceC1450130njM;
import android.content.DialogInterface;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;

/* loaded from: classes25.dex */
public class ACListenerS50S0110000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1 = false;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws SecurityException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS50S0110000_30(C1450730nkK c1450730nkK, int i) {
        this.$t = i;
        this.l0 = c1450730nkK;
    }

    public static final void onClick$0(ACListenerS50S0110000_30 aCListenerS50S0110000_30, DialogInterface dialogInterface, int i) throws SecurityException {
        C1450730nkK c1450730nkK = (C1450730nkK) aCListenerS50S0110000_30.l0;
        boolean z = aCListenerS50S0110000_30.z1;
        int i2 = C1450730nkK.x1;
        c1450730nkK.getClass();
        C1450890nka.LIZ("confirm_close_room_multi_anchor_link", null);
        c1450730nkK.AV(z);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS50S0110000_30 aCListenerS50S0110000_30, DialogInterface dialogInterface, int i) throws SecurityException {
        AbstractBinderC1450780nkP abstractBinderC1450780nkP;
        C1450730nkK c1450730nkK = (C1450730nkK) aCListenerS50S0110000_30.l0;
        boolean z = aCListenerS50S0110000_30.z1;
        int i2 = C1450730nkK.x1;
        c1450730nkK.getClass();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_QUIT_CLICKED;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        LiveFloatWindow liveFloatWindow = (LiveFloatWindow) LiveFloatWindowManager.get("control_view");
        if (liveFloatWindow != null && liveFloatWindow.isShowing()) {
            PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_CTRL_WINDOW_X;
            Integer numValueOf = Integer.valueOf(liveFloatWindow.getFloatView().getX());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, numValueOf);
            PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_CTRL_WINDOW_Y;
            Integer numValueOf2 = Integer.valueOf(liveFloatWindow.getFloatView().getY());
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, numValueOf2);
        }
        C1450890nka.LIZ("confirm_close_room", null);
        c1450730nkK.TV(1);
        C1450730nkK.KV();
        c1450730nkK.MV();
        if (c1450730nkK.G.booleanValue()) {
            InterfaceC1450130njM streamReporter = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getStreamReporter(c1450730nkK.N, new C1450800nkR());
            streamReporter.onStart();
            streamReporter.onStop(8);
        }
        c1450730nkK.OV(true);
        if (z && (abstractBinderC1450780nkP = c1450730nkK.K) != null) {
            abstractBinderC1450780nkP.startBgActivity();
        }
        dialogInterface.dismiss();
    }
}
