package Y;

import X.C2359291HGy;
import X.C274780Aj3;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;

/* loaded from: classes16.dex */
public class AObjectS11S2000000_22 implements Observer {
    public final int $t;
    public String s0;
    public String s1;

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
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS11S2000000_22 aObjectS11S2000000_22, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() < 0) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("oritation", "vertical");
            map.put("is_auto", ProfileManager.VERSION);
            map.put("before_resolution", aObjectS11S2000000_22.s0);
            map.put("current_resolution", aObjectS11S2000000_22.s1);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public static final void onChanged$1(AObjectS11S2000000_22 aObjectS11S2000000_22, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("oritation", "vertical");
            map.put("is_auto", ProfileManager.VERSION);
            map.put("before_resolution", aObjectS11S2000000_22.s0);
            map.put("current_resolution", aObjectS11S2000000_22.s1);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public static final void onChanged$2(AObjectS11S2000000_22 aObjectS11S2000000_22, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() < 0) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("oritation", "horizontal");
            map.put("is_auto", ProfileManager.VERSION);
            map.put("before_resolution", aObjectS11S2000000_22.s0);
            map.put("current_resolution", aObjectS11S2000000_22.s1);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public static final void onChanged$3(AObjectS11S2000000_22 aObjectS11S2000000_22, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("oritation", "horizontal");
            map.put("is_auto", ProfileManager.VERSION);
            map.put("before_resolution", aObjectS11S2000000_22.s0);
            map.put("current_resolution", aObjectS11S2000000_22.s1);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public static final void onChanged$4(AObjectS11S2000000_22 aObjectS11S2000000_22, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() < 0) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("oritation", "horizontal");
            map.put("is_auto", ProfileManager.VERSION);
            map.put("before_resolution", aObjectS11S2000000_22.s0);
            map.put("current_resolution", aObjectS11S2000000_22.s1);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public static final void onChanged$5(AObjectS11S2000000_22 aObjectS11S2000000_22, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("oritation", "horizontal");
            map.put("is_auto", ProfileManager.VERSION);
            map.put("before_resolution", aObjectS11S2000000_22.s0);
            map.put("current_resolution", aObjectS11S2000000_22.s1);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public static final void onChanged$6(AObjectS11S2000000_22 aObjectS11S2000000_22, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() < 0) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("oritation", "vertical");
            map.put("is_auto", ProfileManager.VERSION);
            map.put("before_resolution", aObjectS11S2000000_22.s0);
            map.put("current_resolution", aObjectS11S2000000_22.s1);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public static final void onChanged$7(AObjectS11S2000000_22 aObjectS11S2000000_22, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            HashMap map = new HashMap();
            map.put("errorcode", num.toString());
            map.put("oritation", "vertical");
            map.put("is_auto", ProfileManager.VERSION);
            map.put("before_resolution", aObjectS11S2000000_22.s0);
            map.put("current_resolution", aObjectS11S2000000_22.s1);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        }
    }

    public AObjectS11S2000000_22(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
