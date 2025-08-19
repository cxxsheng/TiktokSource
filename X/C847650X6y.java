package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0X6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847650X6y extends RelativeLayout {
    public TextView a;
    public TextView b;
    public float c;
    public InterfaceC21372218dh d;
    public float e;
    public float f;

    public void setSlideCallback(InterfaceC21372218dh interfaceC21372218dh) {
        this.d = interfaceC21372218dh;
    }

    public C847650X6y(Context context) {
        super(context);
        this.c = C2198208cb.LIZIZ(getContext(), 120.0f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.sli9.SlideOnlyView", "com_ss_android_ad_splash_core_ui_compliance_slide_SlideOnlyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZ(C21348218Zp c21348218Zp, String str) {
        AdImageParams adImageParams = new AdImageParams();
        adImageParams.LJI = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
        c21348218Zp.LIZIZ(null, adImageParams);
    }
}
