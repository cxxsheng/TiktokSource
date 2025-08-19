package Y;

import X.C1104240ejT;
import X.C1104250ejU;
import com.ss.android.ugc.aweme.specact.undertake.UnderTakeTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;

/* loaded from: classes19.dex */
public class ARunnableS47S1100000_25 implements Runnable {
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
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS47S1100000_25 aRunnableS47S1100000_25) {
        UnderTakeTaskManager underTakeTaskManager = (UnderTakeTaskManager) aRunnableS47S1100000_25.l1;
        String str = aRunnableS47S1100000_25.s0;
        UnderTakeTaskManager underTakeTaskManager2 = UnderTakeTaskManager.INSTANCE;
        underTakeTaskManager.checkTaskInfo(str);
    }

    public static final void run$1(ARunnableS47S1100000_25 aRunnableS47S1100000_25) {
        UnderTakeTaskManager underTakeTaskManager = (UnderTakeTaskManager) aRunnableS47S1100000_25.l1;
        String str = aRunnableS47S1100000_25.s0;
        UnderTakeTaskManager underTakeTaskManager2 = UnderTakeTaskManager.INSTANCE;
        underTakeTaskManager.checkTaskInfo(str);
    }

    public static final void run$2(ARunnableS47S1100000_25 aRunnableS47S1100000_25) {
        UnderTakeTaskManager underTakeTaskManager = (UnderTakeTaskManager) aRunnableS47S1100000_25.l1;
        String str = aRunnableS47S1100000_25.s0;
        UnderTakeTaskManager underTakeTaskManager2 = UnderTakeTaskManager.INSTANCE;
        underTakeTaskManager.checkTaskInfo(str);
    }

    public static final void run$3(ARunnableS47S1100000_25 aRunnableS47S1100000_25) {
        UnderTakeTaskManager underTakeTaskManager = (UnderTakeTaskManager) aRunnableS47S1100000_25.l1;
        String str = aRunnableS47S1100000_25.s0;
        UnderTakeTaskManager underTakeTaskManager2 = UnderTakeTaskManager.INSTANCE;
        underTakeTaskManager.checkTaskInfo(str);
    }

    public static final void run$4(ARunnableS47S1100000_25 aRunnableS47S1100000_25) {
        C1104250ejU c1104250ejU = (C1104250ejU) aRunnableS47S1100000_25.l1;
        String str = aRunnableS47S1100000_25.s0;
        c1104250ejU.getClass();
        CampaignLogger.INSTANCE.i("UnderTakeTaskManager", "task finish, report time now");
        c1104250ejU.LIZJ.checkTaskInfo(str);
    }

    public static final void run$5(ARunnableS47S1100000_25 aRunnableS47S1100000_25) {
        C1104240ejT c1104240ejT = (C1104240ejT) aRunnableS47S1100000_25.l1;
        String str = aRunnableS47S1100000_25.s0;
        c1104240ejT.getClass();
        CampaignLogger.INSTANCE.i("UnderTakeTaskManager", "task finish, report time now");
        c1104240ejT.LIZJ.checkTaskInfo(str);
    }

    public ARunnableS47S1100000_25(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
