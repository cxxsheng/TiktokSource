package X;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.paging.EzPagingDiffQueue$calculate$1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0910, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0910 {
    public final ListUpdateCallback LIZ;
    public final Queue<DiffUtil.Callback> LIZIZ;
    public boolean LIZJ;
    public final CoroutineScope LIZLLL;

    public final void LIZ() {
        Object objCreateFailure;
        if (this.LIZJ || ((ConcurrentLinkedQueue) this.LIZIZ).isEmpty()) {
            return;
        }
        try {
            objCreateFailure = (DiffUtil.Callback) ((ConcurrentLinkedQueue) this.LIZIZ).poll();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ezl.pag2.ezp2", "act2nex", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        DiffUtil.Callback callback = (DiffUtil.Callback) objCreateFailure;
        if (callback != null) {
            this.LIZJ = true;
            BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new EzPagingDiffQueue$calculate$1(this, callback, null), 3, null);
        }
    }

    public AnonymousClass0910(ListUpdateCallback updateCallback) {
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        this.LIZ = updateCallback;
        this.LIZIZ = new ConcurrentLinkedQueue();
        this.LIZLLL = CoroutineScopeKt.MainScope();
    }
}
