package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendViewFlipper;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a10, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922910a10 extends AbstractC922540a0P {
    public static final /* synthetic */ int u = 0;
    public InterfaceC922920a11 j;
    public FrameLayout k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f2703m;
    public final DmtTextView n;
    public final DmtTextView o;
    public ViewGroup p;
    public final DmtTextView q;
    public final DmtTextView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f2704t;

    @Override // X.AbstractC923030a1C
    public String getTagString() {
        return "LiveLifeExtendAreaView";
    }

    public final ViewGroup getBottomGroup() {
        return this.p;
    }

    public final FrameLayout getMPreIconContainer() {
        return this.k;
    }

    public final ViewGroup getMidGroup() {
        return this.l;
    }

    @Override // X.AbstractC923030a1C
    public PreviewExtendArea getData() {
        return getMExtendData();
    }

    public final SmartImageView getPreIcon() {
        return getMPreIcon();
    }

    @Override // X.AbstractC923030a1C
    public final void LJIIIIZZ() {
        Integer enableClickableArea;
        DmtTextView dmtTextView = this.f2703m;
        if (dmtTextView != null) {
            dmtTextView.setText((CharSequence) null);
        }
        DmtTextView dmtTextView2 = this.n;
        if (dmtTextView2 != null) {
            dmtTextView2.setText((CharSequence) null);
        }
        DmtTextView dmtTextView3 = this.o;
        if (dmtTextView3 != null) {
            dmtTextView3.setText((CharSequence) null);
        }
        DmtTextView dmtTextView4 = this.q;
        if (dmtTextView4 != null) {
            dmtTextView4.setText((CharSequence) null);
        }
        DmtTextView dmtTextView5 = this.r;
        if (dmtTextView5 != null) {
            dmtTextView5.setText((CharSequence) null);
        }
        DmtTextView dmtTextView6 = this.s;
        if (dmtTextView6 != null) {
            dmtTextView6.setText((CharSequence) null);
        }
        DmtTextView dmtTextView7 = this.f2704t;
        if (dmtTextView7 != null) {
            dmtTextView7.setText((CharSequence) null);
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        PreviewExtendArea mExtendData = getMExtendData();
        if (mExtendData != null && (enableClickableArea = mExtendData.getEnableClickableArea()) != null && enableClickableArea.intValue() != 0) {
            SmartImageView mPreIcon = getMPreIcon();
            if (mPreIcon != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mPreIcon, null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        }
    }

    public final void setBottomGroup(ViewGroup viewGroup) {
        this.p = viewGroup;
    }

    public final void setMPreIconContainer(FrameLayout frameLayout) {
        this.k = frameLayout;
    }

    public final void setMidGroup(ViewGroup viewGroup) {
        this.l = viewGroup;
    }

    @Override // X.AbstractC922540a0P, X.AbstractC923030a1C, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.LiveLifeExtendAreaView", "com_ss_android_ugc_aweme_feed_widget_extendarea_view_LiveLifeExtendAreaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC923030a1C
    public final boolean LIZIZ(PreviewExtendArea previewExtendArea) {
        List<Part> rightPart;
        List<Part> midPart;
        List<Part> bottomPart;
        List<Part> rightPart2;
        List<Part> midPart2;
        PreviewExtendArea data = getData();
        List<Part> bottomPart2 = null;
        if (data != null) {
            rightPart = data.getRightPart();
        } else {
            rightPart = null;
        }
        String strLIZLLL = AbstractC923030a1C.LIZLLL(rightPart);
        if (data != null) {
            midPart = data.getMidPart();
        } else {
            midPart = null;
        }
        String strLIZLLL2 = AbstractC923030a1C.LIZLLL(midPart);
        if (data != null) {
            bottomPart = data.getBottomPart();
        } else {
            bottomPart = null;
        }
        String strLIZLLL3 = AbstractC923030a1C.LIZLLL(bottomPart);
        if (previewExtendArea != null) {
            rightPart2 = previewExtendArea.getRightPart();
        } else {
            rightPart2 = null;
        }
        String strLIZLLL4 = AbstractC923030a1C.LIZLLL(rightPart2);
        if (previewExtendArea != null) {
            midPart2 = previewExtendArea.getMidPart();
        } else {
            midPart2 = null;
        }
        String strLIZLLL5 = AbstractC923030a1C.LIZLLL(midPart2);
        if (previewExtendArea != null) {
            bottomPart2 = previewExtendArea.getBottomPart();
        }
        String strLIZLLL6 = AbstractC923030a1C.LIZLLL(bottomPart2);
        if (TextUtils.equals(strLIZLLL, strLIZLLL4) && TextUtils.equals(strLIZLLL2, strLIZLLL5) && TextUtils.equals(strLIZLLL3, strLIZLLL6)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C922910a10(int i, Context context, VHPreviewContext vHPreviewContext) throws Throwable {
        SmartImageView smartImageView;
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        ViewGroup viewGroup2;
        DmtTextView dmtTextView4;
        DmtTextView dmtTextView5;
        DmtTextView dmtTextView6;
        super(i, context, vHPreviewContext);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this, true);
        setMExtendContainer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o5o);
        } else {
            smartImageView = null;
        }
        setMPreIcon(smartImageView);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i1a);
        } else {
            frameLayout = null;
        }
        this.k = frameLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_k_res_0x7f0a7217);
        } else {
            viewGroup = null;
        }
        this.l = viewGroup;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_n_res_0x7f0a721a);
        } else {
            dmtTextView = null;
        }
        this.f2703m = dmtTextView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_m_res_0x7f0a7219);
        } else {
            dmtTextView2 = null;
        }
        this.n = dmtTextView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_q_res_0x7f0a721d);
        } else {
            dmtTextView3 = null;
        }
        this.o = dmtTextView3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_k_res_0x7f0a12b2);
        } else {
            viewGroup2 = null;
        }
        this.p = viewGroup2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_m_res_0x7f0a12b4);
        } else {
            dmtTextView4 = null;
        }
        this.q = dmtTextView4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_l_res_0x7f0a12b3);
        } else {
            dmtTextView5 = null;
        }
        this.r = dmtTextView5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView6 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_n_res_0x7f0a12b5);
        } else {
            dmtTextView6 = null;
        }
        this.s = dmtTextView6;
        this.f2704t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v__) : null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
    @Override // X.AbstractC923030a1C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea r12, com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.String r14) {
        /*
            r11 = this;
            r4 = r11
            super.LIZ(r12, r13, r14)
            if (r12 != 0) goto L7
            return
        L7:
            X.0a11 r0 = r4.j
            r1 = 0
            if (r0 != 0) goto L24
            com.bytedance.android.livesdkapi.depend.model.live.LiveLifeModel r0 = r12.getLiveLifeModel()
            if (r0 == 0) goto L1d
            java.lang.String r2 = r0.b
            if (r2 == 0) goto L1d
            int r0 = r2.hashCode()
            switch(r0) {
                case 54: goto Laf;
                case 55: goto La5;
                case 56: goto L96;
                case 57: goto L88;
                default: goto L1d;
            }
        L1d:
            X.0a2r r0 = new X.0a2r
            r0.<init>(r4)
        L22:
            r4.j = r0
        L24:
            java.util.List r8 = r12.getMidPart()
            r9 = 0
            if (r8 == 0) goto Lc0
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto Lc0
            com.bytedance.ies.dmt.ui.widget.DmtTextView r5 = r4.f2703m
            com.bytedance.ies.dmt.ui.widget.DmtTextView r6 = r4.n
            com.bytedance.ies.dmt.ui.widget.DmtTextView r7 = r4.o
            r10 = r9
            r4.LJI(r5, r6, r7, r8, r9, r10)
            java.util.List r8 = r12.getBottomPart()
            if (r8 == 0) goto L7e
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L7e
            android.view.ViewGroup r0 = r4.p
            if (r0 == 0) goto L4e
            r0.setVisibility(r9)
        L4e:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r5 = r4.q
            com.bytedance.ies.dmt.ui.widget.DmtTextView r6 = r4.r
            com.bytedance.ies.dmt.ui.widget.DmtTextView r7 = r4.s
            r10 = r9
            r4.LJI(r5, r6, r7, r8, r9, r10)
        L58:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r3 = r4.f2704t
            if (r3 == 0) goto L6f
            java.util.List r2 = r12.getRightPart()
            if (r2 != 0) goto L66
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L66:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.f2704t
            android.text.SpannableStringBuilder r0 = r4.LIZJ(r2, r0, r9, r9)
            r3.setText(r0)
        L6f:
            X.0a11 r0 = r4.j
            if (r0 != 0) goto L7c
            java.lang.String r0 = "mUiStyleProcessor"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L78:
            r1.LIZ(r12)
            return
        L7c:
            r1 = r0
            goto L78
        L7e:
            android.view.ViewGroup r2 = r4.p
            if (r2 == 0) goto L58
            r0 = 8
            r2.setVisibility(r0)
            goto L58
        L88:
            java.lang.String r0 = "9"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1d
            X.0a2q r0 = new X.0a2q
            r0.<init>(r4)
            goto L22
        L96:
            java.lang.String r0 = "8"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.feed.widget.extendarea.view.livelife.UIStyle3 r0 = new com.ss.android.ugc.aweme.feed.widget.extendarea.view.livelife.UIStyle3
            r0.<init>(r4)
            goto L22
        La5:
            java.lang.String r0 = "7"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Lb9
            goto L1d
        Laf:
            java.lang.String r0 = "6"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Lb9
            goto L1d
        Lb9:
            X.0a2r r0 = new X.0a2r
            r0.<init>(r4)
            goto L22
        Lc0:
            X.C915890Zpg.LIZLLL(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C922910a10.LIZ(com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    public final void LJIIJJI(PreviewExtendArea previewExtendArea, PreviewExtendArea previewExtendArea2, boolean z, ExtendViewFlipper viewFlipper) {
        Intrinsics.checkNotNullParameter(viewFlipper, "viewFlipper");
        if (this.j != null && getMExtendData() != null) {
            InterfaceC922920a11 interfaceC922920a11 = this.j;
            if (interfaceC922920a11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUiStyleProcessor");
                interfaceC922920a11 = null;
            }
            interfaceC922920a11.LIZIZ(previewExtendArea, previewExtendArea2, z, viewFlipper);
        }
    }
}
