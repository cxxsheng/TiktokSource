package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08KL, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08KL extends LinearLayout implements C08KN {
    public static final int c;
    public static final int d;
    public final AbstractC1022410cbU a;
    public int b;

    public final AbstractC1022410cbU getBaseBubble() {
        return this.a;
    }

    public final int getFontColor() {
        return this.b;
    }

    static {
        DuxUnitExtensionKt.dp2px(20);
        c = DuxUnitExtensionKt.dp2px(8);
        d = DuxUnitExtensionKt.dp2px(6);
        DuxUnitExtensionKt.dp2px(2);
    }

    public final void setFontColor(int i) {
        this.b = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.MultiIconBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_MultiIconBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08KL(Context context, AbstractC1022410cbU baseBubble) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
        this.a = baseBubble;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(8));
        setBackground(gradientDrawable);
        setOrientation(0);
        setGravity(16);
        int i = c;
        int i2 = d;
        setPadding(i, i2, 0, i2);
        Intrinsics.checkNotNull(baseBubble, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.bubble.ability.MultiIconTextBubble");
        baseBubble.getClass();
        throw null;
    }
}
