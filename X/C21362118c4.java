package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18c4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21362118c4 extends C21366018ch {
    public final C21359518be d;
    public C21365018cX e;

    @Override // X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C21365018cX c21365018cX = this.e;
        if (c21365018cX != null && motionEvent != null) {
            c21365018cX.a.onTouchEvent(motionEvent);
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.qcpx.QcpxSlideAndClickStyleContainer", "com_ss_android_ad_splash_qcpx_QcpxSlideAndClickStyleContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21362118c4(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.d = complianceStyleProviderWrapper;
    }
}
