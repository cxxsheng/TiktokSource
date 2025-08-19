package Y;

import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;

/* loaded from: classes40.dex */
public class ARunnableS43S1000000_44 implements Runnable {
    public final int $t;
    public String s0;

    public static final void run$0(ARunnableS43S1000000_44 aRunnableS43S1000000_44) {
        ExcitingSdkMonitorUtils.monitorSDKCallbackError(aRunnableS43S1000000_44.s0);
    }

    public static final void run$1(ARunnableS43S1000000_44 aRunnableS43S1000000_44) {
        RewardLogUtils.aLogInfo(aRunnableS43S1000000_44.s0);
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

    public ARunnableS43S1000000_44(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
