package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864570Xp6<S, T> extends AbstractC870630Xys<S, T> {
    public final InterfaceC864550Xp4<S, T> d;
    public final InterfaceC864530Xp2<S, T> e;
    public C864590Xp8<S> f;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C864590Xp8<S> c864590Xp8 = this.f;
        if (c864590Xp8 != null) {
            c864590Xp8.onUnBind();
        }
    }

    @Override // X.AbstractC870630Xys
    public final void T(T t2) {
        S sLIZIZ = this.d.LIZIZ();
        if (sLIZIZ != null) {
            C864590Xp8<S> c864590Xp8LIZIZ = this.e.LIZIZ(sLIZIZ);
            this.f = c864590Xp8LIZIZ;
            if (c864590Xp8LIZIZ != null) {
                c864590Xp8LIZIZ.bind((QModel) sLIZIZ, getView(), getQContext().getUiManager());
            }
        }
        final View view = getView();
        if (ViewCompat.isAttachedToWindow(view)) {
            C864590Xp8<S> c864590Xp8 = this.f;
            if (c864590Xp8 != null) {
                c864590Xp8.U(view);
            }
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xp7
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                    view.removeOnAttachStateChangeListener(this);
                    C864590Xp8<S> c864590Xp82 = this.f;
                    if (c864590Xp82 != 0) {
                        c864590Xp82.U(view2);
                    }
                }
            });
        }
        final View view2 = getView();
        if (!ViewCompat.isAttachedToWindow(view2)) {
            C864590Xp8<S> c864590Xp82 = this.f;
            if (c864590Xp82 != null) {
                c864590Xp82.V(view2);
                return;
            }
            return;
        }
        view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xp9
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view3) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view3) {
                view2.removeOnAttachStateChangeListener(this);
                C864590Xp8<S> c864590Xp83 = this.f;
                if (c864590Xp83 != 0) {
                    c864590Xp83.V(view3);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C864570Xp6(InterfaceC864550Xp4<S, T> modelProvider, InterfaceC864530Xp2<S, T> eventPresenterProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        Intrinsics.checkNotNullParameter(eventPresenterProvider, "eventPresenterProvider");
        this.d = modelProvider;
        this.e = eventPresenterProvider;
    }
}
