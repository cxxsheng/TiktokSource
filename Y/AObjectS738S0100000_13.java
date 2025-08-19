package Y;

import X.C0LMC;
import X.C1866710yZG;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public class AObjectS738S0100000_13 implements Function2 {
    public final int $t;
    public Object l0;

    public static final Object invoke$4(AObjectS738S0100000_13 aObjectS738S0100000_13, Object obj, Object obj2) {
        C0LMC.LLJLILLLLZIIL((C0LMC) aObjectS738S0100000_13.l0, (Aweme) obj2);
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS738S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AObjectS738S0100000_13(VideoPlayEvent videoPlayEvent, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = videoPlayEvent;
        } else {
            this.l0 = videoPlayEvent;
        }
    }

    public static final Object invoke$0(AObjectS738S0100000_13 aObjectS738S0100000_13, Object obj, Object obj2) {
        ((VideoPlayEvent) aObjectS738S0100000_13.l0).LIZLLL((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$1(AObjectS738S0100000_13 aObjectS738S0100000_13, Object obj, Object obj2) {
        String str = (String) obj;
        if (str != null && !str.isEmpty()) {
            ((HashMap) aObjectS738S0100000_13.l0).put("group_owner_uid", str);
            C1866710yZG.LJFF("click_close_auto_syn_notice", (HashMap) aObjectS738S0100000_13.l0);
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS738S0100000_13 aObjectS738S0100000_13, Object obj, Object obj2) {
        String str = (String) obj;
        if (str != null && !str.isEmpty()) {
            ((Map) aObjectS738S0100000_13.l0).put("group_owner_uid", str);
            C1866710yZG.LJFF("im_group_management_enter", (Map) aObjectS738S0100000_13.l0);
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS738S0100000_13 aObjectS738S0100000_13, Object obj, Object obj2) {
        VideoPlayEvent videoPlayEvent = (VideoPlayEvent) aObjectS738S0100000_13.l0;
        videoPlayEvent.getClass();
        videoPlayEvent.LJ((String) obj, (String) obj2, InterfaceC1992507kW.LIZ);
        return videoPlayEvent;
    }
}
