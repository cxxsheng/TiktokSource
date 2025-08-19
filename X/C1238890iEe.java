package X;

import com.ss.android.ugc.aweme.launch.DelayWorkManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238890iEe extends DelayWorkManager.GroupWork {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DelayWorkManager g;

    @Override // com.ss.android.ugc.aweme.launch.DelayWorkManager.GroupWork
    public final DelayWorkManager.GroupWork LIZLLL() {
        return new C1238890iEe(this.g, this.a);
    }

    @Override // com.ss.android.ugc.aweme.launch.DelayWorkManager.GroupWork
    public final void LJFF() {
        Runnable runnableLJ;
        while (!this.d && (runnableLJ = LJ()) != null) {
            ((ExecutorService) this.g.LIZJ.getValue()).submit(runnableLJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1238890iEe(DelayWorkManager delayWorkManager, String groupName) {
        super(delayWorkManager, groupName);
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.g = delayWorkManager;
    }
}
