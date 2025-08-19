package X;

import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c2M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000630c2M extends AbstractC1007050cCi<DuxPopover> {
    public final DuxPopover a;
    public final C1007040cCh b;
    public final C1000700c2T c;

    @Override // X.InterfaceC1007060cCj
    public final Object LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC1007060cCj
    public final C1007040cCh getProps() {
        return this.b;
    }

    @Override // X.InterfaceC1007060cCj
    public final void hide() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
    }

    @Override // X.InterfaceC1007060cCj
    public final void LLJJJ(Function0<Unit> onShow, final Function0<Unit> onHide) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onHide, "onHide");
        this.a.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0c2U
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                Function0<Unit> function0 = this.a.c.LIZIZ;
                if (function0 != null) {
                    function0.invoke();
                }
                onHide.invoke();
            }
        });
        C1000700c2T c1000700c2T = this.c;
        Function0<Boolean> function0 = c1000700c2T.LJ;
        if (function0 != null) {
            if (function0.invoke().booleanValue()) {
                this.a.show(this.c.LIZ, 80, false);
                onShow.invoke();
                return;
            } else {
                Function0<Unit> function02 = this.c.LIZLLL;
                if (function02 != null) {
                    function02.invoke();
                }
                onHide.invoke();
                return;
            }
        }
        this.a.show(c1000700c2T.LIZ, 80, false);
        Function0<Unit> function03 = this.c.LIZJ;
        if (function03 != null) {
            function03.invoke();
        }
        onShow.invoke();
    }

    public C1000630c2M(DuxPopover impl, C1007040cCh props, C1000700c2T config) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = impl;
        this.b = props;
        this.c = config;
    }
}
