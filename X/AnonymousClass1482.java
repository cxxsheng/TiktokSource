package X;

import X.AbstractC1023460cdB;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1482, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class AnonymousClass1482<M extends AbstractC1023460cdB<?, ?>> extends BaseListPresenter<M> {
    public C0Z31 a;
    public boolean b;

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(this.b);
        }
        this.b = false;
        super.onSuccess();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(this.b);
        }
        this.b = false;
        super.onFailed(exc);
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(this.b);
        }
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }
}
