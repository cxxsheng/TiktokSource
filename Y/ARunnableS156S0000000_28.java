package Y;

import android.app.Activity;
import android.app.ActivityManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* loaded from: classes22.dex */
public class ARunnableS156S0000000_28 implements Runnable {
    public final int $t;

    public static final void run$1(ARunnableS156S0000000_28 aRunnableS156S0000000_28) {
    }

    public static final void run$3(ARunnableS156S0000000_28 aRunnableS156S0000000_28) {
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
                RedPointManager.y;
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS156S0000000_28(int i) {
        this.$t = i;
    }

    public static final void run$0(ARunnableS156S0000000_28 aRunnableS156S0000000_28) {
        for (Activity activity : ActivityStack.getActivityStack()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("restartApp activity=");
            sb.append(activity.getLocalClassName());
            sb.append(",state=");
            sb.append(activity.isFinishing());
            CrashlyticsWrapper.log("TimeLockHelper", StringBuilderCache.release(sb));
            if (activity.getLocalClassName().contains("DyPayRooterActivity")) {
                ((ActivityManager) activity.getSystemService("activity")).moveTaskToFront(activity.getTaskId(), 2);
                return;
            }
        }
    }
}
