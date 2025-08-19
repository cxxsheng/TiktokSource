package X;

import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.guide.picture.UGWidgetGuideDialog;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f2S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116010f2S extends AbstractC464630I3u {
    public final C1116040f2V LIZ;

    public C1116010f2S(C1116040f2V guideDialogConfig) {
        Intrinsics.checkNotNullParameter(guideDialogConfig, "guideDialogConfig");
        this.LIZ = guideDialogConfig;
    }

    @Override // X.AbstractC464630I3u
    public final void LIZIZ(Context context, final Function0<Unit> onFinish, final Function0<Unit> onCancel, final Bundle bundle) {
        final Bundle bundle2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        C1116040f2V c1116040f2V = this.LIZ;
        final InterfaceC288470BCg interfaceC288470BCg = c1116040f2V.LJ;
        final AppWidgetKey appWidgetKey = c1116040f2V.LIZ;
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(appWidgetKey);
        if (baseAppWidgetActionLIZ == null || (bundle2 = baseAppWidgetActionLIZ.LJIJ(-1, bundle, null)) == null) {
            bundle2 = new Bundle();
        }
        c1116040f2V.LJ = new InterfaceC288470BCg() { // from class: X.0BUc
            @Override // X.InterfaceC288470BCg
            public final void LIZ(int i) {
                C0I3S.LJIIZILJ(i, bundle2, appWidgetKey, "picture", "next");
                InterfaceC288470BCg interfaceC288470BCg2 = interfaceC288470BCg;
                if (interfaceC288470BCg2 != null) {
                    interfaceC288470BCg2.LIZ(i);
                }
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZJ(Bundle bundle3) {
                C0I3S.LJIJ(appWidgetKey, "picture", 1, bundle2);
                C0I3S.LJIL(appWidgetKey);
                InterfaceC288470BCg interfaceC288470BCg2 = interfaceC288470BCg;
                if (interfaceC288470BCg2 != null) {
                    interfaceC288470BCg2.LIZJ(bundle);
                }
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZLLL(int i, int i2) {
                InterfaceC288470BCg interfaceC288470BCg2 = interfaceC288470BCg;
                if (interfaceC288470BCg2 != null) {
                    interfaceC288470BCg2.LIZLLL(i, i2);
                }
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZIZ(int i, Bundle bundle3) {
                C0I3S.LJIIZILJ(i, bundle2, appWidgetKey, "picture", "finish");
                InterfaceC288470BCg interfaceC288470BCg2 = interfaceC288470BCg;
                if (interfaceC288470BCg2 != null) {
                    interfaceC288470BCg2.LIZIZ(i, bundle);
                }
                onFinish.invoke();
            }

            @Override // X.InterfaceC288470BCg
            public final void LJ(int i, Bundle bundle3) {
                C0I3S.LJIIZILJ(i, bundle2, appWidgetKey, "picture", "close");
                InterfaceC288470BCg interfaceC288470BCg2 = interfaceC288470BCg;
                if (interfaceC288470BCg2 != null) {
                    interfaceC288470BCg2.LJ(i, bundle);
                }
                onCancel.invoke();
            }

            @Override // X.InterfaceC288470BCg
            public final void LJFF(int i, Bundle bundle3) {
                C0I3S.LJIIZILJ(i, bundle2, appWidgetKey, "picture", "cancel");
                InterfaceC288470BCg interfaceC288470BCg2 = interfaceC288470BCg;
                if (interfaceC288470BCg2 != null) {
                    interfaceC288470BCg2.LJFF(i, bundle);
                }
                onCancel.invoke();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new UGWidgetGuideDialog(context, this.LIZ));
    }
}
