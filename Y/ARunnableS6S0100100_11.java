package Y;

import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;

/* loaded from: classes4.dex */
public class ARunnableS6S0100100_11 implements Runnable {
    public final int $t;
    public long j1;
    public Object l0;

    public static final void run$0(ARunnableS6S0100100_11 aRunnableS6S0100100_11) {
        ((MiniGameActivityProxyHelper) aRunnableS6S0100100_11.l0).lambda$detectBlank$24(aRunnableS6S0100100_11.j1);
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

    public static final void run$1(ARunnableS6S0100100_11 aRunnableS6S0100100_11) {
        AppbrandLiveWindow appbrandLiveWindow = (AppbrandLiveWindow) aRunnableS6S0100100_11.l0;
        long j = aRunnableS6S0100100_11.j1;
        appbrandLiveWindow.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已在游戏停留");
        sb.append(j);
        sb.append("s");
        appbrandLiveWindow.LJII(1, StringBuilderCache.release(sb), true);
    }

    public ARunnableS6S0100100_11(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
