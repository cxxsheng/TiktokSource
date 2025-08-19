package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.signup;

import X.C19626811jr;
import X.C19638211lh;
import X.C19639311ls;
import X.C19664911q0;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.TitleRightBtnComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;

/* loaded from: classes35.dex */
public final class TitleBetaApplySignUpButtonComponent extends TitleRightBtnComponent<C19639311ls> {
    public TitleBetaApplySignUpButtonComponent() {
        super("title_beta_apply_button");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r10, int r11, org.json.JSONObject r12) {
        /*
            r9 = this;
            r3 = 0
            if (r12 == 0) goto L46
            java.lang.String r0 = "data"
            org.json.JSONObject r1 = r12.optJSONObject(r0)
            if (r1 == 0) goto L47
            java.lang.String r0 = "is_applied"
            boolean r4 = r1.optBoolean(r0)
        L11:
            if (r1 == 0) goto L43
            java.lang.String r0 = "apply_url"
            java.lang.String r6 = r1.optString(r0)
            java.lang.String r0 = "plan_id"
            java.lang.String r2 = r1.optString(r0)
            java.lang.String r0 = "support_platforms"
            long r0 = r1.optLong(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L29:
            boolean r8 = X.C11U6.LJII(r3)
            X.11ls r3 = new X.11ls
            java.lang.String r7 = ""
            if (r12 == 0) goto L41
            java.lang.String r5 = X.C19643411mX.LIZIZ(r12)
        L37:
            if (r6 != 0) goto L3a
            r6 = r7
        L3a:
            if (r2 == 0) goto L3d
            r7 = r2
        L3d:
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        L41:
            r5 = r7
            goto L37
        L43:
            r6 = r3
            r2 = r3
            goto L29
        L46:
            r1 = r3
        L47:
            r4 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.signup.TitleBetaApplySignUpButtonComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19639311ls> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19639311ls>, Unit> function1) {
        C19626811jr c19626811jr;
        boolean z;
        C19638211lh c19638211lhLIZJ;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        boolean z2 = true;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && c19638211lhLIZJ.LJIIIIZZ()) {
            z = true;
        } else {
            z = false;
        }
        if (c19626811jr == null || !c19626811jr.LJII()) {
            z2 = false;
        }
        TitleBetaApplySignupButtonWidget titleBetaApplySignupButtonWidget = new TitleBetaApplySignupButtonWidget(z, z2);
        titleBetaApplySignupButtonWidget.l = new ALambdaS923S0100000_39(this, 237);
        return titleBetaApplySignupButtonWidget;
    }
}
