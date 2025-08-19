package X;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.poi.RemoveBlankEllipsizeTextView;
import com.ss.android.ugc.aweme.poi.anchor.ab.PoiTagChangeMarginRight;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16AL, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16AL implements AnonymousClass1689<C16AJ> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4255m = 0;
    public final View a;
    public final ViewGroup b;
    public final RemoteImageView c;
    public final DmtTextView d;
    public final ImageView e;
    public final DmtTextView f;
    public final ViewGroup g;
    public final ImageView h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final LinearLayout l;

    @Override // X.AnonymousClass1689
    public final void reset() {
        LJFF();
    }

    public final void LJFF() {
        this.a.setVisibility(0);
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        this.e.setVisibility(0);
        this.f.setVisibility(0);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
    }

    public C16AL(View origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.a = origin;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.m9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.pzr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.f_9_res_0x7f0a2ce0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id._3p9_res_0x7f0ac0eb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.j4j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t5__res_0x7f0a8427);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.l = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
    }

    public void LIZ(final C16AJ state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.e.setVisibility(0);
        this.e.setAlpha(1.0f);
        if (TextUtils.isEmpty(state.LIZIZ)) {
            this.e.setVisibility(8);
        }
        this.d.setVisibility(0);
        this.d.setAlpha(1.0f);
        this.d.setText(state.LIZIZ);
        FrescoHelper.LJIIJJI(state.LIZLLL, this.c);
        ViewCompat.setAccessibilityDelegate(this.b, new AccessibilityDelegateCompat() { // from class: X.16Ah
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setTooltipText(state.LIZJ);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // X.AnonymousClass1689
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C16AJ r5) {
        /*
            r4 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.LJFF()
            r4.LJ(r5)
            r4.LIZ(r5)
            boolean r0 = r5.LIZ
            if (r0 == 0) goto L61
            android.view.View r1 = r4.a
            r0 = 0
            r1.setVisibility(r0)
        L18:
            boolean r0 = r4.i
            if (r0 == 0) goto L5b
            android.view.ViewGroup r0 = r4.b
            android.view.ViewParent r0 = r0.getParent()
            r3 = 0
            if (r0 == 0) goto L5f
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L5f
            android.view.ViewParent r2 = r0.getParent()
        L2f:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 == 0) goto L5c
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L5d
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
        L3b:
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L47
            r3 = r1
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            if (r3 == 0) goto L47
            r0 = -2
            r3.width = r0
        L47:
            if (r2 == 0) goto L5b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r3)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r4.f
            r0 = 141(0x8d, float:1.98E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(r0)
            r1.setMaxWidth(r0)
        L5b:
            return
        L5c:
            r2 = r3
        L5d:
            r1 = r3
            goto L3b
        L5f:
            r2 = r3
            goto L2f
        L61:
            android.view.View r1 = r4.a
            r0 = 8
            r1.setVisibility(r0)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16AL.LIZIZ(X.16AJ):void");
    }

    public void LJ(C16AJ state) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(state, "state");
        C16AO c16ao = state.LJ;
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(this.l);
        c1317904z0LIZ.LIZ(c16ao.LIZJ);
        c1317904z0LIZ.LIZJ();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), c16ao.LIZ);
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(c16ao.LIZIZ);
        this.f.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.f.setTypeface(typefaceDefaultFromStyle);
        this.d.setFontType(FontName.REGULAR);
        this.d.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.d.setTypeface(typefaceDefaultFromStyle);
        this.e.setImageResource(c16ao.LIZLLL);
        this.c.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int iDip2Px = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 2.0f);
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(iDip2Px);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, marginLayoutParams);
        this.h.setImageResource(R.drawable.__res_0x7f084230);
        float fLIZ = FeedUiOptAB.LIZ(13.0f);
        this.f.setTextSize(2, fLIZ);
        this.d.setTextSize(2, fLIZ);
        ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams3 = this.g.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams3).setMarginStart(((ViewGroup.MarginLayoutParams) layoutParams2).width + ((int) UIUtils.dip2Px(this.a.getContext(), 6.0f)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams3);
            }
        }
    }

    public final void LIZLLL(boolean z, C16AJ state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Lazy lazy = PoiTagChangeMarginRight.LIZ;
        if (PoiTagChangeMarginRight.LIZIZ && z) {
            DmtTextView dmtTextView = this.f;
            if (dmtTextView instanceof RemoveBlankEllipsizeTextView) {
                ((RemoveBlankEllipsizeTextView) dmtTextView).setSuffixEnable(true);
            }
        }
        this.f.setText(state.LIZJ);
    }
}
