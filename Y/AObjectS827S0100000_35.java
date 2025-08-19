package Y;

import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.bytedance.android.shopping.deepfeed.weights.video.VideoCoverLayout;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinFansGroupCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes30.dex */
public class AObjectS827S0100000_35 implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS827S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS827S0100000_35 aObjectS827S0100000_35, Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj;
        String str = (String) obj2;
        String str2 = (String) obj3;
        JoinFansGroupCallback joinFansGroupCallback = (JoinFansGroupCallback) aObjectS827S0100000_35.l0;
        if (joinFansGroupCallback != null) {
            joinFansGroupCallback.onComplete(num, str, str2);
            return null;
        }
        return null;
    }

    public static final Object invoke$0(AObjectS827S0100000_35 aObjectS827S0100000_35, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        long jLongValue3 = ((Number) obj3).longValue();
        if (jLongValue != -1 && jLongValue2 != -1) {
            long j = jLongValue2 - jLongValue;
            float f = (jLongValue3 - jLongValue) / j;
            try {
                VideoCoverLayout videoProgressContainer = ((DeepFeedProductHeaderView) aObjectS827S0100000_35.l0).getVideoProgressContainer();
                if (videoProgressContainer != null) {
                    videoProgressContainer.setProgress(f);
                }
                VideoCoverLayout videoProgressContainer2 = ((DeepFeedProductHeaderView) aObjectS827S0100000_35.l0).getVideoProgressContainer();
                if (videoProgressContainer2 != null) {
                    videoProgressContainer2.setTotalDuration(j);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.DeepFeedProductHeaderView$videoPlayProgressUpdateListener$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }
}
