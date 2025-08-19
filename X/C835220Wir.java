package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C835220Wir extends NearbyLongClickFrameLayout {

    /* renamed from: m, reason: collision with root package name */
    public int f2381m;
    public Function0<Unit> n;

    public final int getCardIndex() {
        return this.f2381m;
    }

    public final Function0<Unit> getOnClickListener() {
        return this.n;
    }

    public final void setCardIndex(int i) {
        this.f2381m = i;
    }

    public final void setOnClickListener(Function0<Unit> function0) {
        this.n = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C835220Wir(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewConfiguration.getLongPressTimeout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    ev.getRawX();
                    ev.getRawY();
                }
            } else if (!this.c && (function0 = this.n) != null) {
                function0.invoke();
            }
        } else {
            ev.getEventTime();
            ev.getRawX();
            ev.getRawY();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.ba.GuessLikeRespAllEventFrameLayout", "com_bytedance_locallife_aweme_groupon_guesslike_view_base_GuessLikeRespAllEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
