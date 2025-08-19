package Y;

import com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo;
import com.bytedance.ies.xelement.audiott.AudioEnginePlayer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class ARunnableS57S1100000_51 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void run$0(ARunnableS57S1100000_51 aRunnableS57S1100000_51) {
        LynxAlphaVideo.m483setSrc$lambda5((LynxAlphaVideo) aRunnableS57S1100000_51.l1, aRunnableS57S1100000_51.s0);
    }

    public static final void run$1(ARunnableS57S1100000_51 aRunnableS57S1100000_51) {
        LynxAlphaVideo.m484setSrc$lambda5$lambda4((LynxAlphaVideo) aRunnableS57S1100000_51.l1, aRunnableS57S1100000_51.s0);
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
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS57S1100000_51 aRunnableS57S1100000_51) {
        AudioEnginePlayer this$0 = (AudioEnginePlayer) aRunnableS57S1100000_51.l1;
        String jsonStr = aRunnableS57S1100000_51.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(jsonStr, "$jsonStr");
        this$0.LIZJ(jsonStr);
    }

    public static final void run$3(ARunnableS57S1100000_51 aRunnableS57S1100000_51) {
        AudioEnginePlayer this$0 = (AudioEnginePlayer) aRunnableS57S1100000_51.l1;
        String jsonStr = aRunnableS57S1100000_51.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(jsonStr, "$jsonStr");
        this$0.LIZJ(jsonStr);
    }

    public ARunnableS57S1100000_51(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
