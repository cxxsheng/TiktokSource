package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040W, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C040W extends LinearLayout {
    public final DuxTextView a;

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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.pla5.PlayableGameCountDownView", "com_minigame_merge_miniapp_game_playable_PlayableGameCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C040W(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setTextSize(1, 12.0f);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        this.a = duxTextView;
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setImageResource(R.drawable.__res_0x7f0845c8);
        setOrientation(0);
        int iLIZJ = (int) C496360JRv.LIZJ(12.0f);
        setPadding(iLIZJ, 0, iLIZJ, 0);
        setBackgroundResource(R.drawable.__res_0x7f0845b9);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        addView(duxTextView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) C496360JRv.LIZJ(16.0f), (int) C496360JRv.LIZJ(16.0f));
        layoutParams2.gravity = 16;
        layoutParams2.leftMargin = (int) C496360JRv.LIZJ(5.0f);
        addView(duxImageView, layoutParams2);
    }
}
