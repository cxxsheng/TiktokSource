package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D81, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D81 extends C0D80 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D81(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setCollected(false);
    }

    @Override // X.C0D80, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.InflowCollectAbilityView", "com_bytedance_android_shopping_feed_widget_InflowCollectAbilityView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCollected(boolean z) {
        if (z) {
            setIcon(R.drawable.__res_0x7f085b71);
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            setText(companion.getString(context, R.string.__res_0x7f1182e8, new Object[0]));
            return;
        }
        setIcon(R.drawable.__res_0x7f0819ee);
        ResourceHelper.Companion companion2 = ResourceHelper.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setText(companion2.getString(context2, R.string.__res_0x7f1182f5, new Object[0]));
    }
}
