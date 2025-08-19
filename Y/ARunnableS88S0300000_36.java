package Y;

import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.session.SessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;

/* loaded from: classes31.dex */
public class ARunnableS88S0300000_36 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void run$0(ARunnableS88S0300000_36 aRunnableS88S0300000_36) {
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel = (RipsSessionListMsgReadStateViewModel) aRunnableS88S0300000_36.l0;
        List list = (List) aRunnableS88S0300000_36.l1;
        RipsSessionListMsgReadStateViewModel.FROM from = (RipsSessionListMsgReadStateViewModel.FROM) aRunnableS88S0300000_36.l2;
        ripsSessionListMsgReadStateViewModel.getClass();
        ImTask.callInBackground("RipsSessionListMsgReadStateViewModel_syncSessionReadStateFromNet", new ACallableS65S0300000_36(ripsSessionListMsgReadStateViewModel, list, from, 0));
    }

    public static final void run$1(ARunnableS88S0300000_36 aRunnableS88S0300000_36) {
        SessionListMsgReadStateViewModel sessionListMsgReadStateViewModel = (SessionListMsgReadStateViewModel) aRunnableS88S0300000_36.l0;
        List list = (List) aRunnableS88S0300000_36.l1;
        SessionListMsgReadStateViewModel.FROM from = (SessionListMsgReadStateViewModel.FROM) aRunnableS88S0300000_36.l2;
        sessionListMsgReadStateViewModel.getClass();
        ImTask.callInBackground("SessionListMsgReadStateViewModel_syncSessionReadStateFromNet", new ACallableS65S0300000_36(sessionListMsgReadStateViewModel, list, from, 1));
    }

    public ARunnableS88S0300000_36(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
