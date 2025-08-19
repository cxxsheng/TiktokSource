package Y;

import com.minigame.merge.miniapp.GameModuleManagerServiceImpl;

/* loaded from: classes4.dex */
public class ARunnableS148S0000000_11 implements Runnable {
    public final int $t;

    public static final void run$1(ARunnableS148S0000000_11 aRunnableS148S0000000_11) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                GameModuleManagerServiceImpl.lambda$getGameActivity$0();
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS148S0000000_11(int i) {
        this.$t = i;
    }
}
