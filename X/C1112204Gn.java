package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C1112204Gn extends C1112104Gm {
    public final ImageView b;
    public final TextView c;
    public final ImageView d;

    public final ImageView getIvArrow() {
        return this.d;
    }

    public final ImageView getIvIcon() {
        return this.b;
    }

    public final TextView getTvTips() {
        return this.c;
    }

    @Override // X.C1112104Gm
    public void LIZ() {
        this.a = true;
        LIZIZ();
    }

    public final void LIZIZ() {
        if (!getLimitLargeFontScale()) {
            return;
        }
        C1111104Gc.LIZJ(this.c, 14.0f);
        C1111104Gc.LIZ(20, 20, this.b);
        C1111104Gc.LIZ(12, 12, this.d);
    }

    public /* synthetic */ C1112204Gn(Context context) {
        this(context, null, false);
    }

    public void setLeftIcon(int i) {
        this.b.setImageResource(i);
        ViewExtensionsKt.LJIIIIZZ(this.b);
    }

    public final void setTips(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        this.c.setText(charSequence);
    }

    public void setLeftIcon(Drawable drawable) {
        this.b.setImageDrawable(drawable);
        ViewExtensionsKt.LJIIIIZZ(this.b);
    }

    @Override // X.C1112104Gm, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.pop.v.LinkPopoverView", "com_bytedance_dux_popover_view_LinkPopoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1112204Gn(Context context, AttributeSet attributeSet, boolean z) {
        super(context, attributeSet, z);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout.inflate(context, R.layout.__res_0x7f0d0c21, this);
        setOrientation(0);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
        setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f081853));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_tips);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jb1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        LIZIZ();
    }
}
