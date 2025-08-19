package X;

import android.view.View;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiComputingOptimizeExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Z3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897820Z3x {
    public static final void LIZ(final RecyclerViewAbstract recyclerViewAbstract, final View view, final Function1<? super RecyclerViewAbstract, Unit> callback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new Runnable() { // from class: X.0Z3w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!((Boolean) AiComputingOptimizeExp.LIZ.getValue()).booleanValue() ? recyclerViewAbstract.LJIJ() || recyclerViewAbstract.LJII() != 0 : recyclerViewAbstract.LJIJ()) {
                    TimonTransmit.android_view_View_post(view, this);
                } else {
                    callback.invoke(recyclerViewAbstract);
                }
            }
        }.run();
    }
}
