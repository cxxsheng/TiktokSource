package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.sve_core.AndroidLifeCycleEffect;
import com.bytedance.ies.sve_core.Store;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11rQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19673711rQ {
    public static final C19673811rR LIZJ(Fragment fragment) {
        Fragment fragmentFindFragmentByTag = fragment.getChildFragmentManager().findFragmentByTag("EFFECT_FRAGMENT_TAG");
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new C19673811rR();
            FragmentTransaction fragmentTransactionBeginTransaction = fragment.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, "EFFECT_FRAGMENT_TAG");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        if (!(fragmentFindFragmentByTag instanceof C19673811rR)) {
            fragmentFindFragmentByTag = null;
        }
        return (C19673811rR) fragmentFindFragmentByTag;
    }

    public static final Store LIZLLL(Fragment fragment) {
        if (fragment.getContext() instanceof FragmentActivity) {
            Context context = fragment.getContext();
            if (context != null) {
                ViewModel viewModel = new ViewModelProvider(fragment, ViewModelProvider.AndroidViewModelFactory.getInstance(((Activity) context).getApplication())).get((Class<ViewModel>) Store.class);
                Intrinsics.checkExpressionValueIsNotNull(viewModel, "ViewModelProvider(this,\n…tion))[Store::class.java]");
                return (Store) viewModel;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
        throw new RuntimeException("activity must FragmentActivity");
    }

    public static void LIZ(Fragment fragment, AndroidLifeCycleEffect androidLifeCycleEffect) {
        AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(186);
        C19673811rR c19673811rRLIZJ = LIZJ(fragment);
        if (c19673811rRLIZJ != null) {
            ((ArrayList) c19673811rRLIZJ.c).add(new C19674111rU(androidLifeCycleEffect, aFLambdaS397S0000000_39));
        }
    }

    public static InterfaceC19618611iX LJ(Fragment fragment, C19672811rH c19672811rH) {
        Store storeLIZLLL = LIZLLL(fragment);
        C19673811rR c19673811rRLIZJ = LIZJ(fragment);
        if (c19673811rRLIZJ != null) {
            ((ArrayList) c19673811rRLIZJ.d).add(c19672811rH);
        }
        return storeLIZLLL.bl1(c19672811rH, null);
    }

    public static final void LIZIZ(Fragment fragment, C19706811wl c19706811wl) {
        C19676611rt c19676611rt = C19676611rt.LIZIZ;
        C19673811rR c19673811rRLIZJ = LIZJ(fragment);
        if (c19673811rRLIZJ != null) {
            ((ArrayList) c19673811rRLIZJ.d).add(c19676611rt);
        }
        Store storeLIZLLL = LIZLLL(fragment);
        new Pair(storeLIZLLL.useState(c19676611rt, null, c19706811wl), new ALambdaS512S0200000_39(storeLIZLLL, c19676611rt, 163));
    }
}
