package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g6G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156810g6G implements IErrorView {
    public final InterfaceC1156980g6X a;

    @Override // com.bytedance.ies.bullet.service.base.IErrorView
    public final void hide() {
        InterfaceC1156980g6X interfaceC1156980g6X = this.a;
        if (interfaceC1156980g6X == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realErrorView");
        }
        ViewGroup view = interfaceC1156980g6X.getView();
        Intrinsics.checkExpressionValueIsNotNull(view, "realErrorView.view");
        view.setVisibility(8);
    }

    @Override // com.bytedance.ies.bullet.service.base.IErrorView
    public final void show() {
        InterfaceC1156980g6X interfaceC1156980g6X = this.a;
        if (interfaceC1156980g6X == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realErrorView");
        }
        ViewGroup view = interfaceC1156980g6X.getView();
        Intrinsics.checkExpressionValueIsNotNull(view, "realErrorView.view");
        view.setVisibility(0);
    }

    public C1156810g6G(Context context) {
        InterfaceC1156980g6X pluginErrorView = LuckyCatConfigManager.getInstance().getPluginErrorView(context);
        pluginErrorView = pluginErrorView == null ? new C1157110g6k(context) : pluginErrorView;
        this.a = pluginErrorView;
        pluginErrorView.showRetryView();
    }

    @Override // com.bytedance.ies.bullet.service.base.IErrorView
    public final View getView(Function0<Unit> function0, Function0<Unit> function02) {
        InterfaceC1156980g6X interfaceC1156980g6X = this.a;
        if (interfaceC1156980g6X == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realErrorView");
        }
        interfaceC1156980g6X.setOnRetryClickListener(new ACListenerS16S0200000_2(this, function02, 249));
        InterfaceC1156980g6X interfaceC1156980g6X2 = this.a;
        if (interfaceC1156980g6X2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realErrorView");
        }
        interfaceC1156980g6X2.setOnCloseClickListener(new ACListenerS40S0100000_2(function0, 1176));
        InterfaceC1156980g6X interfaceC1156980g6X3 = this.a;
        if (interfaceC1156980g6X3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realErrorView");
        }
        ViewGroup view = interfaceC1156980g6X3.getView();
        Intrinsics.checkExpressionValueIsNotNull(view, "realErrorView.view");
        return view;
    }
}
