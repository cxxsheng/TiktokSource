package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103580eiP implements InterfaceC1102410egW {
    public final C1103920eix LIZIZ;
    public final C1103550eiM LIZJ;
    public boolean LIZLLL;
    public final long LJ;
    public ITask.State LJFF;
    public ITask.Lifecycle LJI;
    public long LJII;

    @Override // com.ss.android.ugc.aweme.task.core.api.ITask
    public final ITask.Lifecycle LIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1102410egW
    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1102410egW
    public final C1103550eiM LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITask
    public final ITask.State LJFF() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITask
    public final C1103920eix LJII() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1103810eim
    public final long LJIIIIZZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1102410egW
    public final long getStartTime() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITask
    public final String getTaskKey() {
        C1102420egX c1102420egX = ITask.LIZ;
        String strLIZLLL = this.LIZIZ.LIZLLL();
        String strLJI = this.LIZIZ.LJI();
        c1102420egX.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZLLL);
        sb.append('_');
        sb.append(strLJI);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1103810eim
    public final void LJI(long j) {
        this.LJII = j;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITask
    public final void LIZIZ(ITask.State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.LJFF = state;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITask
    public final void LJ(ITask.Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "<set-?>");
        this.LJI = lifecycle;
    }

    public C1103580eiP(C1103920eix mTaskBean, C1103550eiM mVideoTaskData, long j, int i) {
        j = (i & 8) != 0 ? -1L : j;
        Intrinsics.checkNotNullParameter(mTaskBean, "mTaskBean");
        Intrinsics.checkNotNullParameter(mVideoTaskData, "mVideoTaskData");
        this.LIZIZ = mTaskBean;
        this.LIZJ = mVideoTaskData;
        this.LIZLLL = false;
        this.LJ = j;
        this.LJFF = ITask.State.INIT;
        this.LJI = ITask.Lifecycle.INIT;
        this.LJII = -1L;
    }
}
