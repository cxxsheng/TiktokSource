package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.rxbus.RxBus;

/* renamed from: X.07IA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07IA extends RecyclerView.ViewHolder implements InterfaceC2283411EJc, InterfaceC1420420mxR {
    public final C2283401EJb a;

    @Override // X.InterfaceC1420420mxR
    public void LLLFF(boolean z, Exception exc) {
    }

    @Override // X.InterfaceC2283411EJc
    public void hideLoading() {
    }

    @Override // X.InterfaceC2283411EJc
    public void onBannedListResponse(C1EOK c1eok, Exception exc) {
    }

    @Override // X.InterfaceC2283411EJc
    public void showLoading() {
    }

    @Override // X.InterfaceC1420420mxR
    public void i(boolean z) {
        if (z) {
            return;
        }
        RxBus.LIZJ();
        throw null;
    }

    @Override // X.InterfaceC2283411EJc
    public void onBannedSuccess(boolean z) {
        if (z) {
        } else {
            throw null;
        }
    }

    @Override // X.InterfaceC2283411EJc
    public void onBannedFailed(boolean z, Exception exc) {
        if (z) {
        } else {
            throw null;
        }
    }
}
