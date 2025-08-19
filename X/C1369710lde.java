package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369710lde extends LinearLayout {
    public final SimpleDraweeView a;
    public final TextView b;
    public final Lazy c;
    public int d;
    public int e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1369710lde(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getSelectColor() {
        return this.d;
    }

    public final TextView getTextView() {
        return this.b;
    }

    public final int getUnSelectColor() {
        return this.e;
    }

    private final View getDotView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final int getIconHeight() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return (int) UIUtils.dip2Px(context, 24.0f);
    }

    public final void LIZIZ() {
        int i;
        if (this.h) {
            i = this.d;
        } else {
            i = this.e;
        }
        this.b.setTextColor(i);
        this.a.setImageAlpha(Color.alpha(i));
    }

    public final void LIZLLL() {
        if (this.i) {
            if (this.h) {
                C0X0R.LIZJ(this.b);
                this.b.setTypeface(Typeface.defaultFromStyle(1));
                return;
            } else {
                this.b.setTypeface(Typeface.defaultFromStyle(0));
                return;
            }
        }
        C0X0R.LIZJ(this.b);
    }

    public final void setTextIncludeFontPadding(boolean z) {
        this.b.setIncludeFontPadding(z);
    }

    public final void LIZ(boolean z) {
        int i;
        View dotView = getDotView();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        dotView.setVisibility(i);
    }

    public final void setImage(int i) {
        setImageVisibility(true);
        this.a.setImageResource(i);
    }

    public final void setImageVisibility(boolean z) {
        int i;
        SimpleDraweeView simpleDraweeView = this.a;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        simpleDraweeView.setVisibility(i);
    }

    public final void setOnlyBoldOnSelection(boolean z) {
        if (z == this.i) {
            return;
        }
        this.i = z;
        LIZLLL();
    }

    public final void setSelectColor(int i) {
        if (this.d == i) {
            return;
        }
        this.d = i;
        if (this.h) {
            LIZIZ();
        }
    }

    public final void setTextVisibility(boolean z) {
        int i;
        TextView textView = this.b;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public final void setUnSelectColor(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        if (!this.h) {
            LIZIZ();
        }
    }

    public final void setDotColor(int i) {
        View dotView = getDotView();
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZLLL(1);
        c0qz3.LIZIZ(i);
        c0qz3.LJ(i, 0);
        dotView.setBackground(c0qz3.LIZ());
    }

    public final void setImage(Drawable drawable) {
        setImageVisibility(true);
        this.a.setImageDrawable(drawable);
    }

    public final void setText(String str) {
        if (!TextUtils.isEmpty(str)) {
            setTextVisibility(true);
            this.b.setText(str);
        } else {
            setTextVisibility(false);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.StyleTabItemView", "com_ss_android_ugc_tools_view_style_StyleTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setImage(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        setImageVisibility(true);
        AVFrescoHelper.bindImage(this.a, url);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        float f;
        super.setSelected(z);
        this.h = z;
        LIZIZ();
        if (this.h) {
            f = this.f;
        } else {
            f = this.g;
        }
        if (this.b.getTextSize() != f) {
            this.b.setTextSize(f);
        }
        LIZLLL();
    }

    public final void setText(int i) throws Resources.NotFoundException {
        String string = getContext().getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setText(string);
    }

    public final void LJ(ImageInfo imageInfo) {
        if (imageInfo != null && (this.a.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int iconHeight = getIconHeight();
            marginLayoutParams.height = iconHeight;
            marginLayoutParams.width = (int) (imageInfo.getWidth() * (iconHeight / imageInfo.getHeight()));
            this.a.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
        }
    }

    public final void setImage(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        setImageVisibility(true);
        AVFrescoHelper.bindImage(this.a, urlModel, Bitmap.Config.ARGB_8888, true, (ControllerListener<ImageInfo>) new BaseControllerListener<ImageInfo>() { // from class: X.0ldi
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String str, Object obj) {
                this.LIZ.LJ((ImageInfo) obj);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                this.LIZ.LJ((ImageInfo) obj);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1369710lde(Context context, int i) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(context, this, 137));
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c27);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c28);
        this.f = 15.0f;
        this.g = 15.0f;
        this.i = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d374e, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2a5_res_0x7f0ab836);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2a__res_0x7f0ab83b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = textView;
        textView.setTextSize(15.0f);
        LIZIZ();
        LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-2, -1));
        C05U6.LIZ(textView);
    }

    public final void LIZJ(int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.height = i2;
            marginLayoutParams.width = i;
            marginLayoutParams.setMarginEnd(i3);
            this.a.setAspectRatio(i / i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
        }
    }
}
