package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568790qok extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "keepCleanMode";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        final Fragment fragmentLIZLLL;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        final boolean zOptBoolean = params.optBoolean("keep");
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keepCleanMode: ");
        sb.append(zOptBoolean);
        splashAdLogger.i("keepCleanMode", StringBuilderCache.release(sb));
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0qon
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1673720tXz c1673720tXz;
                    C1673830tYA<Boolean> c1673830tYA;
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
                    if (viewModelProviderLIZ != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (c1673830tYA = c1673720tXz.e) != null) {
                        c1673830tYA.setValue(Boolean.valueOf(zOptBoolean));
                    }
                }
            });
        }
    }
}
