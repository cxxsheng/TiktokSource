package com.bytedance.android.livesdk.interactivity.interactive.dialog.provider;

import X.AbstractC1607460rp7;
import X.AbstractC1607590rpK;
import X.C1539540q3Z;
import X.C1607450rp6;
import X.C1607570rpI;
import X.C1607840rpj;
import X.InterfaceC1607360rox;
import X.InterfaceC1607690rpU;
import X.ViewOnClickListenerC1274604s1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.msgboard.DressListTextConfig;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.SkinSelection;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VsMsgBoardBottomTipSectionProvider implements InterfaceC1607360rox {
    public final Context LIZ;
    public final VSInputSectionType LIZIZ = VSInputSectionType.BOTTOM_TIP;
    public AbstractC1607590rpK LIZJ;
    public View LIZLLL;
    public TextView LJ;
    public final Interpolator LJFF;
    public boolean LJI;
    public VSInputSectionType LJII;
    public final VsMsgBoardBottomTipSectionProvider$sectionBridge$1 LJIIIIZZ;

    @Override // X.InterfaceC1607360rox
    public final void LIZ() {
    }

    @Override // X.InterfaceC1607360rox
    public final AbstractC1607460rp7 LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1607360rox
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1607360rox
    public final void LJ() {
    }

    @Override // X.InterfaceC1607360rox
    public final VSInputSectionType LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.livesdk.interactivity.interactive.dialog.provider.VsMsgBoardBottomTipSectionProvider$sectionBridge$1] */
    public VsMsgBoardBottomTipSectionProvider(Context context) {
        this.LIZ = context;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJFF = interpolatorCreate;
        this.LJII = VSInputSectionType.KEYBOARD;
        this.LJIIIIZZ = new InterfaceC1607690rpU() { // from class: com.bytedance.android.livesdk.interactivity.interactive.dialog.provider.VsMsgBoardBottomTipSectionProvider$sectionBridge$1
            @Override // X.InterfaceC1607690rpU
            public final void LJII(VSInputSectionType panelType) {
                Intrinsics.checkNotNullParameter(panelType, "panelType");
                this.LIZ.LJII = panelType;
            }

            @Override // X.InterfaceC1607690rpU
            public final void LJIIIZ(final SkinSelection skinSelection) {
                DataCenter widgetDataCenter;
                String str;
                DressListTextConfig dressListTextConfigLIZIZ;
                VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
                VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2;
                DataCenter widgetDataCenter2 = null;
                if (skinSelection != null) {
                    AbstractC1607590rpK abstractC1607590rpK = this.LIZ.LIZJ;
                    if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ2 = abstractC1607590rpK.LJIIZILJ()) != null) {
                        widgetDataCenter = vSInputPanelAttrsLJIIZILJ2.getWidgetDataCenter();
                    } else {
                        widgetDataCenter = null;
                    }
                    if (skinSelection.LIZ(widgetDataCenter)) {
                        VsMsgBoardBottomTipSectionProvider vsMsgBoardBottomTipSectionProvider = this.LIZ;
                        TextView textView = vsMsgBoardBottomTipSectionProvider.LJ;
                        if (textView != null) {
                            AbstractC1607590rpK abstractC1607590rpK2 = vsMsgBoardBottomTipSectionProvider.LIZJ;
                            if (abstractC1607590rpK2 != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK2.LJIIZILJ()) != null) {
                                widgetDataCenter2 = vSInputPanelAttrsLJIIZILJ.getWidgetDataCenter();
                            }
                            C1607840rpj c1607840rpjLJIIIIZZ = C1607570rpI.LJIIIIZZ(widgetDataCenter2);
                            if (c1607840rpjLJIIIIZZ == null || (dressListTextConfigLIZIZ = c1607840rpjLJIIIIZZ.LIZIZ()) == null || (str = dressListTextConfigLIZIZ.purchaseText) == null) {
                                str = "立即购买";
                            }
                            textView.setText(str);
                        }
                        this.LIZ.LJFF(true, skinSelection);
                        final VsMsgBoardBottomTipSectionProvider vsMsgBoardBottomTipSectionProvider2 = this.LIZ;
                        TextView textView2 = vsMsgBoardBottomTipSectionProvider2.LJ;
                        if (textView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ViewOnClickListenerC1274604s1(new Function1<View, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.interactive.dialog.provider.VsMsgBoardBottomTipSectionProvider$sectionBridge$1$updateTips$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:23:0x0047 A[PHI: r1
                                  0x0047: PHI (r1v17 X.0rpf) = (r1v3 X.0rpf), (r1v20 X.0rpf) binds: [B:22:0x0045, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Removed duplicated region for block: B:62:0x0136 A[PHI: r2
                                  0x0136: PHI (r2v4 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String) binds: [B:61:0x0134, B:59:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Type inference failed for: r0v24, types: [T, android.net.Uri] */
                                /* JADX WARN: Type inference failed for: r0v40, types: [T, android.net.Uri] */
                                @Override // kotlin.jvm.functions.Function1
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.View r11) {
                                    /*
                                        Method dump skipped, instructions count: 349
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.interactive.dialog.provider.VsMsgBoardBottomTipSectionProvider$sectionBridge$1$updateTips$1.invoke(java.lang.Object):java.lang.Object");
                                }
                            }, 500L));
                            return;
                        }
                        return;
                    }
                }
                this.LIZ.LJFF(false, skinSelection);
            }
        };
    }

    @Override // X.InterfaceC1607360rox
    public final View LJIIIZ(AbstractC1607590rpK panelBridge) {
        int i;
        TextView textView;
        double d;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        this.LIZJ = panelBridge;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2 = panelBridge.LJIIZILJ();
        if (vSInputPanelAttrsLJIIZILJ2 != null && vSInputPanelAttrsLJIIZILJ2.isPad()) {
            i = R.layout.__res_0x7f0d4152;
        } else {
            VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ3 = panelBridge.LJIIZILJ();
            if (vSInputPanelAttrsLJIIZILJ3 != null && vSInputPanelAttrsLJIIZILJ3.isPortrait()) {
                i = R.layout.__res_0x7f0d4150;
            } else {
                i = R.layout.__res_0x7f0d4151;
            }
        }
        ViewGroup.LayoutParams layoutParams = null;
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) null);
        this.LIZLLL = viewInflate;
        if (viewInflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ce__res_0x7f0a1412);
        } else {
            textView = null;
        }
        this.LJ = textView;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ4 = panelBridge.LJIIZILJ();
        if (vSInputPanelAttrsLJIIZILJ4 == null || !vSInputPanelAttrsLJIIZILJ4.isPortrait() || (((vSInputPanelAttrsLJIIZILJ = panelBridge.LJIIZILJ()) != null && vSInputPanelAttrsLJIIZILJ.isPad()) || (FoldScreenUtils.LJFF() && FoldScreenUtils.LJ()))) {
            TextView textView2 = this.LJ;
            if (textView2 != null) {
                layoutParams = textView2.getLayoutParams();
            }
            VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ5 = panelBridge.LJIIZILJ();
            if (vSInputPanelAttrsLJIIZILJ5 != null && vSInputPanelAttrsLJIIZILJ5.isPad()) {
                d = 0.5d;
            } else {
                d = 0.42d;
            }
            if (layoutParams != null) {
                layoutParams.width = (int) (C1539540q3Z.LJI() * d);
            }
            TextView textView3 = this.LJ;
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams);
            }
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1607360rox
    public final void LJI(VSInputSectionType vSInputSectionType, View view) {
        C1607450rp6.LIZ(vSInputSectionType, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000d A[PHI: r2
      0x000d: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:8:0x000b, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final boolean r5, com.bytedance.android.livesdk.interactivity.interactive.dialog.SkinSelection r6) {
        /*
            r4 = this;
            if (r5 == 0) goto L33
            java.lang.String r3 = ""
            if (r6 == 0) goto La
            java.lang.String r2 = r6.LIZ
            if (r2 != 0) goto Ld
        La:
            r2 = r3
            if (r6 == 0) goto L12
        Ld:
            java.lang.String r0 = r6.LIZIZ
            if (r0 == 0) goto L12
            r3 = r0
        L12:
            X.0rpK r0 = r4.LIZJ
            if (r0 == 0) goto L3f
            java.util.Map r0 = r0.LJIIJJI()
        L1a:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            if (r0 == 0) goto L24
            r1.putAll(r0)
        L24:
            java.lang.String r0 = "vs_medal_id"
            r1.put(r0, r3)
            java.lang.String r0 = "vs_skin_id"
            r1.put(r0, r2)
            java.lang.String r0 = "livesdk_vs_guest_book_skin_buy_icon_show"
            X.C1607620rpN.LJ(r0, r1)
        L33:
            X.0rpK r0 = r4.LIZJ
            if (r0 == 0) goto L3a
            r0.LJIJJLI(r5)
        L3a:
            boolean r0 = r4.LJI
            if (r5 != r0) goto L41
            return
        L3f:
            r0 = 0
            goto L1a
        L41:
            r4.LJI = r5
            com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType r1 = r4.LJII
            com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType r0 = com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType.KEYBOARD
            if (r1 != r0) goto L77
            if (r5 == 0) goto L61
            android.view.View r0 = r4.LIZLLL
            r1 = 1
            if (r0 == 0) goto L53
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJJIFFI(r0, r1)
        L53:
            android.view.View r0 = r4.LIZLLL
            if (r0 == 0) goto L60
            android.view.ViewGroup r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIILLIIL(r0)
            if (r0 == 0) goto L60
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJJIFFI(r0, r1)
        L60:
            return
        L61:
            android.view.View r0 = r4.LIZLLL
            r1 = 0
            if (r0 == 0) goto L69
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJJIFFI(r0, r1)
        L69:
            android.view.View r0 = r4.LIZLLL
            if (r0 == 0) goto L60
            android.view.ViewGroup r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIILLIIL(r0)
            if (r0 == 0) goto L60
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJJIFFI(r0, r1)
            return
        L77:
            r0 = 2
            int[] r0 = new int[r0]
            r0 = {x0098: FILL_ARRAY_DATA , data: [0, 1} // fill-array
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofInt(r0)
            r0 = 300(0x12c, double:1.48E-321)
            android.animation.ValueAnimator r1 = r2.setDuration(r0)
            X.0rpP r0 = new X.0rpP
            r0.<init>()
            r1.addUpdateListener(r0)
            android.view.animation.Interpolator r0 = r4.LJFF
            r1.setInterpolator(r0)
            r1.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.interactive.dialog.provider.VsMsgBoardBottomTipSectionProvider.LJFF(boolean, com.bytedance.android.livesdk.interactivity.interactive.dialog.SkinSelection):void");
    }
}
