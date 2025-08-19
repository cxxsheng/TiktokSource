package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330400CqZ extends LinearLayout {
    public InterfaceC330420Cqb a;

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return (i - 1) - i2;
    }

    public InterfaceC330420Cqb getHeadAbility() {
        return this.a;
    }

    public final C330580Cqr getHeadView() {
        if (getChildCount() == 0) {
            return null;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof C330580Cqr)) {
            return null;
        }
        return (C330580Cqr) childAt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C330400CqZ(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        if (ECSettingKeys.getEC_PDP_TRY_FIX_HEAD_COVER()) {
            setChildrenDrawingOrderEnabled(true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.con.AnchorV4HeadV2ViewWrapper", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_container_AnchorV4HeadV2ViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f6  */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Cqa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setHeadAbility(X.InterfaceC330420Cqb r10) {
        /*
            r9 = this;
            r9.a = r10
            if (r10 == 0) goto L88
            X.0Cqr r4 = new X.0Cqr
            android.content.Context r0 = r9.getContext()
            java.lang.String r8 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)
            r4.<init>(r0, r10)
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r6 = -1
            r5 = -2
            r0.<init>(r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r0)
            r9.addView(r4)
            boolean r0 = X.C337140D3l.LJ()
            r7 = 0
            r3 = 0
            if (r0 != 0) goto Lf6
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r10.getAnchorV4VM()
            com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta r0 = r0.bl1()
            if (r0 == 0) goto Lf3
            boolean r0 = r0.getEnablePDPOptimize()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L39:
            boolean r0 = X.C337620D5h.LJIIIIZZ(r0)
            if (r0 != 0) goto Lf6
            boolean r0 = X.C334320Cwt.LJII
            if (r0 != 0) goto Lf6
            r2 = 0
        L44:
            boolean r0 = X.C331160Crn.LJ
            if (r0 == 0) goto L8e
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L54
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 != 0) goto L59
        L54:
            android.view.ViewGroup$MarginLayoutParams r1 = new android.view.ViewGroup$MarginLayoutParams
            r1.<init>(r5, r5)
        L59:
            if (r2 == 0) goto L8c
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO r0 = r10.FU()
            if (r0 == 0) goto L89
            java.lang.Integer r0 = r0.getBottomHeight()
            if (r0 == 0) goto L89
            int r0 = r0.intValue()
        L6b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C357840Dtj.LIZ(r0)
        L73:
            r1.bottomMargin = r0
            boolean r0 = X.C331160Crn.LIZLLL
            if (r0 == 0) goto L83
            boolean r0 = r10.isExpanded()
            if (r0 == 0) goto L83
            int r3 = X.C332600Cu7.LIZ()
        L83:
            r1.topMargin = r3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r1)
        L88:
            return
        L89:
            r0 = 12
            goto L6b
        L8c:
            r0 = 0
            goto L73
        L8e:
            if (r2 == 0) goto L88
            com.bytedance.android.shopping.anchorv4.voavhs.headbottom.AnchorV4HeadBottomView r2 = new com.bytedance.android.shopping.anchorv4.voavhs.headbottom.AnchorV4HeadBottomView
            android.content.Context r1 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
            r0 = 6
            r2.<init>(r1, r7, r0)
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r0.<init>(r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r0)
            r2.setHeadViewAbility(r10)
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(r2)
            r9.addView(r2)
            X.0Cqa r0 = new X.0Cqa
            r0.<init>()
            r10.SD(r0)
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r10.getAnchorV4VM()
            java.util.List<X.0CnG> r1 = r0.H1
            X.0CnG r0 = r2.getHeadViewStatusListener()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            boolean r0 = r10.LQ()
            if (r0 != 0) goto L88
            com.bytedance.android.shopping.anchorv3.detail.utils.Device r0 = com.bytedance.android.shopping.anchorv3.detail.utils.Device.LIZ
            r0.getClass()
            boolean r0 = com.bytedance.android.shopping.anchorv3.detail.utils.Device.LIZ()
            if (r0 == 0) goto L88
            boolean r0 = r10.LJFF()
            if (r0 != 0) goto L88
            X.0Cqf r1 = r10.r7()
            X.0Cqc r0 = new X.0Cqc
            r0.<init>()
            r1.LJIILLIIL(r0)
            boolean r0 = r10.isExpanded()
            if (r0 != 0) goto L88
            r0 = 0
            r2.setAlpha(r0)
            return
        Lf3:
            r0 = r7
            goto L39
        Lf6:
            r2 = 1
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C330400CqZ.setHeadAbility(X.0Cqb):void");
    }
}
