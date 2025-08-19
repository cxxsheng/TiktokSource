package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconTemplate;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C291450BNs extends FrameLayout implements IECExternalIconTemplate, InterfaceC2078907yS {
    public final TextView a;
    public final TextView b;
    public final C671550QFq c;
    public String d;

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconTemplate, X.InterfaceC2078907yS
    public View getView() {
        return this;
    }

    public final C671550QFq getContentContainer() {
        return this.c;
    }

    public final String getSuperscript() {
        return this.d;
    }

    public final void setSuperscript(String str) {
        this.d = str;
        if (str == null) {
            this.b.setVisibility(8);
        } else {
            this.b.setText(str);
            this.b.setVisibility(0);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.cou.BaseIconTemplate", "com_bytedance_android_livesdk_livecommerce_room_widgets_coupon_BaseIconTemplate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconTemplate, X.InterfaceC2078907yS
    public final Animator getEntryAnimation(long j) {
        this.c.setScaleX(0.0f);
        this.c.setScaleY(0.0f);
        this.a.setAlpha(0.0f);
        this.b.setAlpha(0.0f);
        C671550QFq target = this.c;
        float[] fArr = {1.0f};
        Intrinsics.checkNotNullParameter(target, "target");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(target, "scaleX", Arrays.copyOf(fArr, 1)), ObjectAnimator.ofFloat(target, "scaleY", Arrays.copyOf(fArr, 1)));
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setStartDelay(400L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.b, "alpha", 1.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.setStartDelay(400L);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setStartDelay(j);
        animatorSet2.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).after(animatorSet);
        return animatorSet2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C291450BNs(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        C671550QFq c671550QFq = new C671550QFq(context);
        addView(c671550QFq);
        C291470BNu.LJFF(c671550QFq, -1);
        C291470BNu.LIZLLL(c671550QFq, -1);
        this.c = c671550QFq;
        TextView textView = new TextView(context);
        addView(textView);
        C291470BNu.LJFF(textView, UtilityKotlinExtentionsKt.LIZJ(30));
        C291470BNu.LIZLLL(textView, UtilityKotlinExtentionsKt.LIZJ(10));
        C291470BNu.LIZJ(textView, 81);
        textView.setGravity(17);
        textView.setBackgroundDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f081ae8));
        textView.setTextColor(-1);
        textView.setTextSize(1, 8.0f);
        textView.setIncludeFontPadding(false);
        textView.setVisibility(8);
        this.a = textView;
        TextView textView2 = new TextView(context);
        addView(textView2);
        C291470BNu.LJFF(textView2, -2);
        C291470BNu.LIZLLL(textView2, UtilityKotlinExtentionsKt.LIZJ(12));
        textView2.setMinWidth(UtilityKotlinExtentionsKt.LIZJ(12));
        textView2.setPadding(UtilityKotlinExtentionsKt.LIZJ(2), 0, UtilityKotlinExtentionsKt.LIZJ(2), 0);
        C291470BNu.LIZJ(textView2, 53);
        textView2.setGravity(17);
        textView2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f081ae9));
        textView2.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a21));
        textView2.setTextSize(1, 9.0f);
        textView2.setIncludeFontPadding(false);
        textView2.setVisibility(8);
        textView2.setImportantForAccessibility(2);
        this.b = textView2;
    }
}
