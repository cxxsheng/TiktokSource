package Y;

import X.C17K4;
import X.C17K9;
import X.C17KB;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* loaded from: classes39.dex */
public class ARunnableS22S0301000_43 implements Runnable {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS22S0301000_43 aRunnableS22S0301000_43) {
        C17KB c17kb = (C17KB) aRunnableS22S0301000_43.l0;
        c17kb.l.UB((Room) aRunnableS22S0301000_43.l1, c17kb.f4427m, (RivalExtraInfo) aRunnableS22S0301000_43.l2, aRunnableS22S0301000_43.i3);
    }

    public static final void run$1(ARunnableS22S0301000_43 aRunnableS22S0301000_43) {
        C17K9 c17k9 = (C17K9) aRunnableS22S0301000_43.l0;
        Room room = (Room) aRunnableS22S0301000_43.l1;
        RivalExtraInfo rivalExtraInfo = (RivalExtraInfo) aRunnableS22S0301000_43.l2;
        int i = aRunnableS22S0301000_43.i3;
        ((C17K4) c17k9.f).UB(room, c17k9.h, rivalExtraInfo, i);
    }

    public ARunnableS22S0301000_43(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
