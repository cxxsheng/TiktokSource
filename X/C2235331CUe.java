package X;

import android.R;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import defpackage.v2;

/* renamed from: X.1CUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2235331CUe extends LinearLayout {
    public C1374850llw a;
    public View b;
    public final /* synthetic */ TabLayout c;

    public TextView getTextView() {
        return null;
    }

    public View getCustomView() {
        return this.b;
    }

    public C1374850llw getTab() {
        return this.a;
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.a != null) {
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            InterfaceC1367340lZp interfaceC1367340lZp = this.c.onTabClickListener;
            if (interfaceC1367340lZp != null) {
                interfaceC1367340lZp.LIZ(this.a);
            } else {
                this.a.LIZIZ();
            }
            return true;
        }
        return zPerformClick;
    }

    public final void LIZ() {
        boolean z;
        View view;
        C1374850llw c1374850llw = this.a;
        if (c1374850llw != null && (view = c1374850llw.LJ) != null) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                }
                addView(view);
            }
            this.b = view;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.text1);
            if (textView != null) {
                TextViewCompat.getMaxLines(textView);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        } else {
            View view2 = this.b;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
                this.b = null;
            }
        }
        if (c1374850llw != null && c1374850llw.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        setSelected(z);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        View view = this.b;
        if (view != null) {
            view.setSelected(z);
        }
    }

    public void setTab(C1374850llw c1374850llw) {
        if (c1374850llw != this.a) {
            this.a = c1374850llw;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.w.tab14.TabLayout$TabView", "com_ss_android_ugc_aweme_shortvideo_sticker_widget_tablayout_TabLayout$TabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2235331CUe(TabLayout tabLayout, Context context) {
        super(context);
        this.c = tabLayout;
        int i = tabLayout.mTabBackgroundResId;
        if (i != 0) {
            ViewCompat.setBackground(this, AppCompatResources.getDrawable(context, i));
        }
        ViewCompat.setPaddingRelative(this, tabLayout.mTabPaddingStart, tabLayout.mTabPaddingTop, tabLayout.mTabPaddingEnd, tabLayout.mTabPaddingBottom);
        setGravity(17);
        setOrientation(1);
        setClickable(true);
        ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(getContext(), 1002));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int tabMaxWidth = this.c.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i = View.MeasureSpec.makeMeasureSpec(this.c.mTabMaxWidth, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }
}
