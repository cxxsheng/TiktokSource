package X;

import Y.ACListenerS6S0300000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.098c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23643098c extends QPresenter {
    public final Fragment a;
    public boolean b;

    public C23643098c(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        AbstractC2228708hW abstractC2228708hW;
        this.b = C23646098f.LIZ();
        View view = getView();
        if ((view instanceof AbstractC2228708hW) && (abstractC2228708hW = (AbstractC2228708hW) view) != null) {
            abstractC2228708hW.LIZ(this.b);
        }
        getQuery().clickListener(new ACListenerS6S0300000_4(this, (C05UZ) ViewModelProviders.of(this.a).get(C05UZ.class), qModel, 44));
    }
}
