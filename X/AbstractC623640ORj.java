package X;

import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ORj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC623640ORj extends QPresenter implements InterfaceC623690ORo {
    public final InterfaceC623690ORo a = new C624810OVw();
    public ExplainCardViewModel b;

    public abstract void T(InterfaceC623680ORn interfaceC623680ORn);

    @Override // X.InterfaceC623690ORo
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        return this.a.add(disposable);
    }

    @Override // X.InterfaceC623690ORo
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // X.InterfaceC623690ORo
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        clearDisposable();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (qModel instanceof InterfaceC623680ORn) {
            InterfaceC623680ORn interfaceC623680ORn = (InterfaceC623680ORn) qModel;
            if (interfaceC623680ORn.Mb1() instanceof ExplainCardViewModel) {
                ExplainCardViewModel explainCardViewModelMb1 = interfaceC623680ORn.Mb1();
                Intrinsics.checkNotNull(explainCardViewModelMb1, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel");
                this.b = explainCardViewModelMb1;
                T(interfaceC623680ORn);
            }
        }
    }
}
