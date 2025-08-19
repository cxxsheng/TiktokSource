package com.bytedance.android.gamecp.business.gamedetail.component.betaapply.download;

import X.C11U6;
import X.C19619511ig;
import X.C19632011kh;
import X.C19643411mX;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BetaApplyDownloadButtonComponent extends GameDetailComponent<C19632011kh> {
    public BetaApplyDownloadButtonComponent() {
        super("beta_download_button");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19632011kh> pureWidget, JSONObject jSONObject) {
        if (pureWidget != null) {
            pureWidget.a1(new BetaApplyDownloadEffect(pureWidget.obtainStore()), AFLambdaS397S0000000_39.get$arr$(187));
        }
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        boolean zOptBoolean;
        String strOptString;
        String strOptString2;
        int iOptInt;
        boolean zOptBoolean2;
        boolean zOptBoolean3;
        String strLIZIZ;
        float f;
        C19619511ig c19619511ig = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("style");
        } else {
            jSONObjectOptJSONObject = null;
            jSONObjectOptJSONObject2 = null;
        }
        if (jSONObjectOptJSONObject != null) {
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_qualified");
            strOptString = jSONObjectOptJSONObject.optString("open_schema");
            strOptString2 = jSONObjectOptJSONObject.optString("plan_id");
        } else {
            zOptBoolean = false;
            strOptString = null;
            strOptString2 = null;
        }
        long jOptLong = 0;
        if (jSONObjectOptJSONObject != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("support_platforms", 0L);
        }
        boolean zLJII = C11U6.LJII(Long.valueOf(jOptLong));
        if (jSONObjectOptJSONObject2 != null) {
            iOptInt = jSONObjectOptJSONObject2.optInt("convert_btn_theme", 0);
        } else {
            iOptInt = 0;
        }
        if (jSONObjectOptJSONObject != null) {
            zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("auto_download", true);
            zOptBoolean3 = jSONObjectOptJSONObject.optBoolean("auto_open", false);
        } else {
            zOptBoolean2 = true;
            zOptBoolean3 = false;
        }
        InterfaceC19618611iX interfaceC19618611iX = this.LJI;
        if (interfaceC19618611iX instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX;
        }
        String str = "";
        if (jSONObject == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        }
        if (strOptString == null) {
            strOptString = "";
        }
        if (strOptString2 != null) {
            str = strOptString2;
        }
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        return new C19632011kh(strLIZIZ, zOptBoolean, strOptString, str, zLJII, iOptInt, zOptBoolean2, zOptBoolean3, Float.valueOf(f));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f A[PHI: r2
      0x002f: PHI (r2v1 boolean) = (r2v0 boolean), (r2v3 boolean), (r2v3 boolean) binds: [B:17:0x002c, B:11:0x0018, B:13:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.sve_core.PureWidget<X.C19632011kh> LIZ(X.C19664911q0 r7, com.bytedance.ies.sve_list.SVEAdapter<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, ?> r8, androidx.fragment.app.FragmentManager r9, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_core.PureWidget<X.C19632011kh>, kotlin.Unit> r10) {
        /*
            r6 = this;
            X.11iX r5 = r6.LJII
            boolean r0 = r5 instanceof X.C19626811jr
            if (r0 == 0) goto L31
            X.11jr r5 = (X.C19626811jr) r5
        L8:
            com.bytedance.android.gamecp.business.gamedetail.component.betaapply.download.BetaApplyDownloadButtonItemWidget r4 = new com.bytedance.android.gamecp.business.gamedetail.component.betaapply.download.BetaApplyDownloadButtonItemWidget
            r3 = 1
            if (r5 == 0) goto L2b
            boolean r0 = r5.LJII()
            if (r0 != r3) goto L2b
            r2 = 1
        L14:
            X.11lh r0 = r5.LIZJ()
            if (r0 == 0) goto L2f
            boolean r0 = r0.LJIIIIZZ()
            if (r0 != r3) goto L2f
        L20:
            kotlin.jvm.internal.ALambdaS923S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS923S0100000_39
            r0 = 94
            r1.<init>(r10, r0)
            r4.<init>(r2, r3, r5, r1)
            return r4
        L2b:
            r2 = 0
            if (r5 == 0) goto L2f
            goto L14
        L2f:
            r3 = 0
            goto L20
        L31:
            r5 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.betaapply.download.BetaApplyDownloadButtonComponent.LIZ(X.11q0, com.bytedance.ies.sve_list.SVEAdapter, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function1):com.bytedance.ies.sve_core.PureWidget");
    }
}
