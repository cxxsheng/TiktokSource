package X;

import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.listen.v2.viewholder.LACompilationGaussVH$bind$2;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: X.0916, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0916 extends C097V implements CoroutineScope {
    public CoroutineContext b;
    public LACompilationGaussVH$bind$2 c;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0916(DuxImageView v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.b = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    }
}
