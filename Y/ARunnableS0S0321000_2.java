package Y;

import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import java.util.Map;

/* loaded from: classes23.dex */
public class ARunnableS0S0321000_2 implements Runnable {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;
    public boolean z4;

    public static final void run$0(ARunnableS0S0321000_2 aRunnableS0S0321000_2) {
        ((LivePlayFragment) aRunnableS0S0321000_2.l0).lambda$tryUserClose$104((Map) aRunnableS0S0321000_2.l1, aRunnableS0S0321000_2.z3, (ILivePlatformPlayer) aRunnableS0S0321000_2.l2, aRunnableS0S0321000_2.i5, aRunnableS0S0321000_2.z4);
    }

    public static final void run$1(ARunnableS0S0321000_2 aRunnableS0S0321000_2) {
        ((LivePlayFragment) aRunnableS0S0321000_2.l0).lambda$tryUserClose$107((Map) aRunnableS0S0321000_2.l1, aRunnableS0S0321000_2.z3, (ILivePlatformPlayer) aRunnableS0S0321000_2.l2, aRunnableS0S0321000_2.i5, aRunnableS0S0321000_2.z4);
    }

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

    public ARunnableS0S0321000_2(LivePlayFragment livePlayFragment, Map map, boolean z, ILivePlatformPlayer iLivePlatformPlayer, int i, boolean z2, int i2) {
        this.$t = i2;
        this.l0 = livePlayFragment;
        this.l1 = map;
        this.z3 = z;
        this.l2 = iLivePlatformPlayer;
        this.i5 = i;
        this.z4 = z2;
    }
}
