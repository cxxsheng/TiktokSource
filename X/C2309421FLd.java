package X;

import Y.AObjectS185S0100000_50;
import Y.AObserverS276S0100000_50;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309421FLd {
    public WeakReference<FragmentActivity> LIZ;
    public Function1<? super String, Unit> LIZIZ;

    public final void LIZ(String str) {
        Function1<? super String, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    public final void LIZIZ(FragmentActivity activity, Function1<? super String, Unit> function1) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(activity instanceof IMainActivity)) {
            return;
        }
        WeakReference<FragmentActivity> weakReference = this.LIZ;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        } else {
            fragmentActivity = null;
        }
        if (Intrinsics.areEqual(fragmentActivity, activity)) {
            return;
        }
        WeakReference<FragmentActivity> weakReference2 = this.LIZ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.LIZ = new WeakReference<>(activity);
        this.LIZIZ = function1;
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        if (abstractC21647719h2LIZ != null) {
            abstractC21647719h2LIZ.Dl1(activity, new AObserverS276S0100000_50(this, 1));
            abstractC21647719h2LIZ.ul1(activity, new AObserverS276S0100000_50(this, 2));
        }
        C1BQH c1bqhLIZ = C0M1D.LIZ(activity);
        if (c1bqhLIZ != null) {
            c1bqhLIZ.x7(new InterfaceC2209471BSs() { // from class: X.1FLe
                public final void LIZ(String str, String str2, boolean z, boolean z2) {
                    this.a.LIZ("底tab切换");
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                    LIZ(str, str2, z, z2);
                }
            });
        }
        C2401111IsM.LIZIZ.LJLLI(activity, new AObjectS185S0100000_50(this, 12));
        FamiliarTabService.INSTANCE.baseService().LLILIL(activity, new AObjectS185S0100000_50(this, 13));
        C854460XXd.LIZIZ.LJII(activity, new AObjectS185S0100000_50(this, 14));
    }
}
