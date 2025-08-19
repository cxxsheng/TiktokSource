package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424940Gef extends LinearLayout {
    public SimpleDraweeView a;
    public StyleTextView b;
    public LinearLayout c;

    public final SimpleDraweeView getIconImgView() {
        SimpleDraweeView simpleDraweeView = this.a;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImgView");
            return null;
        }
        return simpleDraweeView;
    }

    public final LinearLayout getParentLayout() {
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
            return null;
        }
        return linearLayout;
    }

    public final void setImageAlpha(float f) {
        SimpleDraweeView simpleDraweeView = this.a;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImgView");
            simpleDraweeView = null;
        }
        simpleDraweeView.setAlpha(f);
    }

    public final void setImageResId(int i) {
        SimpleDraweeView simpleDraweeView = this.a;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImgView");
            simpleDraweeView = null;
        }
        simpleDraweeView.setImageResource(i);
    }

    public final void setParentBackground(Drawable drawable) {
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
            linearLayout = null;
        }
        linearLayout.setBackground(drawable);
    }

    public final void setTextColor(int i) {
        StyleTextView styleTextView = this.b;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            styleTextView = null;
        }
        styleTextView.setTextColor(i);
    }

    public final void setTextVisibility(int i) {
        StyleTextView styleTextView = this.b;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            styleTextView = null;
        }
        styleTextView.setVisibility(i);
    }

    public final void setImageUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            SimpleDraweeView simpleDraweeView = this.a;
            if (simpleDraweeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconImgView");
                simpleDraweeView = null;
            }
            AVFrescoHelper.bindImage(simpleDraweeView, str);
        }
    }

    public final void setText(String str) {
        if (!TextUtils.isEmpty(str)) {
            StyleTextView styleTextView = this.b;
            if (styleTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                styleTextView = null;
            }
            styleTextView.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cat.InfoStickerTabItemView", "com_ss_android_ugc_aweme_infoSticker_category_InfoStickerTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C424940Gef(FragmentActivity context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1e10, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.luq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lup);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.a = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lur);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
