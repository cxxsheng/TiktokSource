package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.download;

import X.C19626811jr;
import X.C19638211lh;
import X.C19639411lt;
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
public final class TitleBetaApplyDownloadButtonComponent extends TitleRightBtnComponent<C19639411lt> {
    public TitleBetaApplyDownloadButtonComponent() {
        super("title_beta_download_button");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r13, int r14, org.json.JSONObject r15) {
        /*
            r12 = this;
            r4 = 0
            if (r15 == 0) goto L54
            java.lang.String r0 = "data"
            org.json.JSONObject r3 = r15.optJSONObject(r0)
            if (r3 == 0) goto L55
            java.lang.String r0 = "is_qualified"
            boolean r6 = r3.optBoolean(r0)
        L11:
            if (r3 == 0) goto L52
            java.lang.String r0 = "open_schema"
            java.lang.String r8 = r3.optString(r0)
            java.lang.String r0 = "plan_id"
            java.lang.String r4 = r3.optString(r0)
        L1f:
            r1 = 0
            if (r3 == 0) goto L29
            java.lang.String r0 = "support_platforms"
            long r1 = r3.optLong(r0, r1)
        L29:
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            boolean r10 = X.C11U6.LJII(r0)
            r1 = 1
            if (r3 == 0) goto L50
            java.lang.String r0 = "auto_download"
            boolean r11 = r3.optBoolean(r0, r1)
        L3a:
            X.11lt r5 = new X.11lt
            java.lang.String r9 = ""
            if (r15 == 0) goto L4e
            java.lang.String r7 = X.C19643411mX.LIZIZ(r15)
        L44:
            if (r8 != 0) goto L47
            r8 = r9
        L47:
            if (r4 == 0) goto L4a
            r9 = r4
        L4a:
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
        L4e:
            r7 = r9
            goto L44
        L50:
            r11 = 1
            goto L3a
        L52:
            r8 = r4
            goto L1f
        L54:
            r3 = r4
        L55:
            r6 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.download.TitleBetaApplyDownloadButtonComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19639411lt> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19639411lt>, Unit> function1) {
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
        TitleBetaApplyDownloadButtonWidget titleBetaApplyDownloadButtonWidget = new TitleBetaApplyDownloadButtonWidget(z, z2);
        titleBetaApplyDownloadButtonWidget.l = new ALambdaS923S0100000_39(this, 236);
        return titleBetaApplyDownloadButtonWidget;
    }
}
