package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05Wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1407305Wa extends FrameLayout implements InterfaceC1627490sLQ, InterfaceC1627970sMC {
    public final TextView a;
    public final TextView b;
    public final C671540QFp c;
    public String d;
    public String e;

    @Override // X.InterfaceC1627490sLQ
    public View getView() {
        return this;
    }

    public final C671540QFp getContentContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1627970sMC
    public String getLabel() {
        return this.d;
    }

    public final TextView getLabelView() {
        return this.a;
    }

    public String getSuperscript() {
        return this.e;
    }

    public final TextView getSuperscriptView() {
        return this.b;
    }

    @Override // X.InterfaceC1627970sMC
    public void setBackgroundEnabled(boolean z) {
        this.c.setBackgroundEnabled(z);
        this.c.invalidate();
    }

    public void setMaskEnabled(boolean z) {
        this.c.setMaskEnabled(z);
        this.c.invalidate();
    }

    @Override // X.InterfaceC1627970sMC
    public void setLabel(String str) {
        this.d = str;
        if (str == null) {
            this.a.setVisibility(8);
        } else {
            this.a.setText(str);
            this.a.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1627970sMC
    public void setSuperscript(String str) {
        this.e = str;
        if (str == null) {
            this.b.setVisibility(8);
        } else {
            this.b.setText(str);
            this.b.setVisibility(0);
        }
    }

    public void setTemplateAlpha(float f) {
        this.c.setBackgroundAlpha(f);
        this.c.invalidate();
        this.a.setAlpha(f);
        this.b.setAlpha(f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ind1.sho11.fra1.BaseIconTemplate", "com_bytedance_android_livesdk_chatroom_indicator_shortterm_framework_BaseIconTemplate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1627490sLQ, com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public Animator getEntryAnimation(long j) {
        this.c.setScaleX(0.0f);
        this.c.setScaleY(0.0f);
        this.a.setAlpha(0.0f);
        this.b.setAlpha(0.0f);
        AnimatorSet animatorSetScaleAnimatorOf = AnimatorUtilsKt.scaleAnimatorOf(this.c, 1.0f);
        animatorSetScaleAnimatorOf.setDuration(250L);
        animatorSetScaleAnimatorOf.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setStartDelay(400L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.b, "alpha", 1.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.setStartDelay(400L);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(j);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).after(animatorSetScaleAnimatorOf);
        return animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407305Wa(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(36);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(iLJIIJ, iLJIIJ));
        C671540QFp c671540QFp = new C671540QFp(context);
        addView(c671540QFp);
        LayoutParamExtensionsKt.LJIILL(c671540QFp, -1);
        LayoutParamExtensionsKt.LJIIJ(c671540QFp, -1);
        this.c = c671540QFp;
        final TextView textView = new TextView(context);
        addView(textView);
        LayoutParamExtensionsKt.LJIILL(textView, UtilityKotlinExtentionsKt.LJIIJ(30));
        LayoutParamExtensionsKt.LJIIJ(textView, UtilityKotlinExtentionsKt.LJIIJ(10));
        LayoutParamExtensionsKt.LJIIIZ(textView, 81);
        textView.setGravity(17);
        textView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0871f5));
        textView.setTextColor(-1);
        textView.setTextSize(1, 8.0f);
        textView.setIncludeFontPadding(false);
        textView.setVisibility(8);
        if (C1407505Wc.LIZ.getValue().booleanValue()) {
            LiveAccessibilityHelper.LIZLLL(textView, new AccessibilityDelegateCompat() { // from class: X.05Lg
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) throws NumberFormatException {
                    List listSplit$default;
                    String strRelease;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    CharSequence text = textView.getText();
                    if (text != null && (listSplit$default = StringsKt__StringsKt.split$default(text, new char[]{':'}, false, 0, 6, (Object) null)) != null) {
                        if (listSplit$default.size() == 2) {
                            int i2 = Integer.parseInt((String) listSplit$default.get(0));
                            int i3 = Integer.parseInt((String) listSplit$default.get(1));
                            if (i2 == 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(i3);
                                sb.append((char) 31186);
                                strRelease = StringBuilderCache.release(sb);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(i2);
                                sb2.append((char) 20998);
                                sb2.append(i3);
                                sb2.append((char) 31186);
                                strRelease = StringBuilderCache.release(sb2);
                            }
                        } else {
                            strRelease = null;
                        }
                        info.setContentDescription(strRelease);
                        info.setText(null);
                    }
                }
            });
        }
        this.a = textView;
        TextView textView2 = new TextView(context);
        addView(textView2);
        LayoutParamExtensionsKt.LJIILL(textView2, -2);
        LayoutParamExtensionsKt.LJIIJ(textView2, UtilityKotlinExtentionsKt.LJIIJ(12));
        textView2.setMinWidth(UtilityKotlinExtentionsKt.LJIIJ(12));
        textView2.setPadding(UtilityKotlinExtentionsKt.LJIIJ(2), 0, UtilityKotlinExtentionsKt.LJIIJ(2), 0);
        LayoutParamExtensionsKt.LJIIIZ(textView2, 53);
        textView2.setGravity(17);
        textView2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0871f6));
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        textView2.setTextSize(1, 9.0f);
        textView2.setIncludeFontPadding(false);
        textView2.setVisibility(8);
        this.b = textView2;
    }
}
