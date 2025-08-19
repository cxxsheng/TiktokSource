package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;

/* renamed from: X.0O47, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0O47<E extends QModel> extends QPresenter {
    public abstract void T(E e);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    @Deprecated(level = DeprecationLevel.WARNING, message = "别用这个，类型不安全", replaceWith = @ReplaceWith(expression = "bindModel(model, view, uiManager)", imports = {"com.bytedance.android.shopping.common.utils.quick.ECPresenter.bindModel"}))
    public final void onBind(QModel qModel) {
        if (qModel == null) {
            qModel = null;
        }
        T(qModel);
    }
}
