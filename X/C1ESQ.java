package X;

import Y.ACListenerS41S0100000_3;
import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1ESQ, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1ESQ<V extends View> extends C1ESN<View> {
    public int backgroundColor;
    public TextView cancelButton;
    public CharSequence cancelText;
    public int cancelTextColor;
    public int cancelTextSize;
    public boolean cancelVisible;
    public View centerView;
    public int contentLeftAndRightPadding;
    public int contentTopAndBottomPadding;
    public OnCancelListener d;
    public View footerView;
    public View headerView;
    public float leftDownBorderRadius;
    public float leftTopBorderRadius;
    public int pressedTextColor;
    public float rightDownBorderRadius;
    public float rightTopBorderRadius;
    public TextView submitButton;
    public CharSequence submitText;
    public int submitTextColor;
    public int submitTextSize;
    public CharSequence titleText;
    public int titleTextColor;
    public int titleTextSize;
    public Typeface titleType;
    public View titleView;
    public int topBackgroundColor;
    public int topHeight;
    public int topLineColor;
    public int topLineHeightPixels;
    public boolean topLineVisible;
    public int topPadding;

    public abstract V makeCenterView();

    public void onSubmit() {
    }

    public View makeFooterView() {
        View view = this.footerView;
        if (view != null) {
            return view;
        }
        return null;
    }

    public void onCancel() {
        OnCancelListener onCancelListener = this.d;
        if (onCancelListener != null) {
            onCancelListener.onCancel();
        }
    }

    public TextView getCancelButton() {
        TextView textView = this.cancelButton;
        if (textView != null) {
            return textView;
        }
        throw new NullPointerException("please call show at first");
    }

    public TextView getSubmitButton() {
        TextView textView = this.submitButton;
        if (textView != null) {
            return textView;
        }
        throw new NullPointerException("please call show at first");
    }

    public View getTitleView() {
        View view = this.titleView;
        if (view != null) {
            return view;
        }
        throw new NullPointerException("please call show at first");
    }

    @Override // X.C1ESN
    public final View makeContentView() {
        int iDip2Px;
        int iDip2Px2;
        LinearLayout linearLayout = new LinearLayout(this.activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(this.backgroundColor);
        float f = this.leftTopBorderRadius;
        float f2 = this.rightTopBorderRadius;
        float f3 = this.rightDownBorderRadius;
        float f4 = this.leftDownBorderRadius;
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, 0, 0, 0);
        linearLayout.setClipToPadding(false);
        View viewMakeHeaderView = makeHeaderView();
        if (viewMakeHeaderView != null) {
            linearLayout.addView(viewMakeHeaderView);
        }
        if (this.topLineVisible) {
            View view = new View(this.activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, this.topLineHeightPixels));
            view.setBackgroundColor(this.topLineColor);
            linearLayout.addView(view);
        }
        if (this.centerView == null) {
            this.centerView = makeCenterView();
        }
        int i = this.contentLeftAndRightPadding;
        if (i > 0) {
            iDip2Px = (int) UIUtils.dip2Px(this.activity, i);
        } else {
            iDip2Px = 0;
        }
        int i2 = this.contentTopAndBottomPadding;
        if (i2 > 0) {
            iDip2Px2 = (int) UIUtils.dip2Px(this.activity, i2);
        } else {
            iDip2Px2 = 0;
        }
        this.centerView.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
        ViewGroup viewGroup = (ViewGroup) this.centerView.getParent();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.centerView);
        }
        linearLayout.addView(this.centerView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        View viewMakeFooterView = makeFooterView();
        if (viewMakeFooterView != null) {
            linearLayout.addView(viewMakeFooterView);
        }
        return linearLayout;
    }

    public View makeHeaderView() {
        View view = this.headerView;
        if (view != null) {
            return view;
        }
        RelativeLayout relativeLayout = new RelativeLayout(this.activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RelativeLayout.LayoutParams(-1, (int) UIUtils.dip2Px(this.activity, this.topHeight)));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(this.topBackgroundColor);
        int i = 8;
        float f = this.leftTopBorderRadius;
        float f2 = this.rightTopBorderRadius;
        float f3 = this.rightDownBorderRadius;
        float f4 = this.leftDownBorderRadius;
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
        relativeLayout.setBackground(gradientDrawable);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(this.activity);
        this.cancelButton = textView;
        if (this.cancelVisible) {
            i = 0;
        }
        textView.setVisibility(i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(15, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.cancelButton, layoutParams);
        this.cancelButton.setBackgroundColor(0);
        this.cancelButton.setGravity(17);
        int iDip2Px = (int) UIUtils.dip2Px(this.activity, this.topPadding);
        this.cancelButton.setPadding(iDip2Px, 0, iDip2Px, 0);
        if (!TextUtils.isEmpty(this.cancelText)) {
            this.cancelButton.setText(this.cancelText);
        }
        this.cancelButton.setTextColor(UIUtils.toColorStateList(this.cancelTextColor, this.pressedTextColor));
        int i2 = this.cancelTextSize;
        if (i2 != 0) {
            this.cancelButton.setTextSize(i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.cancelButton, new ACListenerS41S0100000_3(this, 264));
        relativeLayout.addView(this.cancelButton);
        if (this.titleView == null) {
            TextView textView2 = new TextView(this.activity);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            int iDip2Px2 = (int) UIUtils.dip2Px(this.activity, this.topPadding);
            layoutParams2.leftMargin = iDip2Px2;
            layoutParams2.rightMargin = iDip2Px2;
            layoutParams2.addRule(14, -1);
            layoutParams2.addRule(15, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
            textView2.setGravity(17);
            if (!TextUtils.isEmpty(this.titleText)) {
                textView2.setText(this.titleText);
            }
            textView2.setTextColor(this.titleTextColor);
            textView2.setTypeface(this.titleType);
            int i3 = this.titleTextSize;
            if (i3 != 0) {
                textView2.setTextSize(i3);
            }
            this.titleView = textView2;
        }
        relativeLayout.addView(this.titleView);
        this.submitButton = new TextView(this.activity);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams3.addRule(11, -1);
        layoutParams3.addRule(15, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.submitButton, layoutParams3);
        this.submitButton.setBackgroundColor(0);
        this.submitButton.setGravity(17);
        this.submitButton.setPadding(iDip2Px, 0, iDip2Px, 0);
        if (!TextUtils.isEmpty(this.submitText)) {
            this.submitButton.setText(this.submitText);
        }
        this.submitButton.setTextColor(UIUtils.toColorStateList(this.submitTextColor, this.pressedTextColor));
        int i4 = this.submitTextSize;
        if (i4 != 0) {
            this.submitButton.setTextSize(i4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.submitButton, new ACListenerS41S0100000_3(this, 265));
        relativeLayout.addView(this.submitButton);
        return relativeLayout;
    }

    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
    }

    public void setCancelTextSize(int i) {
        this.cancelTextSize = i;
    }

    public void setFooterView(View view) {
        this.footerView = view;
    }

    public void setHeaderView(View view) {
        this.headerView = view;
    }

    public void setOnCancelListener(OnCancelListener onCancelListener) {
        this.d = onCancelListener;
    }

    public void setPressedTextColor(int i) {
        this.pressedTextColor = i;
    }

    public void setSubmitTextSize(int i) {
        this.submitTextSize = i;
    }

    public void setTitleTextSize(int i) {
        this.titleTextSize = i;
    }

    public void setTitleTypeface(Typeface typeface) {
        this.titleType = typeface;
    }

    public void setTitleView(View view) {
        this.titleView = view;
    }

    public void setTopBackgroundColor(int i) {
        this.topBackgroundColor = i;
    }

    public void setTopHeight(int i) {
        this.topHeight = i;
    }

    public void setTopLineColor(int i) {
        this.topLineColor = i;
    }

    public void setTopLineHeight(int i) {
        this.topLineHeightPixels = i;
    }

    public void setTopLineVisible(boolean z) {
        this.topLineVisible = z;
    }

    public void setTopPadding(int i) {
        this.topPadding = i;
    }

    public void setCancelText(int i) {
        setCancelText(this.activity.getString(i));
    }

    public void setCancelTextColor(int i) {
        TextView textView = this.cancelButton;
        if (textView != null) {
            textView.setTextColor(i);
        } else {
            this.cancelTextColor = i;
        }
    }

    public void setLeftDownBorderRadius(float f) {
        this.leftDownBorderRadius = Math.max(UIUtils.dip2Px(this.activity, f), 0.0f);
    }

    public void setLeftTopBorderRadius(float f) {
        this.leftTopBorderRadius = Math.max(UIUtils.dip2Px(this.activity, f), 0.0f);
    }

    public void setRightDownBorderRadius(float f) {
        this.rightDownBorderRadius = Math.max(UIUtils.dip2Px(this.activity, f), 0.0f);
    }

    public void setRightTopBorderRadius(float f) {
        this.rightTopBorderRadius = Math.max(UIUtils.dip2Px(this.activity, f), 0.0f);
    }

    public void setSubmitText(int i) {
        setSubmitText(this.activity.getString(i));
    }

    public void setSubmitTextColor(int i) {
        TextView textView = this.submitButton;
        if (textView != null) {
            textView.setTextColor(i);
        } else {
            this.submitTextColor = i;
        }
    }

    public void setTitleText(int i) {
        setTitleText(this.activity.getString(i));
    }

    public void setCancelText(CharSequence charSequence) {
        TextView textView = this.cancelButton;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.cancelText = charSequence;
        }
    }

    public void setCancelVisible(boolean z) {
        int i;
        TextView textView = this.cancelButton;
        if (textView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            return;
        }
        this.cancelVisible = z;
    }

    public void setSubmitText(CharSequence charSequence) {
        TextView textView = this.submitButton;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.submitText = charSequence;
        }
    }

    public void setTitleText(CharSequence charSequence) {
        View view = this.titleView;
        if (view != null && (view instanceof TextView)) {
            ((TextView) view).setText(charSequence);
        } else {
            this.titleText = charSequence;
        }
    }

    public void setTitleTextColor(int i) {
        View view = this.titleView;
        if (view != null && (view instanceof TextView)) {
            ((TextView) view).setTextColor(i);
        } else {
            this.titleTextColor = i;
        }
    }

    public C1ESQ(Activity activity) {
        super(activity);
        this.topLineVisible = true;
        this.topLineColor = -1513240;
        this.topLineHeightPixels = 1;
        this.topBackgroundColor = -1;
        this.topHeight = 40;
        this.topPadding = 15;
        this.cancelVisible = true;
        this.cancelText = "";
        this.submitText = "";
        this.titleText = "";
        this.cancelTextColor = -13987625;
        this.submitTextColor = -13987625;
        this.titleTextColor = -15329245;
        this.pressedTextColor = -13987625;
        this.cancelTextSize = 17;
        this.submitTextSize = 17;
        this.titleTextSize = 17;
        this.backgroundColor = -1;
        this.titleType = Typeface.DEFAULT;
        this.cancelText = activity.getString(R.string.__res_0x7f110c7e);
        this.submitText = activity.getString(R.string.__res_0x7f110c77);
    }

    public void setContentPadding(int i, int i2) {
        this.contentLeftAndRightPadding = i;
        this.contentTopAndBottomPadding = i2;
    }
}
