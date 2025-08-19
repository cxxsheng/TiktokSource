package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MultiPkTextView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307780BvB extends FrameLayout implements InterfaceC307820BvF {
    public Map<Integer, View> a;

    @Override // X.InterfaceC307820BvF
    public View getView() {
        return this;
    }

    public final void setAnchor(boolean z) {
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.MediaMultiAnchorTitleView", "com_bytedance_android_livesdk_interactivity_medialink_ui_MediaMultiAnchorTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC307820BvF
    public void setState(C307790BvC state) {
        int i;
        Intrinsics.checkNotNullParameter(state, "state");
        state.getClass();
        ((SimpleDraweeView) LIZ(R.id._0m1_res_0x7f0aad71)).setActualImageResource(state.LIZ);
        UIUtils.updateLayout(LIZ(R.id._0m1_res_0x7f0aad71), -2, state.LIZIZ);
        LIZ(R.id._0n7_res_0x7f0aad9f).setMinimumWidth(state.LIZJ);
        if (state.LIZLLL) {
            i = 4;
        } else {
            i = 0;
        }
        setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C307780BvB(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d42a9, this, true);
        ((TextView) LIZ(R.id._2wf_res_0x7f0abb94)).setTypeface(Typeface.DEFAULT);
        ((TextView) LIZ(R.id._2wf_res_0x7f0abb94)).getPaint().setFakeBoldText(true);
        ((AppCompatTextView) LIZ(R.id._2wf_res_0x7f0abb94)).setTextSize(1, 12.0f);
        MultiPkTextView multiPkTextView = (MultiPkTextView) LIZ(R.id._2wf_res_0x7f0abb94);
        InterfaceC307740Bv7 interfaceC307740Bv7 = new InterfaceC307740Bv7() { // from class: X.0BvA
            @Override // X.InterfaceC307740Bv7
            public final MetricAffectingSpan LIZ() {
                return new MetricAffectingSpan() { // from class: X.0Bv9
                    @Override // android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint paint) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        paint.setTypeface(Typeface.DEFAULT);
                        paint.setFakeBoldText(true);
                        paint.setTextSize(C1621630sBy.LIZJ(12.0f));
                        paint.baselineShift = -C1621630sBy.LIZJ(1.0f);
                    }

                    @Override // android.text.style.MetricAffectingSpan
                    public final void updateMeasureState(TextPaint paint) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        paint.setTypeface(Typeface.DEFAULT);
                        paint.setFakeBoldText(true);
                        paint.setTextSize(C1621630sBy.LIZJ(12.0f));
                        paint.baselineShift = -C1621630sBy.LIZJ(1.0f);
                    }
                };
            }
        };
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C307800BvD c307800BvD = new C307800BvD(context2);
        multiPkTextView.getClass();
        multiPkTextView.c = interfaceC307740Bv7;
        multiPkTextView.d = c307800BvD;
        ((TextView) LIZ(R.id.yep)).setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/clarity_mono_bold.otf"));
        ViewGroup.LayoutParams layoutParams = LIZ(R.id._0m1_res_0x7f0aad71).getLayoutParams();
        layoutParams.height = C1621630sBy.LIZJ(20.0f);
        LIZ(R.id._0m1_res_0x7f0aad71).setMinimumWidth(C1621630sBy.LIZJ(20.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id._0m1_res_0x7f0aad71), layoutParams);
        if (PadConfigUtils.LIZJ()) {
            UIUtils.updateLayout(LIZ(R.id._0m1_res_0x7f0aad71), -2, UtilityKotlinExtentionsKt.LJIIJ(32));
        }
    }
}
