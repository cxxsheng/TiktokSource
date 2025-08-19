package Y;

import X.C04MV;
import X.C04NB;
import X.C16027069e;
import X.C1673506aA;
import X.C2359291HGy;
import X.C274780Aj3;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;

/* loaded from: classes23.dex */
public class AObjectS281S0000000_2 implements Observer {
    public final int $t;

    public static final void onChanged$4(AObjectS281S0000000_2 aObjectS281S0000000_2, Object obj) {
        LivePlayFragment.lambda$postOnViewModulePreparedAction$63((KVData) obj);
    }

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
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public AObjectS281S0000000_2(int i) {
        this.$t = i;
    }

    public static final void onChanged$0(AObjectS281S0000000_2 aObjectS281S0000000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            int iIntValue = num.intValue();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.onVideoRenderStall(Long.valueOf(iIntValue));
            }
        }
    }

    public static final void onChanged$1(AObjectS281S0000000_2 aObjectS281S0000000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            int iIntValue = num.intValue();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.onAudioStall(Long.valueOf(iIntValue));
            }
        }
    }

    public static final void onChanged$3(AObjectS281S0000000_2 aObjectS281S0000000_2, Object obj) {
        C1673506aA.LIZJ().LIZLLL(ToolbarButton.RECORD, new C04MV());
        C1673506aA.LIZJ().LIZLLL(ToolbarButton.RECORD_LANDSCAPE, new C04MV());
        C1673506aA.LIZJ().LIZLLL(ToolbarButton.RECORD_COMBINE, new C04MV());
    }

    public static final void onChanged$2(AObjectS281S0000000_2 aObjectS281S0000000_2, Object obj) {
        if (((Boolean) obj).booleanValue() && C04NB.LIZ.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new LiveEvent(6));
            HashMap map = new HashMap();
            map.put("leave_type", "draw");
            C16027069e.LIZJ(map);
            C2359291HGy.LIZLLL().sendLog("live_leave", map, C274780Aj3.class, Room.class);
        }
    }

    public static final void onChanged$5(AObjectS281S0000000_2 aObjectS281S0000000_2, Object obj) {
        if (((Boolean) obj).booleanValue() && C04NB.LIZ.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new LiveEvent(6));
            HashMap map = new HashMap();
            map.put("leave_type", "draw");
            C16027069e.LIZJ(map);
            C2359291HGy.LIZLLL().sendLog("live_leave", map, C274780Aj3.class, Room.class);
        }
    }
}
