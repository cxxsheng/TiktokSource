package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.score;

import X.C19643411mX;
import X.C19676811rv;
import X.C637502Ty;
import X.C968460bCT;
import X.InterfaceC673990QPa;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.TitleRightBtnComponent;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TitleScoreInfoComponent extends TitleRightBtnComponent<C968460bCT> {
    public TitleScoreInfoComponent() {
        super("title_score_info");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        C19676811rv c19676811rv = (C19676811rv) C637502Ty.LJII(C19676811rv.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (c19676811rv == null) {
            return null;
        }
        return new C968460bCT(strLIZIZ, c19676811rv);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0.LJI(), java.lang.Boolean.TRUE) != false) goto L16;
     */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.sve_core.PureWidget<X.C968460bCT> LIZ(X.C19664911q0 r6, com.bytedance.ies.sve_list.SVEAdapter<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, ?> r7, androidx.fragment.app.FragmentManager r8, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_core.PureWidget<X.C968460bCT>, kotlin.Unit> r9) {
        /*
            r5 = this;
            X.11iX r3 = r5.LJII
            boolean r0 = r3 instanceof X.C19626811jr
            if (r0 == 0) goto L3e
            X.11jr r3 = (X.C19626811jr) r3
        L8:
            r4 = 0
            if (r3 == 0) goto L40
            X.11lh r0 = r3.LIZJ()
            if (r0 == 0) goto L1f
            java.lang.Boolean r1 = r0.LJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L31
            if (r3 == 0) goto L40
        L1f:
            X.11lh r0 = r3.LIZJ()
            if (r0 == 0) goto L40
            java.lang.Boolean r1 = r0.LJI()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L40
        L31:
            com.bytedance.android.gamecp.business.gamedetail.component.titlebar.score.TitleScoreInfoWidgetV4 r2 = new com.bytedance.android.gamecp.business.gamedetail.component.titlebar.score.TitleScoreInfoWidgetV4
            kotlin.jvm.internal.ALambdaS923S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS923S0100000_39
            r0 = 255(0xff, float:3.57E-43)
            r1.<init>(r5, r0)
            r2.<init>(r3, r1)
            return r2
        L3e:
            r3 = 0
            goto L8
        L40:
            com.bytedance.android.gamecp.business.gamedetail.component.titlebar.score.TitleScoreInfoWidget r2 = new com.bytedance.android.gamecp.business.gamedetail.component.titlebar.score.TitleScoreInfoWidget
            if (r3 == 0) goto L4c
            boolean r1 = r3.LJII()
            r0 = 1
            if (r1 != r0) goto L4c
            r4 = 1
        L4c:
            kotlin.jvm.internal.ALambdaS923S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS923S0100000_39
            r0 = 256(0x100, float:3.59E-43)
            r1.<init>(r5, r0)
            r2.<init>(r3, r4, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.score.TitleScoreInfoComponent.LIZ(X.11q0, com.bytedance.ies.sve_list.SVEAdapter, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function1):com.bytedance.ies.sve_core.PureWidget");
    }
}
