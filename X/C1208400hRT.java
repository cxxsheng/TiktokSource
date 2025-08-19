package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208400hRT extends C882050YcC<C1207240hPb<C1205460hMj>> implements InterfaceC1209270hSs {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC1208490hRc<C1208440hRX> interfaceC1208490hRc;
        String str;
        C1205460hMj c1205460hMj;
        AiCardClientDataHolder aiCardClientDataHolder;
        AiCardClientDataHolder aiCardClientDataHolder2;
        C1207510hQ2 c1207510hQ2;
        super.onUnBind();
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (interfaceC1208490hRc = c1207240hPb.f3071m) != null) {
            String str2 = null;
            C1205460hMj c1205460hMj2 = (C1205460hMj) c1207240hPb.c;
            if (c1205460hMj2 != null && (aiCardClientDataHolder2 = c1205460hMj2.LIZ) != null && (c1207510hQ2 = aiCardClientDataHolder2.g) != null) {
                str = c1207510hQ2.LIZIZ;
            } else {
                str = null;
            }
            interfaceC1208490hRc.LIZLLL(str, this);
            C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
            if (c1207240hPb2 != null && (c1205460hMj = (C1205460hMj) c1207240hPb2.c) != null && (aiCardClientDataHolder = c1205460hMj.LIZ) != null) {
                str2 = aiCardClientDataHolder.c;
            }
            interfaceC1208490hRc.LIZLLL(str2, this);
        }
    }

    @Override // X.InterfaceC1209270hSs
    public final void o(C1209030hSU c1209030hSU) {
        C1184790gpO<C1209030hSU> c1184790gpO;
        C1208580hRl c1208580hRl = (C1208580hRl) getQContext().vmOfManager(C1208580hRl.class);
        if (c1208580hRl != null && (c1184790gpO = c1208580hRl.a) != null) {
            c1184790gpO.setValue(c1209030hSU);
        }
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<C1205460hMj> c1207240hPb) {
        String str;
        AiCardClientDataHolder aiCardClientDataHolder;
        C1207510hQ2 c1207510hQ2;
        C1208440hRX c1208440hRXLIZIZ;
        AiCardClientDataHolder aiCardClientDataHolder2;
        C1207240hPb<C1205460hMj> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        C1205460hMj c1205460hMj = model.c;
        String str2 = null;
        if (c1205460hMj != null && (aiCardClientDataHolder2 = c1205460hMj.LIZ) != null) {
            str = aiCardClientDataHolder2.c;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            InterfaceC1208490hRc<C1208440hRX> interfaceC1208490hRc = model.f3071m;
            if (interfaceC1208490hRc != null) {
                interfaceC1208490hRc.LIZ(str, this, false);
            }
            InterfaceC1208490hRc<C1208440hRX> interfaceC1208490hRc2 = model.f3071m;
            if (interfaceC1208490hRc2 != null && (c1208440hRXLIZIZ = interfaceC1208490hRc2.LIZIZ(str)) != null) {
                model.f3071m.LJ(c1208440hRXLIZIZ, str, true);
                return;
            }
            return;
        }
        InterfaceC1208490hRc<C1208440hRX> interfaceC1208490hRc3 = model.f3071m;
        if (interfaceC1208490hRc3 == null) {
            return;
        }
        C1205460hMj c1205460hMj2 = model.c;
        if (c1205460hMj2 != null && (aiCardClientDataHolder = c1205460hMj2.LIZ) != null && (c1207510hQ2 = aiCardClientDataHolder.g) != null) {
            str2 = c1207510hQ2.LIZIZ;
        }
        interfaceC1208490hRc3.LIZ(str2, this, false);
    }
}
