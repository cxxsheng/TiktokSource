package X;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.service.experiment.ImRedPointSizeOpt;
import defpackage.v2;

/* renamed from: X.0XN4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XN4 extends DmtTextView {
    public boolean a;

    public int getBadgeGravity() {
        return ((FrameLayout.LayoutParams) getLayoutParams()).gravity;
    }

    public int[] getBadgeMargin() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        return new int[]{layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin};
    }

    public Integer getBadgeCount() {
        if (getText() == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(getText().toString()));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.bad1", "gbadcou", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return null;
        }
    }

    public void setBadgeGravity(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.gravity = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    public void setHideOnNull(boolean z) {
        this.a = z;
        setText(getText());
    }

    public void setBadgeEmpty(int i) {
        if (i <= 0) {
            setText((CharSequence) null);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(LJIL(8.0f), LJIL(8.0f)));
            setText(" ");
        }
    }

    public final int LJIL(float f) {
        if (IMMessageTabBigFontOpt.LIZ()) {
            return (int) ((f * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
        }
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.bad1", "com_ss_android_ugc_aweme_socialnotice_view_diyview_BadgeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setBadgeMargin(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        float f = i;
        layoutParams.leftMargin = LJIL(f);
        layoutParams.topMargin = LJIL(f);
        layoutParams.rightMargin = LJIL(f);
        layoutParams.bottomMargin = LJIL(f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    public void setTargetView(View view) {
        if (getParent() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) getParent(), this);
        }
        if (view == null) {
            return;
        }
        if (view.getParent() instanceof FrameLayout) {
            ((ViewGroup) view.getParent()).addView(this);
            return;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            FrameLayout frameLayout = new FrameLayout(getContext());
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
            viewGroup.addView(frameLayout, iIndexOfChild, layoutParams);
            frameLayout.addView(view);
            frameLayout.addView(this);
            return;
        }
        view.getParent();
    }

    public void setBadgeCount(int i) {
        String strValueOf;
        if (i < 0) {
            strValueOf = " ";
        } else if (i > 99) {
            strValueOf = "99+";
        } else if (i > 0) {
            strValueOf = String.valueOf(i);
        } else {
            strValueOf = null;
        }
        float fLIZIZ = ImRedPointSizeOpt.LIZ().LIZIZ();
        if (!TextUtils.isEmpty(strValueOf)) {
            if (strValueOf.length() == 1) {
                if (" ".equals(strValueOf)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(LJIL(6.0f), LJIL(6.0f)));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(LJIL(fLIZIZ), LJIL(fLIZIZ)));
                }
            } else if (strValueOf.length() == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(LJIL(24.5f), LJIL(fLIZIZ)));
            } else if (strValueOf.length() == 3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(LJIL(31.0f), LJIL(fLIZIZ)));
            }
        }
        setText(strValueOf);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.a && (charSequence == null || charSequence.toString().equalsIgnoreCase("0"))) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
        super.setText(charSequence, bufferType);
    }

    public final void LJJ(int i, int i2) {
        float fLJIL = LJIL(i);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fLJIL, fLJIL, fLJIL, fLJIL, fLJIL, fLJIL, fLJIL, fLJIL}, null, null));
        shapeDrawable.getPaint().setColor(i2);
        setBackground(shapeDrawable);
    }

    public C0XN4(Context context, int i) {
        int i2;
        super(context, null, R.attr.textViewStyle);
        this.a = true;
        if (!(getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-2, -2, 53));
        }
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), com.ss.android.ugc.aweme.R.color.BGPrimary));
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(1, ImRedPointSizeOpt.LIZ().LIZ());
        if (ImRedPointSizeOpt.LIZ().LIZIZ() == 20) {
            i2 = 16;
        } else {
            i2 = 9;
        }
        LJJ(i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f0600fd));
        setGravity(17);
        setHideOnNull(true);
        setBadgeCount(0);
    }
}
