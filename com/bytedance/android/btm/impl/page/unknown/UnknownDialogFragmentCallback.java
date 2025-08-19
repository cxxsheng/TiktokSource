package com.bytedance.android.btm.impl.page.unknown;

import X.C20299314Oe;
import X.C2302881EyJ;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.HybridContainerFinder;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import java.util.WeakHashMap;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class UnknownDialogFragmentCallback extends FragmentManager.FragmentLifecycleCallbacks {
    public static final UnknownDialogFragmentCallback b = new UnknownDialogFragmentCallback();
    public static final WeakHashMap<Fragment, C20299314Oe> a = new WeakHashMap<>();

    public static void LIZ(Fragment fragment, C20299314Oe c20299314Oe) {
        UnknownPageInfo unknownPageInfoLIZJ = C2302881EyJ.LIZJ(fragment);
        if (c20299314Oe.LIZJ) {
            C2302881EyJ.LIZ(fragment);
        }
        ALogger.INSTANCE.btmUnknown("UnknownDialogFragment_Paused", false, new ALambdaS566S0200000_41(c20299314Oe, unknownPageInfoLIZJ, 3));
        UnionBufferQueue.LIZIZ(unknownPageInfoLIZJ, unknownPageInfoLIZJ.getBufferBtm());
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        C20299314Oe c20299314Oe;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJLIJ() == 1 && (c20299314Oe = a.get(fragment)) != null) {
            Boolean bool = c20299314Oe.LIZIZ;
            if (bool == null) {
                c20299314Oe.LIZ = SystemClock.elapsedRealtime();
            } else {
                if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    return;
                }
                C2302881EyJ.LIZ(fragment);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        WeakHashMap<Fragment, C20299314Oe> weakHashMap;
        C20299314Oe c20299314Oe;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJLIJ() == 1 && (c20299314Oe = (weakHashMap = a).get(fragment)) != null) {
            Boolean bool = c20299314Oe.LIZIZ;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                LIZ(fragment, c20299314Oe);
                return;
            }
            if (!c20299314Oe.LIZJ) {
                return;
            }
            String str = BtmPageRecorder.LIZ;
            if (BtmPageRecorder.LIZ(fragment)) {
                weakHashMap.remove(fragment);
            } else {
                if (SystemClock.elapsedRealtime() - c20299314Oe.LIZ <= 5000) {
                    return;
                }
                c20299314Oe.LIZIZ = bool2;
                LIZ(fragment, c20299314Oe);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJLIJ() != 1) {
            return;
        }
        String str = BtmPageRecorder.LIZ;
        if (!BtmPageRecorder.LIZ(fragment)) {
            String str2 = HybridContainerFinder.LIZ;
            if (HybridContainerFinder.LIZIZ(fragment)) {
                a.put(fragment, new C20299314Oe());
            }
        }
    }
}
