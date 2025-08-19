package X;

import Y.AObjectS181S0100000_44;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21547119Ec extends QPresenter {
    public C21547619Eh a;
    public boolean b;
    public C1570610qrg c;
    public final AObjectS181S0100000_44 d = new AObjectS181S0100000_44(this, 243);

    public abstract void T(C1570610qrg c1570610qrg);

    public abstract void V(C1570610qrg c1570610qrg);

    public abstract void W(C1570610qrg c1570610qrg);

    public void X() {
    }

    public boolean b0(C1570610qrg model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return true;
    }

    public final void close() {
        QLiveData<Boolean> qLiveData;
        C21547619Eh c21547619Eh = this.a;
        if (c21547619Eh != null && (qLiveData = c21547619Eh.a) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    public final void a0(final boolean z) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19En
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QLiveData<Boolean> qLiveData;
                C21547619Eh c21547619Eh = this.a.a;
                if (c21547619Eh != null && (qLiveData = c21547619Eh.b) != null) {
                    qLiveData.setValue(Boolean.valueOf(z));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        if (qModel instanceof C1570610qrg) {
            C1570610qrg c1570610qrg = (C1570610qrg) qModel;
            if (b0(c1570610qrg)) {
                this.c = c1570610qrg;
                C21547619Eh c21547619Eh = null;
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1570610qrg.d, null, true);
                if (viewModelProviderLIZ != null) {
                    c21547619Eh = (C21547619Eh) viewModelProviderLIZ.get(C21547619Eh.class);
                }
                this.a = c21547619Eh;
                if (c21547619Eh != null && (qLiveData2 = c21547619Eh.a) != null) {
                    qLiveData2.removeObserver(this.d);
                }
                C21547619Eh c21547619Eh2 = this.a;
                if (c21547619Eh2 != null && (qLiveData = c21547619Eh2.a) != null) {
                    qLiveData.observe(c1570610qrg.d, this.d);
                }
                T(c1570610qrg);
            }
        }
    }

    public final void U(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1570610qrg c1570610qrg = this.c;
        if (c1570610qrg != null) {
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("result_ad", tag, c1570610qrg.LIZ(), c1570610qrg.f, "", null);
            c19818112ZcLIZ.LIZ(C21403418ij.LIZ(c1570610qrg.LIZ()));
            c19818112ZcLIZ.LIZLLL(str, "refer");
            c19818112ZcLIZ.LJIIIZ();
        }
    }

    public final void Y(Integer num, String label, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(label, "label");
        C1570610qrg c1570610qrg = this.c;
        if (c1570610qrg != null && (str2 = c1570610qrg.e) != null) {
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("result_ad", label, str2, c1570610qrg.f, "0", null, "search_ad_egg"));
            c1570200qr1LIZ.LJIILIIL.LIZJ(num, "result");
            c1570200qr1LIZ.LJIILIIL.LIZJ(str, "fail_reason");
            c1570200qr1LIZ.LIZIZ();
        }
    }
}
