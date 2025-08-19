package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wlr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837080Wlr extends LinearLayout {
    public static final C837090Wls c = new C837090Wls();
    public AppCompatTextView a;
    public SimpleDraweeView b;

    public final SimpleDraweeView getImageView() {
        SimpleDraweeView simpleDraweeView = this.b;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivItem");
            return null;
        }
        return simpleDraweeView;
    }

    public final void setContentDescription(int i) {
        AppCompatTextView appCompatTextView = this.a;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvItem");
            appCompatTextView = null;
        }
        appCompatTextView.setContentDescription(getContext().getString(i));
    }

    public final void setIcon(Drawable icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        SimpleDraweeView simpleDraweeView = this.b;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivItem");
            simpleDraweeView = null;
        }
        simpleDraweeView.setImageDrawable(icon);
    }

    public final void setSubView(View view) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        addView(view, 0);
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        AppCompatTextView appCompatTextView = this.a;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvItem");
            appCompatTextView = null;
        }
        appCompatTextView.setText(text);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIcon(int i) {
        SimpleDraweeView simpleDraweeView = this.b;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivItem");
            simpleDraweeView = null;
        }
        simpleDraweeView.setImageDrawable(getResources().getDrawable(i));
    }

    public final void setText(int i) {
        AppCompatTextView appCompatTextView = this.a;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvItem");
            appCompatTextView = null;
        }
        appCompatTextView.setText(getContext().getString(i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C837080Wlr(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C1828640xZr c1828640xZr = XrPageZoomLargeExp.LIZ;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        LayoutInflater.from(XrPageZoomLargeExp.LIZIZ(context2)).inflate(R.layout.__res_0x7f0d4523, this);
        setGravity(8388613);
        setOrientation(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1jw_res_0x7f0ab34c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mhb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        setPadding(0, 0, 0, (int) UIUtils.dip2Px(getContext(), 12.0f));
    }
}
