package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810660VkL extends ConstraintLayout {
    public boolean a;
    public boolean b;
    public boolean c;
    public final DuxImageView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final DuxRadio g;
    public final DuxCheckBox h;
    public final View i;
    public final ConstraintLayout j;

    public final DuxCheckBox getCheckBox() {
        return this.h;
    }

    public final DuxImageView getIconView() {
        return this.d;
    }

    public final DuxRadio getRadioView() {
        return this.g;
    }

    public final boolean getShowDivider() {
        return this.c;
    }

    public final DuxTextView getTextView() {
        return this.e;
    }

    public final boolean getUseCheckbox() {
        return this.b;
    }

    public final boolean D1() {
        if (this.b) {
            return this.h.isChecked();
        }
        return this.g.isChecked();
    }

    public final void setMultiSelect(boolean z) {
        this.a = z;
    }

    public final void setShowDivider(boolean z) {
        this.c = z;
    }

    public final void setUseCheckbox(boolean z) {
        this.b = z;
    }

    public final void setTextHintColor(int i) {
        this.f.setTextColor(i);
    }

    private final void setDividerMode(boolean z) {
        if (z) {
            ViewExtensionsKt.LJIIIIZZ(this.i);
        } else {
            ViewExtensionsKt.makeGone(this.i);
        }
    }

    public final void setItemSelected(boolean z) {
        if (this.b) {
            this.h.setChecked(z);
        } else {
            this.g.setChecked(z);
        }
    }

    public final void setSelectMode(boolean z) {
        this.a = z;
        setItemSelected(D1());
    }

    public final void setStyleMode(boolean z) {
        this.b = z;
        if (z) {
            ViewExtensionsKt.LJIIIIZZ(this.h);
            ViewExtensionsKt.makeGone(this.g);
        } else {
            ViewExtensionsKt.makeGone(this.h);
            ViewExtensionsKt.LJIIIIZZ(this.g);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.v.CustomSelectionPanelItemView", "com_ss_android_ugc_aweme_c2feed_view_CustomSelectionPanelItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C810660VkL(Context context, boolean z, boolean z2, boolean z3) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = false;
        this.b = z;
        this.c = z2;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d07fd, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3ee_res_0x7f0abf0a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = duxTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DuxRadio duxRadio = (DuxRadio) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.g = duxRadio;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.checkbox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxCheckBox duxCheckBox = (DuxCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = duxCheckBox;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        duxCheckBox.setClickable(false);
        setSelectMode(this.a);
        setStyleMode(this.b);
        setDividerMode(this.c);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0RIk
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                C810660VkL c810660VkL = this.a;
                if (c810660VkL.a && c810660VkL.D1()) {
                    host.setSelected(true);
                }
            }
        });
        if (z3) {
            C1111104Gc.LIZ(20, 20, duxImageView);
            C1111104Gc.LIZJ(duxTextView, 15.0f);
            C1111104Gc.LIZJ(duxTextView2, 11.0f);
            duxRadio.setLimitLargeFontScale(true);
            duxCheckBox.LJ();
        }
    }
}
