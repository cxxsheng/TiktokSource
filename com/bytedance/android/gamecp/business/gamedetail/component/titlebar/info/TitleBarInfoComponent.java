package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info;

import X.C0WPS;
import X.C19619511ig;
import X.C19626811jr;
import X.C19649911na;
import X.C19664911q0;
import X.C19678011s7;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;

/* loaded from: classes35.dex */
public final class TitleBarInfoComponent extends GameDetailComponent<C19678011s7> {
    public TitleBarInfoComponent() {
        super("title_bar_info");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[PHI: r2
      0x0060: PHI (r2v1 com.bytedance.android.gamecp.host_api.model.ImageModel) = 
      (r2v0 com.bytedance.android.gamecp.host_api.model.ImageModel)
      (r2v4 com.bytedance.android.gamecp.host_api.model.ImageModel)
     binds: [B:30:0x005d, B:22:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r13, int r14, org.json.JSONObject r15) {
        /*
            r12 = this;
            if (r15 == 0) goto L6c
            java.lang.String r6 = X.C19643411mX.LIZIZ(r15)
        L6:
            X.11iX r4 = r12.LJII
            boolean r0 = r4 instanceof X.C19626811jr
            r3 = 0
            if (r0 == 0) goto L6a
            X.11jr r4 = (X.C19626811jr) r4
        Lf:
            X.11s7 r5 = new X.11s7
            X.11iX r1 = r12.LJI
            boolean r0 = r1 instanceof X.C19619511ig
            if (r0 == 0) goto L68
            X.11ig r1 = (X.C19619511ig) r1
        L19:
            int r7 = X.C19666311qE.LIZ(r1)
            X.11iX r8 = r12.LJI
            boolean r0 = r8 instanceof X.C19619511ig
            if (r0 == 0) goto L66
            X.11ig r8 = (X.C19619511ig) r8
        L25:
            X.11iX r9 = r12.LJII
            boolean r0 = r9 instanceof X.C19626811jr
            if (r0 == 0) goto L64
            X.11jr r9 = (X.C19626811jr) r9
        L2d:
            X.11s8 r11 = new X.11s8
            if (r4 == 0) goto L5c
            X.11sg r0 = r4.LJ()
            if (r0 == 0) goto L5c
            com.bytedance.android.gamecp.host_api.model.ImageModel r2 = r0.LJIIL()
        L3b:
            X.11sg r0 = r4.LJ()
            if (r0 == 0) goto L60
            com.bytedance.android.gamecp.host_api.model.ImageModel r1 = r0.LJIIJJI()
        L45:
            X.11sg r0 = r4.LJ()
            if (r0 == 0) goto L4f
            java.lang.Integer r3 = r0.LJIIJ()
        L4f:
            r11.<init>(r2, r1, r3)
            X.11pu r10 = new X.11pu
            r0 = 0
            r10.<init>(r0)
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
        L5c:
            r2 = r3
            if (r4 == 0) goto L60
            goto L3b
        L60:
            r1 = r3
            if (r4 == 0) goto L4f
            goto L45
        L64:
            r9 = r3
            goto L2d
        L66:
            r8 = r3
            goto L25
        L68:
            r1 = r3
            goto L19
        L6a:
            r4 = r3
            goto Lf
        L6c:
            java.lang.String r6 = ""
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19678011s7> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19678011s7>, Unit> function1) {
        C19626811jr c19626811jr;
        C19649911na c19649911na;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        C19619511ig c19619511ig = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        boolean z = !C0WPS.LIZ();
        boolean z2 = false;
        if (c19626811jr != null && c19626811jr.LJII()) {
            C19649911na c19649911na2 = new C19649911na(z, 61);
            InterfaceC19618611iX interfaceC19618611iX2 = this.LJI;
            if (interfaceC19618611iX2 instanceof C19619511ig) {
                c19619511ig = (C19619511ig) interfaceC19618611iX2;
            }
            return new TitleBarInfoWidgetV2(c19649911na2, c19626811jr, c19619511ig, new ALambdaS923S0100000_39(this, 242));
        }
        if (c19664911q0 == null || (c19649911na = c19664911q0.LIZ) == null) {
            c19649911na = new C19649911na(z2, 63);
        }
        return new TitleBarInfoWidget(c19649911na, new ALambdaS923S0100000_39(this, 243));
    }
}
