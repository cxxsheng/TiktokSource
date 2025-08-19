package Y;

import bolts.Task;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleApi;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public class ACallableS1S1010000_17 implements Callable {
    public final int $t;
    public String s0;
    public boolean z1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S1010000_17 aCallableS1S1010000_17) {
        SubtitleApi.LIZ.getClass();
        Task<SubmitAudioBody> taskQuery = SubtitleApi.Companion.LIZ().query(aCallableS1S1010000_17.s0, Boolean.valueOf(aCallableS1S1010000_17.z1));
        taskQuery.waitForCompletion();
        return taskQuery.getResult();
    }

    public static final Object call$1(ACallableS1S1010000_17 aCallableS1S1010000_17) {
        SubtitleApi.LIZ.getClass();
        Task<SubmitAudioBody> taskQuery = SubtitleApi.Companion.LIZ().query(aCallableS1S1010000_17.s0, Boolean.valueOf(aCallableS1S1010000_17.z1));
        taskQuery.waitForCompletion();
        return taskQuery.getResult();
    }

    public ACallableS1S1010000_17(String str, boolean z, int i) {
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }
}
