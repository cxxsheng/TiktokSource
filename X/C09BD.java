package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.launch.LaunchTimeProvider;
import com.bytedance.qss.threads.CoroutinesExtKt$delay$1;
import com.bytedance.qss.threads.QssDispatcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.09BD, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09BD {
    public static void LIZ() {
        C0WT2 c0wt2 = new Runnable() { // from class: X.0WT2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LaunchTimeProvider.Companion.getClass();
                LaunchTimeProvider.IS_LAUNCHING = false;
            }
        };
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, QssDispatcher.LIZIZ, null, new CoroutinesExtKt$delay$1(ImSdkSlowDbOpCostLimitSettings.DEFAULT, c0wt2, null), 2, null);
    }
}
