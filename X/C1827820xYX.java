package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xYX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1827820xYX extends FrameLayout {
    public final int A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public Drawable H0;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Integer f3791J;
    public final boolean K;
    public View L;
    public CircleDraweeView M;
    public FrameLayout N;

    /* renamed from: O, reason: collision with root package name */
    public View f3792O;
    public TextView P;
    public View Q;
    public View R;
    public ColorStateList S;
    public final ColorStateList T;
    public boolean U;
    public int V;
    public int W;
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final boolean h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3793m;
    public final int n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f3794t;
    public final int u;
    public final int v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    public int LJI() {
        return R.layout.__res_0x7f0d3720;
    }

    public void LJIIJ(boolean z) {
    }

    public final int getBorderColorRes() {
        return this.f3794t;
    }

    public final int getBorderPadding() {
        return this.z;
    }

    public final View getBorderView() {
        return this.Q;
    }

    public final int getBorderWidth() {
        return this.s;
    }

    public final int getContainerHeight() {
        return this.f;
    }

    public final int getContainerWidth() {
        return this.e;
    }

    public final View getDotView() {
        return this.R;
    }

    public final boolean getEnableBorder() {
        return this.r;
    }

    public final boolean getEnableCellStyle() {
        return this.G;
    }

    public final boolean getEnableExpandBorder() {
        return this.F;
    }

    public final boolean getEnableNewStickerPanel() {
        return this.E;
    }

    public final boolean getEnableTemplateEdit() {
        return this.K;
    }

    public final int getImageMarginLeft() {
        return this.j;
    }

    public final int getImageMarginTop() {
        return this.i;
    }

    public final int getImgHeight() {
        return this.d;
    }

    public final int getImgLayoutHeight() {
        return this.W;
    }

    public final int getImgLayoutWidth() {
        return this.V;
    }

    public final int getImgWidth() {
        return this.c;
    }

    public final int getRoundRadius() {
        return this.b;
    }

    public final int getRoundRadiusForIcon() {
        return this.w;
    }

    public final boolean getSelected() {
        return this.U;
    }

    public final Integer getShadowBorderBGColor() {
        return this.f3791J;
    }

    public final boolean getSimpleLayoutMode() {
        return this.C;
    }

    public final TextView getTextView() {
        return this.P;
    }

    public final boolean getUseRetryView() {
        return this.I;
    }

    public final boolean getUseShadowBorder() {
        return this.D;
    }

    public final boolean LJIIL() {
        if (!this.F) {
            if (this.E && this.H) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final CircleDraweeView getImageView() {
        CircleDraweeView circleDraweeView = this.M;
        if (circleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            return null;
        }
        return circleDraweeView;
    }

    public final View getImageViewContainer() {
        View view = this.L;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageViewContainer");
            return null;
        }
        return view;
    }

    public final Drawable getPlaceHolderDrawableCached() {
        if (this.H0 == null) {
            this.H0 = getPlaceHolderDrawable();
        }
        return this.H0;
    }

    public View getBorderLayout() throws Resources.NotFoundException {
        if (this.r && this.Q == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewLIZLLL = LIZLLL(context);
            FrameLayout frameLayout = this.N;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageLayoutContainer");
                frameLayout = null;
            }
            frameLayout.addView(viewLIZLLL);
            this.Q = viewLIZLLL;
        }
        return this.Q;
    }

    public final CircleDraweeView getDynamicView() {
        CircleDraweeView circleDraweeView = this.M;
        if (circleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            circleDraweeView = null;
        }
        circleDraweeView.setClipToOutline(true);
        CircleDraweeView circleDraweeView2 = this.M;
        if (circleDraweeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            circleDraweeView2 = null;
        }
        circleDraweeView2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0xYd
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.LIZ.getRoundRadiusForIcon());
            }
        });
        CircleDraweeView circleDraweeView3 = this.M;
        if (circleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            return null;
        }
        return circleDraweeView3;
    }

    public void LIZ() {
        int i;
        int i2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, this.s);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iDip2Px2 = (int) UIUtils.dip2Px(context2, this.z);
        boolean z = this.r;
        if (z) {
            i = (iDip2Px * 2) + (iDip2Px2 * 2) + this.c;
        } else {
            i = this.c;
        }
        this.V = i;
        if (z) {
            i2 = (iDip2Px * 2) + (iDip2Px2 * 2) + this.d;
        } else {
            i2 = this.d;
        }
        this.W = i2;
    }

    public final Drawable getPlaceHolderDrawable() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c26);
        if (this.g != 0) {
            return C0X0R.LJ(getResources().getDrawable(this.g), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c27));
        }
        if (this.a) {
            C0QZ3 c0qz3 = new C0QZ3();
            c0qz3.LIZLLL(1);
            c0qz3.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0);
            return c0qz3.LIZ();
        }
        C0QZ3 c0qz32 = new C0QZ3();
        c0qz32.LIZLLL(0);
        c0qz32.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        c0qz32.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0);
        c0qz32.LIZJ(this.b);
        return c0qz32.LIZ();
    }

    public final void setBorderView(View view) {
        this.Q = view;
    }

    public final void setDotView(View view) {
        this.R = view;
    }

    public final void setImgLayoutHeight(int i) {
        this.W = i;
    }

    public final void setImgLayoutWidth(int i) {
        this.V = i;
    }

    public final void setPlaceHolderDrawableCached(Drawable drawable) {
        this.H0 = drawable;
    }

    public void setCustomSelected(boolean z) throws Resources.NotFoundException {
        LJIIIIZZ(z, false);
    }

    public void LJIIJJI(boolean z) {
        int i;
        View view = this.R;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public View LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        StyleTextView styleTextView = new StyleTextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleTextView, layoutParams);
        styleTextView.setGravity(17);
        return styleTextView;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.textimageview.BaseImageTextView", "com_ss_android_ugc_tools_view_widget_textimageview_BaseImageTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setText(CharSequence charSequence) {
        TextView textView;
        if (charSequence != null && charSequence.length() != 0 && (textView = this.P) != null) {
            if (((int) textView.getPaint().measureText(charSequence, 0, charSequence.length())) > this.c && this.q) {
                textView.setGravity(8388611);
            } else {
                textView.setGravity(17);
            }
            textView.setText(charSequence);
        }
    }

    public View LIZLLL(Context context) throws Resources.NotFoundException {
        GradientDrawable gradientDrawableLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        int iDip2Px = (int) UIUtils.dip2Px(context, this.s);
        int iDip2Px2 = (iDip2Px * 2) + (((int) UIUtils.dip2Px(context, this.z)) * 2);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(this.c + iDip2Px2, iDip2Px2 + this.d);
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), this.f3794t);
        if (this.a) {
            C0QZ3 c0qz3 = new C0QZ3();
            c0qz3.LIZLLL(1);
            c0qz3.LIZIZ(0);
            c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iDip2Px);
            gradientDrawableLIZ = c0qz3.LIZ();
        } else {
            C0QZ3 c0qz32 = new C0QZ3();
            c0qz32.LIZLLL(0);
            c0qz32.LIZIZ(0);
            c0qz32.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iDip2Px);
            c0qz32.LIZJ(this.b);
            gradientDrawableLIZ = c0qz32.LIZ();
        }
        view.setBackground(gradientDrawableLIZ);
        return view;
    }

    public View LJ(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        int iDip2Px = (int) UIUtils.dip2Px(context, 6.0f);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(iDip2Px, iDip2Px);
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), this.u);
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZLLL(1);
        c0qz3.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, (int) UIUtils.dip2Px(context, this.v));
        view.setBackground(c0qz3.LIZ());
        return view;
    }

    public View LJFF(Context context) throws Throwable {
        int i;
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJI(), frameLayout, false);
        if (this.y) {
            i = -2;
        } else {
            i = -1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, i));
        frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (this.y) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.c, this.d);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }

    public final void LIZJ(Context context) throws Resources.NotFoundException {
        Drawable placeHolderDrawable;
        ColorStateList textColors;
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ();
        this.L = LJFF(context);
        View view = this.L;
        FrameLayout frameLayout = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageViewContainer");
            view = null;
        }
        CircleDraweeView circleDraweeView = (CircleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hj__res_0x7f0a34df);
        GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(getResources()).build();
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setRoundAsCircle(this.a);
        if (!this.a) {
            roundingParams.setCornersRadius(this.w);
        }
        genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
        if (C2314321Fbf.LIZIZ.LJII()) {
            placeHolderDrawable = getPlaceHolderDrawableCached();
        } else {
            placeHolderDrawable = getPlaceHolderDrawable();
        }
        genericDraweeHierarchyBuild.setPlaceholderImage(placeHolderDrawable);
        genericDraweeHierarchyBuild.setFailureImage(placeHolderDrawable);
        circleDraweeView.setHierarchy(genericDraweeHierarchyBuild);
        Intrinsics.checkNotNull(circleDraweeView);
        this.M = circleDraweeView;
        if (this.h) {
            this.f3792O = LJII(context);
            View view2 = this.f3792O;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) view2;
            if (this.q) {
                textView.setSingleLine();
            }
            textView.setTextSize(1, this.A);
            this.P = textView;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), this.o));
            TextView textView2 = this.P;
            if (textView2 != null) {
                textColors = textView2.getTextColors();
            } else {
                textColors = null;
            }
            this.S = textColors;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        LIZIZ(this.y, linearLayout);
        addView(linearLayout);
        this.N = new FrameLayout(context);
        View view3 = this.L;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageViewContainer");
            view3 = null;
        }
        FrameLayout frameLayout2 = this.N;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageLayoutContainer");
            frameLayout2 = null;
        }
        LJIIIZ(view3, frameLayout2, this.V, this.W, this.y);
        FrameLayout frameLayout3 = this.N;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageLayoutContainer");
            frameLayout3 = null;
        }
        View view4 = this.L;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageViewContainer");
            view4 = null;
        }
        frameLayout3.addView(view4);
        FrameLayout frameLayout4 = this.N;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageLayoutContainer");
        } else {
            frameLayout = frameLayout4;
        }
        linearLayout.addView(frameLayout);
        View view5 = this.f3792O;
        if (view5 != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(view5.getLayoutParams());
            layoutParams.gravity = 1;
            layoutParams.topMargin = (int) UIUtils.dip2Px(context, this.k);
            layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, this.l);
            layoutParams.leftMargin = (int) UIUtils.dip2Px(context, this.f3793m);
            layoutParams.rightMargin = (int) UIUtils.dip2Px(context, this.n);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams);
            linearLayout.addView(view5);
        }
        if (this.x) {
            View viewLJ = LJ(context);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(viewLJ.getLayoutParams());
            layoutParams2.gravity = 8388661;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJ, layoutParams2);
            linearLayout.addView(viewLJ);
            this.R = viewLJ;
        }
        LJIIIIZZ(false, true);
        LJIIJJI(false);
    }

    public void LIZIZ(boolean z, LinearLayout rootViewLayout) {
        int i;
        Intrinsics.checkNotNullParameter(rootViewLayout, "rootViewLayout");
        if (z) {
            i = -1;
        } else {
            i = -2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootViewLayout, layoutParams);
        rootViewLayout.setOrientation(1);
    }

    public void LJIIIIZZ(boolean z, boolean z2) throws Resources.NotFoundException {
        int i;
        if (this.U == z && !z2) {
            return;
        }
        this.U = z;
        TextView textView = this.P;
        if (textView != null) {
            if (z) {
                this.S = textView.getTextColors();
                textView.setTextColor(this.T);
                if (this.p) {
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                }
                if (this.q) {
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                }
            } else {
                ColorStateList colorStateList = this.S;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                if (this.p) {
                    textView.setTypeface(Typeface.DEFAULT);
                }
            }
            textView.setEllipsize(null);
            if (this.B) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        if (this.Q == null && !z) {
            return;
        }
        View borderLayout = getBorderLayout();
        if (borderLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            borderLayout.setVisibility(i);
        }
        LJIIJ(z);
    }

    public void LJIIIZ(View imageViewContainer, FrameLayout imageLayoutContainer, int i, int i2, boolean z) {
        LinearLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(imageViewContainer, "imageViewContainer");
        Intrinsics.checkNotNullParameter(imageLayoutContainer, "imageLayoutContainer");
        if (z) {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new LinearLayout.LayoutParams(i, i2);
        }
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageLayoutContainer, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(imageViewContainer.getLayoutParams());
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewContainer, layoutParams2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1827820xYX(Context context, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z3, boolean z4, boolean z5, int i15, int i16, int i17, int i18, int i19, boolean z6, boolean z7, boolean z8, int i20, int i21, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, Integer num, boolean z17, int i22, int i23) throws Resources.NotFoundException {
        super(context);
        int i24 = i8;
        int i25 = i7;
        int i26 = i5;
        boolean z18 = z14;
        boolean z19 = z13;
        boolean z20 = z12;
        boolean z21 = z11;
        boolean z22 = z16;
        boolean z23 = z10;
        boolean z24 = z9;
        boolean z25 = z3;
        Integer num2 = num;
        int i27 = i21;
        boolean z26 = z7;
        int i28 = i20;
        boolean z27 = z17;
        int i29 = i14;
        boolean z28 = z15;
        int i30 = i11;
        int i31 = i19;
        boolean z29 = z6;
        int i32 = i12;
        int i33 = (i22 & 32) != 0 ? 0 : i4;
        i26 = (i22 & 64) != 0 ? 0 : i26;
        i25 = (i22 & 512) != 0 ? 0 : i25;
        i24 = (i22 & 1024) != 0 ? 0 : i24;
        i30 = (i22 & 8192) != 0 ? 0 : i30;
        i32 = (i22 & 16384) != 0 ? 0 : i32;
        i29 = (65536 & i22) != 0 ? R.color.__res_0x7f061c3a : i29;
        z25 = (131072 & i22) != 0 ? false : z25;
        i31 = (16777216 & i22) != 0 ? i : i31;
        z29 = (33554432 & i22) != 0 ? true : z29;
        z26 = (67108864 & i22) != 0 ? false : z26;
        z8 = (134217728 & i22) != 0 ? false : z8;
        i28 = (268435456 & i22) != 0 ? 0 : i28;
        i27 = (536870912 & i22) != 0 ? 0 : i27;
        z24 = (1073741824 & i22) != 0 ? false : z24;
        z23 = (i22 & Integer.MIN_VALUE) != 0 ? false : z23;
        z21 = (i23 & 1) != 0 ? false : z21;
        z20 = (i23 & 2) != 0 ? false : z20;
        z19 = (i23 & 4) != 0 ? false : z19;
        z18 = (i23 & 8) != 0 ? false : z18;
        z28 = (i23 & 16) != 0 ? false : z28;
        z22 = (i23 & 32) != 0 ? false : z22;
        num2 = (i23 & 64) != 0 ? null : num2;
        z27 = (i23 & 128) != 0 ? false : z27;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i33;
        this.f = i26;
        this.g = i6;
        this.h = z2;
        this.i = i25;
        this.j = i24;
        this.k = i9;
        this.l = i10;
        this.f3793m = i30;
        this.n = i32;
        this.o = i29;
        this.p = z25;
        this.q = z4;
        this.r = z5;
        this.s = i15;
        this.f3794t = i16;
        this.u = i17;
        this.v = i18;
        this.w = i31;
        this.x = z29;
        this.y = z26;
        this.z = i28;
        this.A = i27;
        this.B = z24;
        this.C = z23;
        this.D = z21;
        this.E = z20;
        this.F = z19;
        this.G = z18;
        this.H = z28;
        this.I = z22;
        this.f3791J = num2;
        this.K = z27;
        ColorStateList colorStateList = getResources().getColorStateList(i13);
        Intrinsics.checkNotNullExpressionValue(colorStateList, "getColorStateList(...)");
        this.T = colorStateList;
        this.V = getImgWidth();
        this.W = getImgHeight();
        if (!z8) {
            LIZJ(context);
        }
    }
}
