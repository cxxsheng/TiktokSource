package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nt2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612210Nt2<T extends QModel> implements QIPresenter {
    public final ArrayList<C612220Nt3<T, ? extends QModel>> a = new ArrayList<>();
    public final ArrayList<Integer> b = new ArrayList<>();
    public boolean c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        if (this.c) {
            Iterator<C612220Nt3<T, ? extends QModel>> it = this.a.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C612220Nt3<T, ? extends QModel> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LIZ.unbind();
            }
            this.c = false;
        }
    }

    public final void LIZ(QIPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        LIZJ(presenter, AFLambdaS368S0000000_14.get$arr$(29));
    }

    public final void LIZIZ(QIPresenter presenter, Function1 transformer) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        LIZJ(presenter, transformer);
    }

    public final void LIZJ(QIPresenter presenter, Function1 transformer) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.a.add(new C612220Nt3<>(presenter, transformer));
        this.b.add(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        QModel qModel2;
        Intrinsics.checkNotNullParameter(view, "view");
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            C612220Nt3<T, ? extends QModel> c612220Nt3 = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(c612220Nt3, "get(...)");
            C612220Nt3<T, ? extends QModel> c612220Nt32 = c612220Nt3;
            Integer num = this.b.get(i);
            if (num != null && num.intValue() == 0) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = view;
            } else {
                Integer num2 = this.b.get(i);
                Intrinsics.checkNotNullExpressionValue(num2, "get(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, num2.intValue());
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.View");
            }
            QIPresenter qIPresenter = c612220Nt32.LIZ;
            Function1<S, T> function1 = c612220Nt32.LIZIZ;
            if (qModel == null) {
                qModel2 = null;
            } else {
                qModel2 = qModel;
            }
            qIPresenter.bind(function1.invoke(qModel2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, qUIManager);
        }
        this.c = true;
    }
}
