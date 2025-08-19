package Y;

import com.bytedance.geckox.GeckoGlobalManager;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;

/* loaded from: classes45.dex */
public class ARunnableS146S0000000_4 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                BaseListFragmentPanel.lambda$onFollowFail$24();
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS146S0000000_4(int i) {
        this.$t = i;
    }

    public static final void run$1(ARunnableS146S0000000_4 aRunnableS146S0000000_4) {
        GeckoGlobalManager.inst().resumeAllUpdate();
    }
}
