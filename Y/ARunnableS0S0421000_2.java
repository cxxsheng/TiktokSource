package Y;

import X.C04LQ;
import X.C1115204Hr;
import X.C1115304Hs;
import X.C1116204Ib;
import X.C1127704Mm;
import X.C1228960hyd;
import X.C277830Any;
import X.InterfaceC1126704Mc;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes23.dex */
public class ARunnableS0S0421000_2 implements Runnable {
    public final int $t;
    public int i6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;
    public boolean z5;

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

    public static final void run$0(ARunnableS0S0421000_2 aRunnableS0S0421000_2) {
        boolean z;
        final C1115204Hr c1115204Hr = (C1115204Hr) aRunnableS0S0421000_2.l0;
        Map map = (Map) aRunnableS0S0421000_2.l1;
        C1116204Ib c1116204Ib = (C1116204Ib) aRunnableS0S0421000_2.l2;
        boolean z2 = aRunnableS0S0421000_2.z4;
        ILivePlatformPlayer iLivePlatformPlayer = (ILivePlatformPlayer) aRunnableS0S0421000_2.l3;
        final int i = aRunnableS0S0421000_2.i6;
        boolean z3 = aRunnableS0S0421000_2.z5;
        c1115204Hr.getClass();
        C277830Any.LJIIJ(C1115204Hr.LJIILL(c1116204Ib), map);
        if (z2 && c1115204Hr.LJIJ() && c1116204Ib.LJIIIZ != null && iLivePlatformPlayer != null && iLivePlatformPlayer.LJJLIIIJLLLLLLLZ(EndReason.USER_CLOSE.INSTANCE)) {
            C1115304Hs c1115304Hs = c1115204Hr.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sourceUserClose");
            sb.append(i);
            sb.append("Smooth1");
            c1115304Hs.LIZLLL(i, z3, StringBuilderCache.release(sb));
            return;
        }
        boolean z4 = true;
        if (C04LQ.LIZ.getValue().booleanValue() && c1116204Ib.LJIIIZ != null) {
            z = true;
        } else {
            z = false;
        }
        RoomSession roomSession = c1115204Hr.k.LIZLLL;
        if (roomSession == null || !"live_cell".equals(roomSession.LJFF.getEnterMethod())) {
            z4 = false;
        }
        if (z && z4) {
            EventBus.getDefault().post(new C1127704Mm());
            C1228960hyd.LIZ(c1116204Ib.LJIIIZ, z3, new InterfaceC1126704Mc() { // from class: X.04Kg
                @Override // X.InterfaceC1126704Mc
                public final void LIZ(boolean z5) {
                    c1115204Hr.LJIJI(i, "NoSmooth1");
                }
            });
        } else {
            c1115204Hr.LJIJI(i, "NoSmooth1");
        }
    }

    public static final void run$1(ARunnableS0S0421000_2 aRunnableS0S0421000_2) {
        boolean z;
        final C1115204Hr c1115204Hr = (C1115204Hr) aRunnableS0S0421000_2.l0;
        Map map = (Map) aRunnableS0S0421000_2.l1;
        C1116204Ib c1116204Ib = (C1116204Ib) aRunnableS0S0421000_2.l2;
        boolean z2 = aRunnableS0S0421000_2.z4;
        ILivePlatformPlayer iLivePlatformPlayer = (ILivePlatformPlayer) aRunnableS0S0421000_2.l3;
        final int i = aRunnableS0S0421000_2.i6;
        boolean z3 = aRunnableS0S0421000_2.z5;
        c1115204Hr.getClass();
        C277830Any.LJIIJ(C1115204Hr.LJIILL(c1116204Ib), map);
        if (z2 && c1115204Hr.LJIJ() && c1116204Ib.LJIIIZ != null && iLivePlatformPlayer != null && iLivePlatformPlayer.LJJLIIIJLLLLLLLZ(EndReason.USER_CLOSE.INSTANCE)) {
            C1115304Hs c1115304Hs = c1115204Hr.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sourceUserClose");
            sb.append(i);
            sb.append("Smooth2");
            c1115304Hs.LIZLLL(i, z3, StringBuilderCache.release(sb));
            return;
        }
        boolean z4 = true;
        if (C04LQ.LIZ.getValue().booleanValue() && c1116204Ib.LJIIIZ != null) {
            z = true;
        } else {
            z = false;
        }
        RoomSession roomSession = c1115204Hr.k.LIZLLL;
        if (roomSession == null || !"live_cell".equals(roomSession.LJFF.getEnterMethod())) {
            z4 = false;
        }
        if (z && z4) {
            EventBus.getDefault().post(new C1127704Mm());
            C1228960hyd.LIZ(c1116204Ib.LJIIIZ, z3, new InterfaceC1126704Mc() { // from class: X.04Kh
                @Override // X.InterfaceC1126704Mc
                public final void LIZ(boolean z5) {
                    c1115204Hr.LJIJI(i, "NoSmooth2");
                }
            });
        } else {
            c1115204Hr.LJIJI(i, "NoSmooth2");
        }
    }

    public ARunnableS0S0421000_2(C1115204Hr c1115204Hr, Map map, C1116204Ib c1116204Ib, boolean z, ILivePlatformPlayer iLivePlatformPlayer, int i, boolean z2, int i2) {
        this.$t = i2;
        this.l0 = c1115204Hr;
        this.l1 = map;
        this.l2 = c1116204Ib;
        this.z4 = z;
        this.l3 = iLivePlatformPlayer;
        this.i6 = i;
        this.z5 = z2;
    }
}
