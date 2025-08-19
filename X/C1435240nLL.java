package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nLL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435240nLL extends ConstraintLayout {
    public static final int g = (int) (C1621630sBy.LJIJ() * 0.032f);
    public final TextView a;
    public final View b;
    public final View c;
    public boolean d;
    public final View e;
    public final View f;

    public final boolean getSelectedStatus() {
        return this.d;
    }

    public final void setDotVisibility(boolean z) {
        View view = this.b;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJII(view, z);
        }
    }

    public final void setTabName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(name);
        }
    }

    public final void setTabName(int i) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(i));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.BeautifyTabItemView", "com_bytedance_android_live_effect_beauty_BeautifyTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1435240nLL(Context context, boolean z, boolean z2) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (!z && !z2) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3af4, this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3af3, this);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_name);
        this.a = textView;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ei5);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.indicator);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cb8);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dsz);
        if (z2 && !z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                LayoutParamExtensionsKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
            }
            int i = g;
            if (textView != null) {
                LayoutParamExtensionsKt.LJIIL(textView, i);
                LayoutParamExtensionsKt.LJIILIIL(textView, i);
            }
        }
    }
}
