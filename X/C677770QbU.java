package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677770QbU extends LinearLayout {
    public static final /* synthetic */ int e = 0;
    public Map<Integer, View> a;
    public StyleTextView b;
    public SimpleDraweeView c;
    public FrameLayout d;

    public final SimpleDraweeView getImageView() {
        SimpleDraweeView simpleDraweeView = this.c;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolIv");
            return null;
        }
        return simpleDraweeView;
    }

    public final FrameLayout getItemIconContainer() {
        FrameLayout frameLayout = this.d;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolIvContainer");
            return null;
        }
        return frameLayout;
    }

    public final StyleTextView getTextView() {
        StyleTextView styleTextView = this.b;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolTv");
            return null;
        }
        return styleTextView;
    }

    public final void LIZ() {
        StyleTextView styleTextView = this.b;
        SimpleDraweeView simpleDraweeView = null;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolTv");
            styleTextView = null;
        }
        styleTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061781));
        SimpleDraweeView simpleDraweeView2 = this.c;
        if (simpleDraweeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolIv");
        } else {
            simpleDraweeView = simpleDraweeView2;
        }
        simpleDraweeView.setAlpha(1.0f);
    }

    public final void setContentDescription(int i) {
        StyleTextView styleTextView = this.b;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolTv");
            styleTextView = null;
        }
        styleTextView.setContentDescription(getContext().getString(i));
    }

    public final void setIcon(Drawable icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        SimpleDraweeView simpleDraweeView = this.c;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolIv");
            simpleDraweeView = null;
        }
        simpleDraweeView.setImageDrawable(icon);
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        StyleTextView styleTextView = this.b;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolTv");
            styleTextView = null;
        }
        styleTextView.setText(text);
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.EditToolBarItem", "com_ss_android_ugc_aweme_shortvideo_edit_EditToolBarItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIcon(int i) {
        SimpleDraweeView simpleDraweeView = this.c;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolIv");
            simpleDraweeView = null;
        }
        simpleDraweeView.setImageDrawable(getResources().getDrawable(i));
    }

    public final void setText(int i) {
        StyleTextView styleTextView = this.b;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolTv");
            styleTextView = null;
        }
        styleTextView.setText(getContext().getString(i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C677770QbU(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d446a, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cpz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cpx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cpy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
