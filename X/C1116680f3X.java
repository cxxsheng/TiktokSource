package X;

import android.content.Context;
import android.os.Bundle;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.guide.picture.InquiryGuideDialog;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f3X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1116680f3X extends AbstractC464630I3u {
    public final C1116390f34 LIZ;

    public C1116680f3X(C1116390f34 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    @Override // X.AbstractC464630I3u
    public void LIZIZ(Context context, Function0<Unit> onFinish, Function0<Unit> onCancel, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        C1116390f34 c1116390f34 = this.LIZ;
        c1116390f34.LJIIJ = LIZJ(c1116390f34.LIZ, c1116390f34.LJIIJ, bundle, onFinish, onCancel);
        C1116710f3a c1116710f3a = InquiryGuideDialog.Companion;
        C1116390f34 c1116390f342 = this.LIZ;
        c1116710f3a.getClass();
        C1116710f3a.LIZ(context, c1116390f342);
    }

    public InterfaceC1116770f3g LIZJ(final AppWidgetKey appWidgetKey, final InterfaceC1116770f3g interfaceC1116770f3g, final Bundle bundle, final Function0<Unit> onFinish, final Function0<Unit> onCancel) {
        final Bundle bundle2;
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(appWidgetKey);
        if (baseAppWidgetActionLIZ == null || (bundle2 = baseAppWidgetActionLIZ.LJIJ(-1, bundle, null)) == null) {
            bundle2 = new Bundle();
        }
        return new InterfaceC1116770f3g() { // from class: X.0f3W
            @Override // X.InterfaceC1116770f3g
            public final void LJ(Bundle bundle3) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LJ(bundle3);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LJFF(Bundle bundle3) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LJFF(bundle3);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LJI(Bundle bundle3) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LJI(bundle3);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZ(Bundle bundle3) {
                C0I3S.LJIIJJI(appWidgetKey, "guide_pop", bundle2);
                C0I3S.LJIL(appWidgetKey);
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZ(bundle);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZIZ(Bundle bundle3) {
                onFinish.invoke();
                C0I3S.LJIIIZ(appWidgetKey, "guide_pop", "confirm", bundle2);
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZIZ(bundle);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZJ(Bundle bundle3) {
                onCancel.invoke();
                C0I3S.LJIIIZ(appWidgetKey, "guide_pop", "cancel", bundle2);
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZJ(bundle);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZLLL(Bundle bundle3) {
                onCancel.invoke();
                C0I3S.LJIIIZ(appWidgetKey, "guide_pop", "close", bundle2);
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZLLL(bundle);
                }
            }
        };
    }
}
