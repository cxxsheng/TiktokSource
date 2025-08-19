package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC609060Nnx<T> extends QPresenter {
    public final C609280NoJ<T> a;
    public C606080Nj9 b;

    public abstract void T(T t2);

    public void U() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        U();
        super.onUnBind();
        C606080Nj9 c606080Nj9 = this.b;
        if (c606080Nj9 != null) {
            c606080Nj9.LIZIZ.clear();
            c606080Nj9.LIZ.clear();
        }
        this.b = null;
    }

    public AbstractC609060Nnx(C609280NoJ<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.a = elementType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.bytedance.android.window.shop.innerflow.entity.vo.ECWindowInnerFlowItemVO");
        AbstractC608220Nmb abstractC608220Nmb = (AbstractC608220Nmb) qModel;
        Object objLIZ = abstractC608220Nmb.LIZ(this.a);
        this.b = abstractC608220Nmb.b;
        T(objLIZ);
    }
}
