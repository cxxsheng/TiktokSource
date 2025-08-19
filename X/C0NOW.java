package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.utils.quick.GenericUniqueModule;
import com.bytedance.android.shopping.store.adapter.ShopGenericHolderKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NOW, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NOW<T extends QModel> extends C0NOY<T> {
    public final Function1<T, QModel> a;
    public final QUIManager b;
    public final Lazy c;

    public abstract QIPresenter j2(Fragment fragment);

    @Override // X.C0NOY
    public final void h2(T vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        this.c.getValue();
        QUIManager qUIManager = this.b;
        QModel qModelInvoke = this.a.invoke(vo);
        Intrinsics.checkNotNullParameter(qUIManager, "<this>");
        qUIManager.bind(GenericUniqueModule.class, qModelInvoke);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NOW(Fragment fragment, View view) {
        super(view);
        Function1<T, QModel> modelTransformer = (Function1<T, QModel>) ShopGenericHolderKt.LIZ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(modelTransformer, "modelTransformer");
        this.a = modelTransformer;
        this.b = new QUIManager();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS288S0300000_14((C0NOW) this, (C0NOW<QModel>) view, (View) fragment, (Fragment) 24));
    }
}
