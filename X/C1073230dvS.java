package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0dvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073230dvS extends C2244551CmQ<C1093590eSI, InterfaceC1073240dvT> implements InterfaceC887950Yli {
    public String a;

    @Override // X.InterfaceC887950Yli
    public final void release() {
        unBindModel();
        unBindView();
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        C1073220dvR c1073220dvR = new C1073220dvR();
        c1073220dvR.LIZ = this.a;
        EventBusWrapper.post(c1073220dvR);
    }

    @Override // X.InterfaceC887950Yli
    public final void deleteForward(String str) {
        this.a = str;
        sendRequest(str);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC1073240dvT) k).Nx(exc);
        }
    }
}
