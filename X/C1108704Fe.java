package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04Fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1108704Fe extends FrameLayout {
    public static final int l;

    /* renamed from: m, reason: collision with root package name */
    public static final float f1159m;
    public static final int n;
    public static final int o;
    public static final int p;
    public static final int q;
    public static final int r;
    public static final float s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f1160t;
    public static final int u;
    public static final int v;
    public static final int w;
    public final SmartImageView a;
    public final DmtTextView b;
    public final DmtTextView c;
    public final ImageView d;
    public final int e;
    public final float f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    public final ImageView getEditIcon() {
        return this.d;
    }

    public final SmartImageView getIcon() {
        return this.a;
    }

    public final float getIconRadius() {
        return this.f;
    }

    public final int getIconSize() {
        return this.e;
    }

    public final int getMargin() {
        return this.g;
    }

    public final DmtTextView getSubTitle() {
        return this.c;
    }

    public final int getSubtitleMaxWidth() {
        return this.k;
    }

    public final int getSubtitleTextSize() {
        return this.i;
    }

    public final DmtTextView getTitle() {
        return this.b;
    }

    public final int getTitleMaxWidth() {
        return this.j;
    }

    public final int getTitleTextSize() {
        return this.h;
    }

    static {
        ProfileLargeFontModeUtil.LIZ.getClass();
        l = ProfileLargeFontModeUtil.LJIIZILJ(40);
        f1159m = ProfileLargeFontModeUtil.LJIJ();
        n = UnitUtils.dp2px(10.0d);
        o = ProfileLargeFontModeUtil.LJIIZILJ(14);
        p = ProfileLargeFontModeUtil.LJIIZILJ(12);
        ProfileLargeFontModeUtil.LJIIZILJ(100);
        ProfileLargeFontModeUtil.LJIIZILJ(115);
        q = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 5.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        s = TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        f1160t = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        u = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        v = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 67, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        w = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 77, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.cardmanage.ServiceCardView", "com_ss_android_ugc_aweme_profile_cardentry_cardmanage_ServiceCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1108704Fe(Context context, boolean z, int i, int i2) {
        super(context);
        z = (i2 & 2) != 0 ? false : z;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(context, "context");
        setClipChildren(false);
        if (!z) {
            this.e = l;
            this.f = f1159m;
            this.g = n;
            this.h = o;
            this.i = p;
            this.j = C10RI.LJIIIIZZ(i);
            this.k = C10RI.LJIIIIZZ(i);
        } else {
            this.e = q;
            this.f = s;
            this.g = r;
            this.h = f1160t;
            this.i = u;
            this.j = v;
            this.k = w;
        }
        SmartImageView smartImageView = new SmartImageView(context);
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(this.f);
        smartImageView.getHierarchy().setRoundingParams(roundingParams);
        int i3 = this.e;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i3);
        layoutParams.gravity = 16;
        addView(smartImageView, layoutParams);
        this.a = smartImageView;
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setId(R.id.uv__res_0x7f0a8900);
        SceneContextHookUtil.setViewInvokePoint(dmtTextView, "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.ServiceCardView.<init>()");
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        dmtTextView.setAlpha(0.9f);
        dmtTextView.setMaxLines(1);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setTextSize(0, this.h);
        dmtTextView.setTypeface(Typeface.DEFAULT, 1);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(this.e + this.g, 0, 0, 0);
        layoutParams2.gravity = 48;
        dmtTextView.setMaxWidth(this.j);
        addView(dmtTextView, layoutParams2);
        this.b = dmtTextView;
        DmtTextView dmtTextView2 = new DmtTextView(context);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        dmtTextView2.setMaxLines(1);
        dmtTextView2.setEllipsize(TextUtils.TruncateAt.END);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(this.e + this.g, 0, 0, 0);
        layoutParams3.gravity = 80;
        dmtTextView2.setMaxWidth(this.k);
        dmtTextView2.setTextSize(0, this.i);
        addView(dmtTextView2, layoutParams3);
        this.c = dmtTextView2;
        ImageView imageView = new ImageView(context);
        ProfileLargeFontModeUtil.LIZ.getClass();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(ProfileLargeFontModeUtil.LJIIZILJ(20), ProfileLargeFontModeUtil.LJIIZILJ(20));
        layoutParams4.gravity = 48;
        layoutParams4.topMargin = ProfileLargeFontModeUtil.LJIIZILJ(-10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams4);
        ViewExtensionsKt.makeGone(imageView);
        addView(imageView);
        this.d = imageView;
    }
}
