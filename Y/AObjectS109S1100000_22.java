package Y;

import X.C0ZVG;
import X.C274780Aj3;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;

/* loaded from: classes16.dex */
public class AObjectS109S1100000_22 implements Observer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS109S1100000_22 aObjectS109S1100000_22, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == -10003) {
            ((LivePlayerClient) aObjectS109S1100000_22.l1).switchResolution(aObjectS109S1100000_22.s0);
        }
        ((LivePlayerClient) aObjectS109S1100000_22.l1).getEventHub().getSmoothSwitchResolutionError().removeObserver(aObjectS109S1100000_22);
    }

    public static final void onChanged$1(AObjectS109S1100000_22 aObjectS109S1100000_22, Object obj) {
        String currentResolution;
        ILivePlayerClient iLivePlayerClient;
        Integer num = (Integer) obj;
        if (num == null || num.intValue() != 0) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("is_auto", ProfileManager.VERSION);
            map.put("auto_type", "2");
            C0ZVG c0zvg = (C0ZVG) aObjectS109S1100000_22.l1;
            if (c0zvg == null || (iLivePlayerClient = c0zvg.c) == null || (currentResolution = iLivePlayerClient.getCurrentResolution()) == null) {
                currentResolution = "";
            }
            map.put("before_resolution", currentResolution);
            map.put("current_resolution", aObjectS109S1100000_22.s0);
            MiddlewareLiveLogger.inst().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public static final void onChanged$2(AObjectS109S1100000_22 aObjectS109S1100000_22, Object obj) {
        String currentResolution;
        ILivePlayerClient iLivePlayerClient;
        Integer num = (Integer) obj;
        if (num == null || num.intValue() != 0) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("is_auto", ProfileManager.VERSION);
            map.put("auto_type", "2");
            C0ZVG c0zvg = (C0ZVG) aObjectS109S1100000_22.l1;
            if (c0zvg == null || (iLivePlayerClient = c0zvg.c) == null || (currentResolution = iLivePlayerClient.getCurrentResolution()) == null) {
                currentResolution = "";
            }
            map.put("before_resolution", currentResolution);
            map.put("current_resolution", aObjectS109S1100000_22.s0);
            MiddlewareLiveLogger.inst().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public AObjectS109S1100000_22(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
