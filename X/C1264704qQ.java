package X;

import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04qQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1264704qQ extends DmtTextView {
    public final String a;
    public Function1<? super List<C1449205f5>, Unit> b;

    public final String getAccount() {
        return this.a;
    }

    public final Function1<List<C1449205f5>, Unit> getOnClick() {
        return this.b;
    }

    public final void setOnClick(Function1<? super List<C1449205f5>, Unit> function1) {
        this.b = function1;
    }

    public final void setSecondTabsMenu(Function1<? super List<C1449205f5>, Unit> onclick) {
        Intrinsics.checkNotNullParameter(onclick, "onclick");
        this.b = onclick;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.tab.TabIconView", "com_ss_android_ugc_aweme_notification_general_tab_TabIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1264704qQ(FragmentActivity context, String str) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        setTextSize(2, 14.0f);
        setGravity(17);
    }
}
