package X;

import com.bytedance.kmp.live.ug.livetab.skylight.util.CancellableTimer$startTimer$1;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* renamed from: X.08vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2316908vk {
    public Job LIZ;

    public final void LIZ(Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Job job = this.LIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LIZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CancellableTimer$startTimer$1(500L, action, null), 3, null);
    }
}
