package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pinch.ui.PinchPlayPauseView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0duG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1072490duG extends FrameLayout {
    public final View a;
    public Aweme b;
    public String c;
    public C1658270t94 d;
    public boolean e;
    public final PinchPlayPauseView f;

    public int getLayoutResId() {
        return R.layout.__res_0x7f0d10d4;
    }

    public final Aweme getMAweme() {
        return this.b;
    }

    public final String getMEventType() {
        return this.c;
    }

    public final boolean getMIsPlaying() {
        return this.e;
    }

    public final C1658270t94 getMPinchParams() {
        return this.d;
    }

    public final View getMRootView() {
        return this.a;
    }

    public final int getPlayPauseViewVisibility() {
        return this.f.getVisibility();
    }

    public final void setMAweme(Aweme aweme) {
        this.b = aweme;
    }

    public final void setMEventType(String str) {
        this.c = str;
    }

    public final void setMIsPlaying(boolean z) {
        this.e = z;
    }

    public final void setMPinchParams(C1658270t94 c1658270t94) {
        this.d = c1658270t94;
    }

    public final void LIZ(boolean z) {
        this.e = z;
        if (z) {
            this.f.LJIIIIZZ();
        } else {
            this.f.LJIIJ(R.color.ConstTextInverse);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.BasePinchBar", "com_ss_android_ugc_aweme_pinch_ui_BasePinchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1072490duG(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, getLayoutResId(), this);
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tjm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (PinchPlayPauseView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
