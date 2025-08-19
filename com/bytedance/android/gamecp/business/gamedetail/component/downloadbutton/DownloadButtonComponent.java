package com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton;

import X.C19619111ic;
import X.C19619511ig;
import X.C19626811jr;
import X.C19630311kQ;
import X.C19630611kT;
import X.C19643411mX;
import X.C637502Ty;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadButtonComponent extends GameDetailComponent<C19630311kQ> {
    public DownloadButtonComponent() {
        super("download_button");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        C19630611kT c19630611kT;
        C19619111ic c19619111ic;
        C19619511ig c19619511ig;
        C19626811jr c19626811jr;
        float f;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            c19630611kT = (C19630611kT) C637502Ty.LJII(C19630611kT.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            }
            c19619111ic = (C19619111ic) C637502Ty.LJII(C19619111ic.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        } else {
            c19630611kT = null;
            c19619111ic = null;
        }
        InterfaceC19618611iX interfaceC19618611iX = this.LJI;
        if (interfaceC19618611iX instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX;
        } else {
            c19619511ig = null;
        }
        InterfaceC19618611iX interfaceC19618611iX2 = this.LJII;
        if (interfaceC19618611iX2 instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX2;
        } else {
            c19626811jr = null;
        }
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        return new C19630311kQ(strLIZIZ, c19619111ic, c19630611kT, c19626811jr, Float.valueOf(f));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[PHI: r3
      0x0018: PHI (r3v3 X.11jO) = (r3v0 X.11jO), (r3v4 X.11jO) binds: [B:10:0x0016, B:8:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001c A[PHI: r3
      0x001c: PHI (r3v2 X.11jO) = (r3v0 X.11jO), (r3v3 X.11jO) binds: [B:10:0x0016, B:12:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.sve_core.PureWidget<X.C19630311kQ> LIZ(X.C19664911q0 r8, com.bytedance.ies.sve_list.SVEAdapter<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, ?> r9, androidx.fragment.app.FragmentManager r10, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_core.PureWidget<X.C19630311kQ>, kotlin.Unit> r11) {
        /*
            r7 = this;
            X.11iX r6 = r7.LJII
            boolean r0 = r6 instanceof X.C19626811jr
            if (r0 == 0) goto L3a
            X.11jr r6 = (X.C19626811jr) r6
        L8:
            com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.GameDownloadButtonItemWidget r5 = new com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.GameDownloadButtonItemWidget
            r4 = 0
            if (r8 == 0) goto L11
            X.11jO r3 = r8.LJII
            if (r3 != 0) goto L18
        L11:
            X.11jO r3 = new X.11jO
            r3.<init>(r4)
            if (r8 == 0) goto L1c
        L18:
            X.11kK r2 = r8.LJIIIZ
            if (r2 != 0) goto L21
        L1c:
            X.11kK r2 = new X.11kK
            r2.<init>(r4)
        L21:
            if (r6 == 0) goto L2b
            boolean r1 = r6.LJII()
            r0 = 1
            if (r1 != r0) goto L2b
            r4 = 1
        L2b:
            r5.<init>(r3, r6, r2, r4)
            r0 = 112(0x70, float:1.57E-43)
            kotlin.jvm.internal.AFLambdaS397S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS397S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS397S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS397S0000000_39) r0
            r5.Eh(r0)
            return r5
        L3a:
            r6 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.DownloadButtonComponent.LIZ(X.11q0, com.bytedance.ies.sve_list.SVEAdapter, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function1):com.bytedance.ies.sve_core.PureWidget");
    }
}
