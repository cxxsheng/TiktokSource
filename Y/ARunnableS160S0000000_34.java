package Y;

import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;

/* loaded from: classes29.dex */
public class ARunnableS160S0000000_34 implements Runnable {
    public final int $t;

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

    public ARunnableS160S0000000_34(int i) {
        this.$t = i;
    }

    public static final void run$0(ARunnableS160S0000000_34 aRunnableS160S0000000_34) {
        EmojiServiceProxy.get().ee().LIZIZ();
    }

    public static final void run$1(ARunnableS160S0000000_34 aRunnableS160S0000000_34) {
        EmojiServiceProxy.get().LJI();
        HadesEmojiResManager.LIZ.LJIIIIZZ();
    }
}
