package X;

import android.database.DataSetObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N8I, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N8I {
    public int LIZ;
    public final /* synthetic */ C0N8J LIZIZ;

    public C0N8I(C0N8J c0n8j) {
        this.LIZIZ = c0n8j;
        DataSetObserver dataSetObserver = new DataSetObserver() { // from class: X.0N8M
            @Override // android.database.DataSetObserver
            public final void onChanged() {
                this.LIZ.LIZ(true);
            }
        };
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: X.0N8L
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                Intrinsics.checkNotNullParameter(event, "<unused var>");
                this.a.LIZ(false);
            }
        };
        this.LIZ = -1;
        c0n8j.registerDataSetObserver(dataSetObserver);
        c0n8j.a.getLifecycle().addObserver(lifecycleEventObserver);
    }

    public final void LIZ(boolean z) {
        Integer numValueOf;
        Fragment fragment;
        boolean z2;
        FragmentManager fragmentManagerLJJIIJ = this.LIZIZ.LJJIIJ();
        if (fragmentManagerLJJIIJ == null) {
            return;
        }
        FragmentManager fragmentManagerLJJIIJ2 = this.LIZIZ.LJJIIJ();
        if (fragmentManagerLJJIIJ2 != null && fragmentManagerLJJIIJ2.isStateSaved()) {
            return;
        }
        C0N8J c0n8j = this.LIZIZ;
        if (c0n8j.l == 0 && c0n8j.d.size() != 0 && this.LIZIZ.getCount() != 0) {
            RecycleLazyViewPager recycleLazyViewPager = this.LIZIZ.h;
            Fragment fragment2 = null;
            if (recycleLazyViewPager != null && (numValueOf = Integer.valueOf(recycleLazyViewPager.getCurrentItem())) != null && numValueOf.intValue() < this.LIZIZ.getCount()) {
                int iLJJIIZI = this.LIZIZ.LJJIIZI(numValueOf.intValue());
                if ((iLJJIIZI != this.LIZ || z) && (fragment = this.LIZIZ.d.get(numValueOf.intValue())) != null && fragment.isAdded()) {
                    this.LIZ = iLJJIIZI;
                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentManagerLJJIIJ.beginTransaction();
                    Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                    int size = this.LIZIZ.d.size();
                    for (int i = 0; i < size; i++) {
                        int iLJJIIZI2 = this.LIZIZ.LJJIIZI(this.LIZIZ.d.keyAt(i));
                        Fragment fragmentValueAt = this.LIZIZ.d.valueAt(i);
                        Intrinsics.checkNotNullExpressionValue(fragmentValueAt, "valueAt(...)");
                        Fragment fragment3 = fragmentValueAt;
                        if (fragment3.isAdded()) {
                            if (iLJJIIZI2 != this.LIZ) {
                                fragmentTransactionBeginTransaction.setMaxLifecycle(fragment3, Lifecycle.State.STARTED);
                                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
                            } else {
                                fragment2 = fragment3;
                            }
                            if (iLJJIIZI2 == this.LIZ) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            fragment3.setMenuVisibility(z2);
                        }
                    }
                    if (fragment2 != null) {
                        fragmentTransactionBeginTransaction.setMaxLifecycle(fragment2, Lifecycle.State.RESUMED);
                    }
                    try {
                        if (!fragmentTransactionBeginTransaction.isEmpty()) {
                            fragmentTransactionBeginTransaction.commitNow();
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.vie4.rec142", "ufrmaxlif1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                        Result.m1866constructorimpl(ResultKt.createFailure(e));
                    }
                }
            }
        }
    }
}
