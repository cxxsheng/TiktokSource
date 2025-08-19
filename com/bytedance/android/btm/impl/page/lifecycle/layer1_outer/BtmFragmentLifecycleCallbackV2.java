package com.bytedance.android.btm.impl.page.lifecycle.layer1_outer;

import X.C2303911Ezy;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer2.FragmentFilter;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.page.unknown.UnknownDialogFragmentCallback;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class BtmFragmentLifecycleCallbackV2 extends FragmentManager.FragmentLifecycleCallbacks {
    public static final BtmFragmentLifecycleCallbackV2 a = new BtmFragmentLifecycleCallbackV2();

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        ALogger.INSTANCE.btmLayer1("BtmFragmentLifecycleCallbackV2_onFragmentDestroyed", false, new ALambdaS137S1000000_50(fragment.getClass().getName(), 20));
        NativeStateWriter.LIZJ(fragment);
        FragmentFilter.LJIILJJIL.LJIIIZ(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        ALogger.INSTANCE.btmLayer1("BtmFragmentLifecycleCallbackV2_onFragmentViewDestroyed", false, new ALambdaS137S1000000_50(fragment.getClass().getName(), 24));
        FragmentFilter.LJIILJJIL.getClass();
        FragmentFilter.LJIIL(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        PageProp pageProp;
        ALogger.INSTANCE.btmLayer1("BtmFragmentLifecycleCallbackV2_onFragmentPaused", false, new ALambdaS137S1000000_50(fragment.getClass().getName(), 21));
        NativeStateWriter.LIZLLL(fragment);
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(fragment);
        if (pageInfoStackLJIIIIZZ != null && (pageProp = pageInfoStackLJIIIIZZ.getPageProp()) != null && pageProp.getAuto()) {
            FragmentFilter.LJIILJJIL.LIZLLL(fragment, PauseFuncOrigin.System);
        }
        if (fragment instanceof DialogFragment) {
            UnknownDialogFragmentCallback.b.onFragmentPaused(fragmentManager, fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        PageProp pageProp;
        ALogger.INSTANCE.btmLayer1("BtmFragmentLifecycleCallbackV2_onFragmentResumed", false, new ALambdaS137S1000000_50(fragment.getClass().getName(), 22));
        NativeStateWriter.LJ(fragment);
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(fragment);
        if (pageInfoStackLJIIIIZZ != null && (pageProp = pageInfoStackLJIIIIZZ.getPageProp()) != null && pageProp.getAuto()) {
            FragmentFilter.LJIILJJIL.LJ(fragment, ResumeFuncOrigin.System);
        }
        if (fragment instanceof DialogFragment) {
            UnknownDialogFragmentCallback.b.onFragmentResumed(fragmentManager, fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        FragmentFilter.LJIILJJIL.getClass();
        FragmentFilter.LJIIJ(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, final Bundle bundle) {
        final String name = fragment.getClass().getName();
        ALogger.INSTANCE.btmLayer1("BtmFragmentLifecycleCallbackV2_onFragmentCreated", false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.BtmFragmentLifecycleCallbackV2.onFragmentCreated.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append(", ");
                sb.append(bundle);
                return StringBuilderCache.release(sb);
            }
        });
        NativeStateWriter.LIZIZ(fragment);
        C2303911Ezy.LIZ(fragment, bundle);
        if (fragment instanceof DialogFragment) {
            UnknownDialogFragmentCallback.b.onFragmentCreated(fragmentManager, fragment, bundle);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentPreCreated(FragmentManager fragmentManager, Fragment fragment, final Bundle bundle) throws JSONException {
        final String name = fragment.getClass().getName();
        ALogger.INSTANCE.btmLayer1("BtmFragmentLifecycleCallbackV2_onFragmentPreCreated", false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.BtmFragmentLifecycleCallbackV2.onFragmentPreCreated.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append(", ");
                sb.append(bundle);
                return StringBuilderCache.release(sb);
            }
        });
        FragmentFilter.LJIILJJIL.getClass();
        FragmentFilter.LJIIIIZZ(fragment, bundle, null);
        NativeStateWriter.LIZIZ(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        ALogger.INSTANCE.btmLayer1("BtmFragmentLifecycleCallbackV2_onFragmentSaveInstanceState", false, new ALambdaS137S1000000_50(fragment.getClass().getName(), 23));
        FragmentFilter.LJIILJJIL.getClass();
        if (BtmPageRecorder.LJIIIIZZ(fragment) != null) {
            BtmPageLifecycleCallbackV2.LJFF(fragment, bundle);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, final Bundle bundle) {
        final String name = fragment.getClass().getName();
        ALogger.INSTANCE.btmLayer1("BtmFragmentLifecycleCallbackV2_onFragmentViewCreated", false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.BtmFragmentLifecycleCallbackV2.onFragmentViewCreated.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append(", ");
                sb.append(bundle);
                return StringBuilderCache.release(sb);
            }
        });
    }
}
