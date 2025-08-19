package X;

import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.o.share.core.BaseSharePresenter;
import com.ss.android.ugc.aweme.o.share.core.ShareViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l18, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345830l18 extends BaseSharePresenter {
    public final C1345850l1A j;
    public final AObjectS165S0100000_28 k;
    public final ACListenerS65S0100000_28 l;

    public C1345830l18(C1345850l1A config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.j = config;
        this.k = new AObjectS165S0100000_28(this, 95);
        this.l = new ACListenerS65S0100000_28(this, 66);
    }

    @Override // com.ss.android.ugc.aweme.o.share.core.BaseSharePresenter
    public final void LJJIJIIJIL(QModel model, InterfaceC1319850kLE shareParams) {
        MutableLiveData<C1345840l19> mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        super.LJJIJIIJIL(model, shareParams);
        ShareViewModel shareViewModel = this.i;
        if (shareViewModel != null && (mutableLiveData = shareViewModel.d) != null) {
            mutableLiveData.removeObserver(this.k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.o.share.core.BaseSharePresenter
    public final void LJJIJ(QModel model, InterfaceC1319850kLE shareParams) {
        DuxTextView.TextSpec textSpecInvoke;
        DuxTextView duxTextView;
        String strInvoke;
        Drawable drawableInvoke;
        MutableLiveData<C1345840l19> mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        super.LJJIJ(model, shareParams);
        ShareViewModel shareViewModel = this.i;
        if (shareViewModel != null && (mutableLiveData = shareViewModel.d) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), this.k);
        }
        Function2<QModel, Context, Drawable> function2 = this.j.LIZJ;
        if (function2 != null && (drawableInvoke = function2.invoke(model, getQContext().context())) != null) {
            getQuery().LJIIJ(R.id.es6).LJIILL(drawableInvoke);
        }
        Function2<QModel, Long, String> function22 = this.j.LIZLLL;
        if (function22 != null && (strInvoke = function22.invoke(model, 0L)) != null) {
            getQuery().LJIIJ(R.id.es5).LJJIII(strInvoke);
        }
        Function1<QModel, DuxTextView.TextSpec> function1 = this.j.LJ;
        if (function1 != null && (textSpecInvoke = function1.invoke(model)) != null && (duxTextView = (DuxTextView) getQuery().LJIIJ(R.id.es5).LJJIJL()) != null) {
            duxTextView.setTextSpec(textSpecInvoke);
        }
        Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit> function4 = this.j.LJFF;
        if (function4 != 0) {
            function4.invoke(model, getQuery().LJIIJ(R.id.es7).LJJIJL(), getQuery().LJIIJ(R.id.es6).LJJIJL(), getQuery().LJIIJ(R.id.es5).LJJIJL());
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.es6);
        ATListenerS630S0100000_24 aTListenerS630S0100000_24LJIIIIZZ = ViewUtils.LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(aTListenerS630S0100000_24LJIIIIZZ, "newClickScaleTouchListener(...)");
        asyncQueryLJIIJ.LJJIJIIJI(aTListenerS630S0100000_24LJIIIIZZ);
        getQuery().LJIIJ(R.id.es7).LJFF(this.l);
        getQuery().LJIIJ(R.id.es6).LJFF(this.l);
    }
}
