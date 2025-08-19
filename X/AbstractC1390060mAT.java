package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0mAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1390060mAT extends AbstractC2201941Azt implements CoroutineScope {
    public C528780Khl a;
    public final CompletableJob b;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(this.b);
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        super.onDestroy();
        Job.DefaultImpls.cancel$default((Job) this.b, (CancellationException) null, 1, (Object) null);
    }

    @Override // com.bytedance.scene.Scene
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(' ');
        sb.append(this.a.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC1390060mAT(C528780Khl curModel) {
        Intrinsics.checkNotNullParameter(curModel, "curModel");
        this.a = curModel;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
    }
}
