package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.ss.android.ugc.aweme.compliance.api.utils.TimingCloseUtilsKt$countDown$1;
import com.ss.android.ugc.aweme.compliance.api.utils.TimingCloseUtilsKt$countDown$2;
import com.ss.android.ugc.aweme.compliance.api.utils.TimingCloseUtilsKt$countDown$3;
import com.ss.android.ugc.aweme.compliance.api.utils.TimingCloseUtilsKt$countDown$4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.08vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2317308vo {
    public static Job LIZ(int i, LifecycleCoroutineScope scope, Function1 onTick, Function0 function0, int i2) {
        if ((i2 & 32) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        return FlowKt.launchIn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.onStart(FlowKt.flowOn(FlowKt.flow(new TimingCloseUtilsKt$countDown$1(i, 1000L, null)), Dispatchers.getMain()), new TimingCloseUtilsKt$countDown$2(null, null)), new TimingCloseUtilsKt$countDown$3(function0, null)), new TimingCloseUtilsKt$countDown$4(onTick, null)), scope);
    }
}
