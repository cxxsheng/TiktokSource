package X;

import Y.ARunnableS47S1100000_25;
import com.ss.android.ugc.aweme.specact.undertake.UnderTakeTaskManager;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;

/* renamed from: X.0ejU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104250ejU implements InterfaceC784100Uib {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ ITask LIZIZ;
    public final /* synthetic */ UnderTakeTaskManager LIZJ;

    @Override // X.InterfaceC784100Uib
    public final void LIZ(ITask.State state, ITask.State state2) {
        if (state2 == ITask.State.FINISH) {
            this.LIZJ.mHandler.post(new ARunnableS47S1100000_25(this, this.LIZ, 4));
            TaskServiceImpl.LJJII().LJIJI(this.LIZIZ, this);
        } else {
            if (state2 != ITask.State.ERROR) {
                return;
            }
            TaskServiceImpl.LJJII().LJIJI(this.LIZIZ, this);
        }
    }

    public C1104250ejU(UnderTakeTaskManager underTakeTaskManager, String str, ITask iTask) {
        this.LIZJ = underTakeTaskManager;
        this.LIZ = str;
        this.LIZIZ = iTask;
    }
}
