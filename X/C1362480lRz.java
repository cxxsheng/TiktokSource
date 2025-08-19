package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362480lRz extends View implements InterfaceC1362520lS3<C1362540lS5>, InterfaceC1362530lS4 {
    public C1362480lRz(Context context) {
        super(context);
    }

    @Override // X.InterfaceC1362520lS3
    public final void LJJJI(C1362540lS5 c1362540lS5) {
        C1362540lS5 t2 = c1362540lS5;
        Intrinsics.checkNotNullParameter(t2, "t");
        t2.LIZJ = getLayoutParams().height;
    }

    @Override // X.InterfaceC1362530lS4
    public void setConfig(C1362470lRy config) {
        Intrinsics.checkNotNullParameter(config, "config");
        getLayoutParams().height = config.LJIIIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.rlv.MDLyricsAdapter$onCreateViewHolder$2", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_rlv_MDLyricsAdapter$onCreateViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
