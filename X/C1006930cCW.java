package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui.FullProductFlowModel;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006930cCW extends BaseListPresenter<FullProductFlowModel> {
    public boolean a;
    public C0Z31 b;
    public boolean c;

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        if (!this.c) {
            C0Z31 c0z31 = this.b;
            if (c0z31 != null) {
                c0z31.Sn(this.a);
            }
            this.a = false;
        }
        this.c = false;
        super.onSuccess();
    }

    public C1006930cCW(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = true;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            c0z31.Sn(this.a);
        }
        this.a = false;
        super.onFailed(e);
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = true;
        if (params.length == 0) {
            return false;
        }
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            if (!this.a || !((AbstractC1023460cdB) this.mModel).isHasMore()) {
                z = false;
            }
            this.a = z;
            c0z31.Sn(z);
        }
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }
}
