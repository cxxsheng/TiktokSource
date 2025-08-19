package X;

import Y.AObjectS163S0100000_25;
import Y.AObserverS255S0100000_25;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146540fph implements C19AW {
    public boolean LIZ;
    public AbstractC21647719h2 LIZIZ;
    public C1BQH LIZJ;
    public final MutableLiveData<String> LIZLLL = new MutableLiveData<>();
    public WeakReference<FragmentActivity> LJ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0131 A[PHI: r1
      0x0131: PHI (r1v40 java.lang.String) = (r1v39 java.lang.String), (r1v41 java.lang.String) binds: [B:76:0x00f6, B:81:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1146540fph.LIZJ():void");
    }

    @Override // X.C19AW
    public final void LIZIZ(Observer<String> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.removeObserver(observer);
    }

    @Override // X.C19AW
    public final void LLFFF(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!this.LIZ) {
            this.LIZ = true;
            this.LJ = new WeakReference<>(activity);
            AbstractC21647719h2.w.getClass();
            this.LIZIZ = C565630M0g.LIZ(activity);
            this.LIZJ = C0M1D.LIZ(activity);
            AbstractC21647719h2 abstractC21647719h2 = this.LIZIZ;
            if (abstractC21647719h2 != null) {
                abstractC21647719h2.Cl1(activity, new AObserverS255S0100000_25(this, 14));
            }
            AbstractC21647719h2 abstractC21647719h22 = this.LIZIZ;
            if (abstractC21647719h22 != null) {
                abstractC21647719h22.ul1(activity, new AObserverS255S0100000_25(this, 15));
            }
            C1BQH c1bqh = this.LIZJ;
            if (c1bqh != null) {
                c1bqh.x7(new InterfaceC2209471BSs() { // from class: X.0fpi
                    public final void LIZ(String str, String str2, boolean z, boolean z2) {
                        this.a.getClass();
                        this.a.LIZJ();
                    }

                    @Override // X.InterfaceC2209471BSs
                    public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                        LIZ(str, str2, z, z2);
                    }
                });
            }
            C2401111IsM.LIZIZ.LJLLI(activity, new AObjectS163S0100000_25(this, 44));
            FamiliarTabService.INSTANCE.baseService().LLILIL(activity, new AObjectS163S0100000_25(this, 45));
            C854460XXd.LIZIZ.LJII(activity, new AObjectS163S0100000_25(this, 46));
        }
    }

    @Override // X.C19AW
    public final void LIZ(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.observe(lifecycleOwner, observer);
    }
}
