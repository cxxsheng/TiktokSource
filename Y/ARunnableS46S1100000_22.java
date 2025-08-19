package Y;

import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.xelement.live.LivePlayerContainer;
import com.bytedance.ies.xelement.live.LynxLiveView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class ARunnableS46S1100000_22 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS46S1100000_22 aRunnableS46S1100000_22) {
        LynxLiveView this$0 = (LynxLiveView) aRunnableS46S1100000_22.l1;
        String str = aRunnableS46S1100000_22.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZJ(str);
    }

    public static final void run$2(ARunnableS46S1100000_22 aRunnableS46S1100000_22) {
        LynxLiveView this$0 = (LynxLiveView) aRunnableS46S1100000_22.l1;
        String str = aRunnableS46S1100000_22.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZ(str);
    }

    public static final void run$0(ARunnableS46S1100000_22 aRunnableS46S1100000_22) {
        AbsLivePlayerView playerView$x_element_live_release;
        ILivePlayerClient client;
        LynxLiveView this$0 = (LynxLiveView) aRunnableS46S1100000_22.l1;
        String str = aRunnableS46S1100000_22.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LivePlayerContainer view = this$0.getView();
        if (view != null && (playerView$x_element_live_release = view.getPlayerView$x_element_live_release()) != null && (client = playerView$x_element_live_release.getClient()) != null) {
            if (str == null) {
                str = "";
            }
            client.switchResolution(str);
        }
    }

    public ARunnableS46S1100000_22(LynxLiveView lynxLiveView, String str, int i) {
        this.$t = i;
        this.l1 = lynxLiveView;
        this.s0 = str;
    }
}
