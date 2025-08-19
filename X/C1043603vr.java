package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1043603vr extends FrameLayout {
    public DmtTextView a;

    public final DmtTextView getTitle() {
        DmtTextView dmtTextView = this.a;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        return null;
    }

    public final void setTitle(DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.a = dmtTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1043603vr(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d4e, this, true), R.id.o_y_res_0x7f0a65e4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.id.live_shelf_title)");
        setTitle((DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.top2.v.LiveLocalLifeTitleTopBar", "com_bytedance_locallife_live_goodsshelves_topbar_view_LiveLocalLifeTitleTopBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
