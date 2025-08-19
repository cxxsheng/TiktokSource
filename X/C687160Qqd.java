package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Triple;

/* renamed from: X.0Qqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687160Qqd extends ConstraintLayout {
    public TextView a;
    public TextView b;
    public FrameLayout c;
    public FrameLayout d;
    public FrameLayout e;
    public View f;
    public boolean g;

    public C687160Qqd() {
        throw null;
    }

    public static int getLayoutResId() {
        return R.layout.__res_0x7f0d3772;
    }

    public View getCoverView() {
        return null;
    }

    public TextView getTextView() {
        return this.a;
    }

    public CharSequence getTagText() {
        return this.b.getText();
    }

    public final void D1() {
        TextView textView = this.a;
        textView.setPadding(textView.getTotalPaddingLeft(), this.a.getTotalPaddingTop(), this.a.getTotalPaddingLeft(), this.a.getTotalPaddingBottom());
        this.b.setVisibility(8);
    }

    public Triple<Integer, Integer, Integer> getTopRightViewLocation() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.e, iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, iArr2);
        return new Triple<>(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(iArr2[1]));
    }

    public void setTabTextSize(int i) {
        this.a.setTextSize(2, i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.setText(str);
    }

    public void setUseNormalFontStyle(boolean z) {
        this.g = z;
        if (z) {
            this.a.setTypeface(null, 0);
        }
    }

    public final void E1(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, view);
        this.c.setVisibility(8);
        TextView textView = this.a;
        textView.setPadding(textView.getTotalPaddingLeft(), this.a.getTotalPaddingTop(), this.a.getTotalPaddingRight(), this.a.getTotalPaddingBottom());
    }

    public final void L1(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b.setVisibility(0);
        this.b.setText(str);
        TextView textView = this.a;
        textView.setPadding(textView.getTotalPaddingLeft(), this.a.getTotalPaddingTop(), (int) UIUtils.dip2Px(getContext(), 28.0f), this.a.getTotalPaddingBottom());
    }

    public final void P1(View view) {
        this.c.addView(view);
        this.c.setVisibility(0);
        TextView textView = this.a;
        textView.setPadding(textView.getWidth() / 2, this.a.getTotalPaddingTop(), this.a.getTotalPaddingRight(), this.a.getTotalPaddingBottom());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.TabItemView", "com_ss_android_ugc_aweme_shortvideo_widget_TabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void H1(C687700QrV c687700QrV) throws Throwable {
        View viewLIZJ;
        int layoutResId = getLayoutResId();
        if (c687700QrV == null) {
            viewLIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), layoutResId, this, true);
        } else {
            viewLIZJ = c687700QrV.LIZJ(layoutResId, (Activity) getContext());
            addView(viewLIZJ);
        }
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._2a__res_0x7f0ab83b);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.zuw);
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.i8r);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.i8u);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.i8a);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.jej);
        ViewCompat.setAccessibilityDelegate(this.a, new C0RIW(this));
    }

    public C687160Qqd(Context context, int i) throws Throwable {
        super(context, null, 0);
        H1(null);
    }

    public C687160Qqd(C687700QrV c687700QrV, Context context) throws Throwable {
        super(context, null, 0);
        H1(c687700QrV);
    }

    public final void I1(int i, int i2, int i3, int i4) {
        int paddingRight;
        int paddingLeft;
        int paddingTop;
        int paddingBottom;
        if (i3 != -1) {
            paddingRight = (int) UIUtils.dip2Px(getContext(), i3);
        } else {
            paddingRight = this.a.getPaddingRight();
        }
        TextView textView = this.a;
        if (i != -1) {
            paddingLeft = (int) UIUtils.dip2Px(getContext(), i);
        } else {
            paddingLeft = textView.getPaddingLeft();
        }
        if (i2 != -1) {
            paddingTop = (int) UIUtils.dip2Px(getContext(), i2);
        } else {
            paddingTop = this.a.getPaddingTop();
        }
        if (i4 != -1) {
            paddingBottom = (int) UIUtils.dip2Px(getContext(), i4);
        } else {
            paddingBottom = this.a.getPaddingBottom();
        }
        textView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }
}
