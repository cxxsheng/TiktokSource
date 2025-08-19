package X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.Reference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0dxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractActivityC1074780dxx extends ChainLifecycleActivity implements InterfaceC1074790dxy {
    @Override // X.InterfaceC1074790dxy
    public boolean I0() {
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.com3.act.HandyActivity", "com_bytedance_ies_ugc_aweme_category_component_activity_HandyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        Bundle extras;
        Bundle arguments;
        Bundle extras2;
        Fragment fragmentLJJIJIL = LJJIJIL();
        if (fragmentLJJIJIL.getArguments() == null) {
            Intent intent = getIntent();
            if (intent != null) {
                extras2 = intent.getExtras();
            } else {
                extras2 = null;
            }
            fragmentLJJIJIL.setArguments(extras2);
        } else {
            Intent intent2 = getIntent();
            if (intent2 != null && (extras = intent2.getExtras()) != null && (arguments = fragmentLJJIJIL.getArguments()) != null) {
                arguments.putAll(extras);
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.hkp, fragmentLJJIJIL);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        C1486750ogQ c1486750ogQ = InterfaceC1074790dxy.LLLLJ;
        boolean zI0 = I0();
        c1486750ogQ.getClass();
        if (zI0) {
            final Reference referenceLIZLLL = C1074800dxz.LIZLLL(this);
            final Reference referenceLIZLLL2 = C1074800dxz.LIZLLL(fragmentLJJIJIL);
            getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks(referenceLIZLLL2, referenceLIZLLL) { // from class: X.0dtC
                public final /* synthetic */ Reference<Fragment> a;

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(fm, "fm");
                    Intrinsics.checkNotNullParameter(f, "f");
                    Intrinsics.checkNotNullParameter(v, "v");
                    Reference<Fragment> reference = this.a;
                    KProperty<Object> property = C1486750ogQ.LIZIZ[1];
                    Intrinsics.checkNotNullParameter(reference, "<this>");
                    Intrinsics.checkNotNullParameter(property, "property");
                    if (!Intrinsics.areEqual(f, reference.get())) {
                        return;
                    }
                    v.setFitsSystemWindows(true);
                    LogLevel logLevel = LogLevel.VERBOSE;
                }
            }, false);
        }
    }
}
