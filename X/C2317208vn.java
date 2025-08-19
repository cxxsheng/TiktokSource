package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.ss.android.ugc.aweme.longervideo.landscape.common.FlowExtKt$countDown$1;
import com.ss.android.ugc.aweme.longervideo.landscape.common.FlowExtKt$countDown$2;
import com.ss.android.ugc.aweme.longervideo.landscape.common.FlowExtKt$countDown$3;
import com.ss.android.ugc.aweme.longervideo.landscape.common.FlowExtKt$countDown$4;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.08vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2317208vn {
    public static Job LIZ(int i, LifecycleCoroutineScope scope, Function1 onTick) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        return FlowKt.launchIn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.onStart(FlowKt.flowOn(FlowKt.flow(new FlowExtKt$countDown$1(i, 1000L, null)), Dispatchers.getMain()), new FlowExtKt$countDown$2(null, null)), new FlowExtKt$countDown$3(null, null)), new FlowExtKt$countDown$4(onTick, null)), scope);
    }
}
