package Y;

import X.C20640315iw;
import X.C2237311Cak;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDebugMobRepeatReportDetectSetting;

/* loaded from: classes44.dex */
public class AContinuationS13S0001000_48 implements Continuation {
    public final int $t;
    public int i0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public AContinuationS13S0001000_48(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final Object then$0(AContinuationS13S0001000_48 aContinuationS13S0001000_48, Task task) {
        if (ImDebugMobRepeatReportDetectSetting.LIZ()) {
            int i = C2237311Cak.LIZ;
            C2237311Cak.LIZ("message_notice_show", String.valueOf(aContinuationS13S0001000_48.i0));
        }
        ((C20640315iw) IMProxy.get().getMobService()).LJIL(null);
        return null;
    }

    public static final Object then$1(AContinuationS13S0001000_48 aContinuationS13S0001000_48, Task task) {
        if (ImDebugMobRepeatReportDetectSetting.LIZ()) {
            int i = C2237311Cak.LIZ;
            C2237311Cak.LIZ("message_notice_show", String.valueOf(aContinuationS13S0001000_48.i0));
        }
        ((C20640315iw) IMProxy.get().getMobService()).LJIL(null);
        return null;
    }
}
