package Y;

import X.C0RXV;
import X.C0RZ0;
import X.C702060RYz;
import android.content.Context;
import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class AContinuationS28S0210000_16 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static final Object then$0(AContinuationS28S0210000_16 aContinuationS28S0210000_16, Task task) {
        AVChallenge next;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aContinuationS28S0210000_16.l0;
        Context context = (Context) aContinuationS28S0210000_16.l1;
        boolean z = aContinuationS28S0210000_16.z2;
        if (C0RZ0.LIZIZ) {
            return Boolean.valueOf(taskCompletionSource.LIZ.trySetCancelled());
        }
        List<? extends AVChallenge> list = (List) task.getResult();
        Iterator<? extends AVChallenge> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next != null && next.getStickerId() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Bundle bundle = new Bundle();
        ChallengeCenter challengeCenter = new ChallengeCenter(new ArrayList(), new HashMap());
        challengeCenter.offerChallenges(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, list);
        C0RXV.LJFF(challengeCenter);
        bundle.putSerializable("challenge_center", challengeCenter);
        if (next != null && next.getStickerId() != null) {
            C0RZ0.LIZJ(context, next.getStickerId(), bundle, taskCompletionSource, Boolean.valueOf(z));
            return null;
        }
        taskCompletionSource.trySetResult(bundle);
        return null;
    }

    public static final Object then$1(AContinuationS28S0210000_16 aContinuationS28S0210000_16, Task task) {
        AVChallenge next;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aContinuationS28S0210000_16.l0;
        Context context = (Context) aContinuationS28S0210000_16.l1;
        boolean z = aContinuationS28S0210000_16.z2;
        if (C702060RYz.LIZIZ) {
            return Boolean.valueOf(taskCompletionSource.LIZ.trySetCancelled());
        }
        List<? extends AVChallenge> list = (List) task.getResult();
        Iterator<? extends AVChallenge> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next != null && next.getStickerId() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Bundle bundle = new Bundle();
        ChallengeCenter challengeCenter = new ChallengeCenter(new ArrayList(), new HashMap());
        challengeCenter.offerChallenges(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, list);
        C0RXV.LJFF(challengeCenter);
        bundle.putSerializable("challenge_center", challengeCenter);
        if (next != null && next.getStickerId() != null) {
            C702060RYz.LIZJ(context, next.getStickerId(), bundle, taskCompletionSource, Boolean.valueOf(z));
            return null;
        }
        taskCompletionSource.trySetResult(bundle);
        return null;
    }

    public AContinuationS28S0210000_16(TaskCompletionSource taskCompletionSource, Context context, boolean z, int i) {
        this.$t = i;
        this.l0 = taskCompletionSource;
        this.l1 = context;
        this.z2 = z;
    }
}
