package X;

import android.view.View;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC997640bxX extends QPresenter implements InterfaceC997660bxZ {
    public final C991430bnW a;
    public C996410bvY b;
    public boolean c;
    public GuessLikeCardData d;

    public abstract void T(C996410bvY c996410bvY);

    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC997660bxZ
    public void onViewAttachedToWindow() {
    }

    @Override // X.InterfaceC997660bxZ
    public void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
    }

    public AbstractC997640bxX(C991430bnW context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (!(qModel instanceof C996410bvY)) {
            return;
        }
        C996410bvY c996410bvY = (C996410bvY) qModel;
        this.b = c996410bvY;
        Object obj = c996410bvY.a;
        if (obj instanceof InterfaceC997410bxA) {
            this.d = ((InterfaceC997410bxA) obj).LJFF();
        }
        if (!this.c) {
            initView(getView());
            this.c = true;
        }
        T(c996410bvY);
    }
}
