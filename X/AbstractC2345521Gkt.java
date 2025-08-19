package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2345521Gkt extends QFragmentPresenter implements IDisposableScope {
    public final String a;
    public final IDisposableScope b;
    public final Lazy c;
    public boolean d;

    public abstract void LLJL();

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        return this.b.add(disposable);
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.b.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.b.compositeDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.b.remove(disposable);
    }

    public final LivePromotionListViewModel LLJJL() {
        return (LivePromotionListViewModel) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        super.onUnBind();
        clearDisposable();
        this.d = false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (!this.d) {
            this.d = true;
            LLJL();
        }
    }

    public AbstractC2345521Gkt(Fragment fragment, String str) {
        DisposableScope disposableScope = new DisposableScope();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super(fragment);
        this.a = str;
        this.b = disposableScope;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS576S0200000_51(this, fragment, 21));
    }
}
