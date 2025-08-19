package X;

import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1264804qR extends LinearLayout {
    public final String a;
    public final C1264704qQ b;

    public final String getAccountType() {
        return this.a;
    }

    public final C1264704qQ getTabIconView() {
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.tab.TabIconViewWrapper", "com_ss_android_ugc_aweme_notification_general_tab_TabIconViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1264804qR(FragmentActivity context, String str) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        C1264704qQ c1264704qQ = new C1264704qQ(context, str);
        c1264704qQ.setSecondTabsMenu(new ALambdaS475S0200000_2(c1264704qQ, this, 42));
        this.b = c1264704qQ;
        addView(c1264704qQ, new LinearLayout.LayoutParams(-2, -1));
        setGravity(17);
    }
}
