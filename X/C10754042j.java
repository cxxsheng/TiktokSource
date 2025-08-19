package X;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.042j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10754042j extends ConstraintLayout implements InterfaceC2243571Ckq {
    public final DuxTextView a;

    @Override // X.InterfaceC2243571Ckq
    public final void LJLIIL() {
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setSelected(true);
        }
        DuxTextView duxTextView2 = this.a;
        if (duxTextView2 != null) {
            duxTextView2.setTypeface(Typeface.defaultFromStyle(1));
        }
    }

    @Override // X.InterfaceC2243571Ckq
    public final void LJLJJL() {
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setSelected(false);
        }
        DuxTextView duxTextView2 = this.a;
        if (duxTextView2 != null) {
            duxTextView2.setTypeface(Typeface.defaultFromStyle(0));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.q.uim.fi.NoticeTabFilterItemView", "com_ss_android_ugc_aweme_socialnotice_quick_uimodule_filter_NoticeTabFilterItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10754042j(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0533, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.MarginLayoutParams(-2, -2));
        ViewExtKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this);
        setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0808fe));
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0we_res_0x7f0aaefe);
        this.a = duxTextView;
        C19448610wD.LIZJ(duxTextView, 14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bma);
    }
}
