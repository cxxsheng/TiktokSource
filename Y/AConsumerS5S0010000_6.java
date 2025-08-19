package Y;

import X.C0BTH;
import X.C0C07;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.C295180Bar;
import X.C297250BeC;
import X.C312210C5o;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* loaded from: classes52.dex */
public class AConsumerS5S0010000_6 implements Consumer {
    public final int $t;
    public boolean z0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
        }
    }

    public AConsumerS5S0010000_6(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }

    public static final void accept$0(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLJILJIL;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$1(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LJLJJLL;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$12(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LIVE_BIG_PARTY_AUDIENCE_DEFAULT_OPEN_VIDEO;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$13(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLF;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$2(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLJILJIL;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$3(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LJLJJLL;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$4(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLF;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$7(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLF;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$9(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LIVE_BIG_PARTY_AUDIENCE_DEFAULT_OPEN_VIDEO;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$10(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJJIL;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        C295180Bar.LJJIZ(aConsumerS5S0010000_6.z0);
    }

    public static final void accept$5(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJJIL;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        C295180Bar.LJJIZ(aConsumerS5S0010000_6.z0);
    }

    public static final void accept$8(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        C295180Bar.LJJIZ(aConsumerS5S0010000_6.z0);
    }

    public static final void accept$11(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        String str;
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        boolean z = aConsumerS5S0010000_6.z0;
        HashMap map = new HashMap();
        map.put("connection_type", "live_chat");
        map.put("_param_live_platfom", "live");
        map.put("event_belong", "live");
        map.put("event_page", "live_take_detail");
        map.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        C297250BeC.LJIIIZ(Integer.valueOf(currentScene), map);
        C297250BeC.LJIILJJIL(map);
        C297250BeC.LJIILIIL(Integer.valueOf(currentScene), map);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (z) {
            str = "livesdk_admin_authorization_switch_open";
        } else {
            str = "livesdk_admin_authorization_switch_close";
        }
        iLiveLoggerLIZLLL.sendLog(str, map, C274780Aj3.class, Room.class);
    }

    public static final void accept$6(AConsumerS5S0010000_6 aConsumerS5S0010000_6, Object obj) {
        int i;
        String str;
        PluginProperty<Boolean> pluginProperty = C0C07.LLIIIILZ;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS5S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        if (aConsumerS5S0010000_6.z0) {
            i = 2;
        } else {
            i = 3;
        }
        RxBus.LIZJ().LIZ(new C312210C5o(i));
        boolean z = aConsumerS5S0010000_6.z0;
        HashMap map = new HashMap();
        C295180Bar.LJJIIZI(C0BTH.LIZ(), map);
        map.put("function_type", "ktv");
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("button_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_camera_permit_click", map, IRoom.class);
    }
}
