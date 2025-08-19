package X;

import Y.AObjectS158S0100000_20;
import Y.ARunnableS157S0200000_20;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831880WdT {
    @JvmStatic
    public static NextLiveData LIZJ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ((C831890WdU) ViewModelProviders.of(context).get(C831890WdU.class)).a;
    }

    @JvmStatic
    public static FragmentActivity LIZLLL(Context context) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            return LIZLLL(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static LifecycleOwner LJ(Context context) {
        if (context instanceof LifecycleOwner) {
            return (LifecycleOwner) context;
        }
        if (context instanceof ContextWrapper) {
            return LJ(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @JvmStatic
    public static void LJFF(Context context, Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZLLL = LIZLLL(context);
        if (fragmentActivityLIZLLL != null) {
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                LIZJ(fragmentActivityLIZLLL).removeObserver(observer);
            } else {
                MainThreadExecutor.INSTANCE.execute(new ARunnableS157S0200000_20(fragmentActivityLIZLLL, observer, 8));
            }
        }
    }

    @JvmStatic
    public static void LIZ(Context context, Context context2, InterfaceC831900WdV interfaceC831900WdV) {
        if (context != null && context2 != null) {
            FragmentActivity fragmentActivityLIZLLL = LIZLLL(context);
            LifecycleOwner lifecycleOwnerLJ = LJ(context);
            if (fragmentActivityLIZLLL != null && lifecycleOwnerLJ != null) {
                LIZIZ(fragmentActivityLIZLLL, lifecycleOwnerLJ, interfaceC831900WdV);
                return;
            }
            return;
        }
        CrashlyticsWrapper.log("cannot add ConfigChangedListener:context,owner or listener = nul");
    }

    @JvmStatic
    public static void LIZIZ(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, InterfaceC831900WdV interfaceC831900WdV) {
        if (fragmentActivity != null && lifecycleOwner != null) {
            AObjectS158S0100000_20 aObjectS158S0100000_20 = new AObjectS158S0100000_20(interfaceC831900WdV, 143);
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                LIZJ(fragmentActivity).observe(lifecycleOwner, aObjectS158S0100000_20);
                return;
            } else {
                MainThreadExecutor.INSTANCE.execute(new RunnableC831810WdM(fragmentActivity, lifecycleOwner, aObjectS158S0100000_20));
                return;
            }
        }
        CrashlyticsWrapper.log("cannot add ConfigChangedListener:context,owner or listener = nul");
    }
}
