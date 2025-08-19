package X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0g6F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156800g6F implements InterfaceC1156980g6X {
    public final InterfaceC1156980g6X a;
    public final Function0<Unit> b;

    @Override // X.InterfaceC1156980g6X
    public final void T1(int i) {
        this.a.T1(i);
    }

    @Override // X.InterfaceC1156830g6I
    public final void dismissLoadingView() {
        this.a.dismissLoadingView();
    }

    @Override // X.InterfaceC1156830g6I
    public final void dismissRetryView() {
        this.a.dismissRetryView();
    }

    @Override // X.InterfaceC1156830g6I
    public final ViewGroup getView() {
        return this.a.getView();
    }

    @Override // X.InterfaceC1156830g6I
    public final boolean isShowLoadingView() {
        return this.a.isShowLoadingView();
    }

    @Override // X.InterfaceC1156830g6I
    public final boolean isShowRetryView() {
        return this.a.isShowRetryView();
    }

    @Override // X.InterfaceC1156830g6I
    public final void setOnCloseClickListener(View.OnClickListener onClickListener) {
        this.a.setOnCloseClickListener(onClickListener);
    }

    @Override // X.InterfaceC1156830g6I
    public final void setOnRetryClickListener(View.OnClickListener onClickListener) {
        this.a.setOnRetryClickListener(onClickListener);
    }

    @Override // X.InterfaceC1156830g6I
    public final void showCloseBtn() {
        this.a.showCloseBtn();
    }

    @Override // X.InterfaceC1156830g6I
    public final void showRetryView() {
        this.a.showRetryView();
    }

    @Override // X.InterfaceC1156830g6I
    public final void showLoadingView() {
        this.a.showLoadingView();
        this.b.invoke();
    }

    public C1156800g6F(InterfaceC1156980g6X interfaceC1156980g6X, Function0<Unit> function0) {
        this.a = interfaceC1156980g6X;
        this.b = function0;
    }
}
