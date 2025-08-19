package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.046N, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C046N extends FrameLayout {
    public final ECDraweeView a;
    public final ECDraweeView b;

    public final ECDraweeView LIZ() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new ViewGroup.LayoutParams(-2, -2));
        eCDraweeView.setAdjustMode(1);
        return eCDraweeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C046N(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ECDraweeView eCDraweeViewLIZ = LIZ();
        eCDraweeViewLIZ.setAlpha(1.0f);
        this.a = eCDraweeViewLIZ;
        ECDraweeView eCDraweeViewLIZ2 = LIZ();
        eCDraweeViewLIZ2.setAlpha(0.0f);
        this.b = eCDraweeViewLIZ2;
        addView(eCDraweeViewLIZ);
        addView(eCDraweeViewLIZ2);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECTagDoubleIconView", "com_bytedance_android_ec_store_view_ECTagDoubleIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
