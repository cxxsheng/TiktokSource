package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.pendant.PendantTipsType;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;

/* renamed from: X.0fT6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132530fT6 implements InterfaceC1134090fVc {
    public final /* synthetic */ InterfaceC1134090fVc LIZ;
    public final /* synthetic */ C1132520fT5 LIZIZ;

    @Override // X.InterfaceC1134090fVc
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1134090fVc
    public final void LIZ() {
        InterfaceC1134090fVc interfaceC1134090fVc = this.LIZ;
        if (interfaceC1134090fVc != null) {
            interfaceC1134090fVc.LIZ();
        }
    }

    @Override // X.InterfaceC1134090fVc
    public final void LIZJ() {
        InterfaceC1134090fVc interfaceC1134090fVc = this.LIZ;
        if (interfaceC1134090fVc != null) {
            interfaceC1134090fVc.LIZJ();
        }
    }

    @Override // X.InterfaceC1134090fVc
    public final void LIZIZ() {
        InterfaceC1134090fVc interfaceC1134090fVc = this.LIZ;
        if (interfaceC1134090fVc != null) {
            interfaceC1134090fVc.LIZIZ();
        }
        this.LIZIZ.getClass();
        C1132520fT5 c1132520fT5 = this.LIZIZ;
        c1132520fT5.getClass();
        if (AccountProxyService.userService().isLogin() && FloatViewActiveStatusManager.a.LJJIJL() && !TextUtils.isEmpty(c1132520fT5.d)) {
            C1132520fT5 c1132520fT52 = this.LIZIZ;
            c1132520fT52.LLLIZZ(c1132520fT52.d, -1L, PendantTipsType.PERMANENT, false);
        }
    }

    public C1132530fT6(InterfaceC1134090fVc interfaceC1134090fVc, C1132520fT5 c1132520fT5) {
        this.LIZ = interfaceC1134090fVc;
        this.LIZIZ = c1132520fT5;
    }
}
