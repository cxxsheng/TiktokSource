package X;

import Y.ADListenerS430S0200000_23;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c2H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000580c2H extends AbstractC1007050cCi<AlertDialog> {
    public final AlertDialog a;
    public final C1007040cCh b;
    public final C1000570c2G c;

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
        this.a.dismiss();
    }

    @Override // X.InterfaceC1007060cCj
    public final void LLJJJ(Function0<Unit> onShow, Function0<Unit> onHide) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onHide, "onHide");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.a, new ADListenerS430S0200000_23(this, onHide, 0));
        Function0<Unit> function0 = this.c.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
        onShow.invoke();
    }

    public C1000580c2H(AlertDialog impl, C1007040cCh props, C1000570c2G config) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = impl;
        this.b = props;
        this.c = config;
    }
}
