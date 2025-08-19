package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.041j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10728041j extends LinearLayout {
    public C08KZ a;

    public final C08KZ getContentView() {
        return this.a;
    }

    public final void setContentView(C08KZ c08kz) {
        this.a = c08kz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10728041j(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setPadding(C357840Dtj.LIZIZ(8), 0, C357840Dtj.LIZIZ(8), 0);
        setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.sku27", "com_bytedance_android_ec_common_impl_sku_presenter_SkuTrustTagsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
