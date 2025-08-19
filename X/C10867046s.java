package X;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.046s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10867046s extends FrameLayout {
    public final DuxTextView a;
    public final LottieAnimationView b;

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setText(str);
        }
    }

    public final void LIZ(boolean z) {
        int i;
        LottieAnimationView lottieAnimationView = this.b;
        int i2 = 0;
        if (lottieAnimationView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            lottieAnimationView.setVisibility(i);
        }
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            if (z) {
                i2 = 8;
            }
            duxTextView.setVisibility(i2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.AsrResultTextCard", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_voice_AsrResultTextCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10867046s(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextView duxTextView = null;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2efe, this);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.abg);
        this.b = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("lottie/search_ai_loading_asr_flow_text.json");
        }
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.abj);
        if (duxTextView2 != null) {
            duxTextView2.setMaxWidth(C14HI.LIZIZ(context, null, null) - (UtilityKotlinExtentionsKt.LJIIJ(52) * 2));
            duxTextView = duxTextView2;
        }
        this.a = duxTextView;
    }
}
