package X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.1CUJ, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CUJ extends LinearLayout {
    public DuxTabLayout.Tab a;
    public TextView b;
    public ImageView c;
    public View d;
    public TextView e;
    public ImageView f;
    public int g;
    public final /* synthetic */ DuxTabLayout h;

    public DuxTabLayout.Tab getTab() {
        return this.a;
    }

    public TextView getTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.a != null) {
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            InterfaceC1229990i0I interfaceC1229990i0I = this.h.H;
            if (interfaceC1229990i0I != null) {
                interfaceC1229990i0I.LIZ(this.a);
            } else {
                this.a.LIZ();
            }
            return true;
        }
        return zPerformClick;
    }

    public int getContentWidth() {
        boolean z;
        int left;
        int right;
        TextView textView = this.b;
        boolean z2 = true;
        if (textView != null && textView.getVisibility() == 0) {
            left = this.b.getLeft();
            right = this.b.getRight();
            z = true;
        } else {
            z = false;
            left = 0;
            right = 0;
        }
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0) {
            if (z) {
                left = Math.min(left, this.c.getLeft());
                right = Math.max(right, this.c.getRight());
            } else {
                left = this.c.getLeft();
                right = this.c.getRight();
            }
        } else {
            z2 = z;
        }
        View view = this.d;
        if (view != null && view.getVisibility() == 0) {
            int left2 = this.d.getLeft();
            if (z2) {
                left2 = Math.min(left, left2);
            }
            left = left2;
            int right2 = this.d.getRight();
            if (z2) {
                right2 = Math.max(right, right2);
            }
            right = right2;
        }
        return right - left;
    }

    public final void LIZ() {
        View customView;
        DuxTabLayout.Tab tab = this.a;
        if (tab != null && (customView = tab.getCustomView()) != null) {
            ViewParent parent = customView.getParent();
            if (parent != this) {
                if (parent != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, customView);
                }
                addView(customView);
            }
            this.d = customView;
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.c.setImageDrawable(null);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.text1);
            this.e = textView2;
            if (textView2 != null) {
                this.g = TextViewCompat.getMaxLines(textView2);
            }
            this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.icon);
        } else {
            View view = this.d;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
                this.d = null;
            }
            this.e = null;
            this.f = null;
        }
        boolean z = false;
        if (this.d == null) {
            if (this.c == null) {
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0aeb, this, false);
                addView(imageView2, 0);
                this.c = imageView2;
            }
            if (this.b == null) {
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0aec, this, false);
                addView(textView3);
                this.b = textView3;
                this.g = TextViewCompat.getMaxLines(textView3);
            }
            TextViewCompat.setTextAppearance(this.b, this.h.i);
            ColorStateList colorStateList = this.h.j;
            if (colorStateList != null) {
                this.b.setTextColor(colorStateList);
            }
            LIZIZ(this.b, this.c);
        } else {
            TextView textView4 = this.e;
            if (textView4 != null || this.f != null) {
                LIZIZ(textView4, this.f);
            }
        }
        if (tab != null && tab.isSelected()) {
            z = true;
        }
        setSelected(z);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ActionBar.Tab.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ActionBar.Tab.class.getName());
    }

    public void setTab(DuxTabLayout.Tab tab) {
        if (tab != this.a) {
            this.a = tab;
            LIZ();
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
                CatcherTrace.reportThrowable(e, "c.b.du.tab3.DuxTabLayout$TabView", "com_bytedance_dux_tabs_DuxTabLayout$TabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        TextView textView = this.b;
        if (textView != null) {
            textView.setSelected(z);
            if (z) {
                this.b.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                this.b.setTypeface(Typeface.DEFAULT);
            }
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.d;
        if (view != null) {
            view.setSelected(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CUJ(DuxTabLayout duxTabLayout, Context context) {
        super(context);
        this.h = duxTabLayout;
        this.g = 2;
        int i = duxTabLayout.f7518m;
        if (i != 0) {
            ViewCompat.setBackground(this, AppCompatResources.getDrawable(context, i));
        }
        ViewCompat.setPaddingRelative(this, duxTabLayout.e, duxTabLayout.f, duxTabLayout.g, duxTabLayout.h);
        setGravity(17);
        setOrientation(1);
        setClickable(true);
        ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(getContext(), 1002));
    }

    public final void LIZIZ(TextView textView, ImageView imageView) {
        Drawable drawable;
        CharSequence charSequence;
        CharSequence charSequence2;
        DuxTabLayout.Tab tab = this.a;
        CharSequence charSequence3 = null;
        if (tab != null) {
            drawable = tab.LIZIZ;
            charSequence = tab.LIZJ;
            charSequence2 = tab.LIZLLL;
        } else {
            drawable = null;
            charSequence = null;
            charSequence2 = null;
        }
        int iLJIIIIZZ = 0;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
            imageView.setContentDescription(charSequence2);
        }
        boolean z = !TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (z) {
                textView.setText(charSequence);
                textView.setVisibility(0);
                setVisibility(0);
            } else {
                textView.setVisibility(8);
                textView.setText((CharSequence) null);
            }
            textView.setContentDescription(charSequence2);
        }
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            if (z && imageView.getVisibility() == 0) {
                iLJIIIIZZ = this.h.LJIIIIZZ(8);
            }
            if (iLJIIIIZZ != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iLJIIIIZZ;
                imageView.requestLayout();
            }
        }
        if (!z) {
            charSequence3 = charSequence2;
        }
        TooltipCompat.setTooltipText(this, charSequence3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Layout layout;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int tabMaxWidth = this.h.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i = View.MeasureSpec.makeMeasureSpec(this.h.n, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.b != null) {
            getResources();
            float f = this.h.k;
            int i3 = this.g;
            ImageView imageView = this.c;
            if (imageView != null && imageView.getVisibility() == 0) {
                i3 = 1;
            } else {
                TextView textView = this.b;
                if (textView != null && textView.getLineCount() > 1) {
                    f = this.h.l;
                }
            }
            float textSize = this.b.getTextSize();
            int lineCount = this.b.getLineCount();
            int maxLines = TextViewCompat.getMaxLines(this.b);
            if (f != textSize || (maxLines >= 0 && i3 != maxLines)) {
                if (this.h.f7519t == 1 && f > textSize && lineCount == 1 && ((layout = this.b.getLayout()) == null || layout.getLineWidth(0) * (f / layout.getPaint().getTextSize()) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                    return;
                }
                this.b.setTextSize(0, f);
                this.b.setMaxLines(i3);
                super.onMeasure(i, i2);
            }
        }
    }
}
