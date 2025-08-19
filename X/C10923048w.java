package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.048w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10923048w extends RelativeLayout {
    public final C10912048l a;
    public final ObjectAnimator b;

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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.CircleLoadingV2", "com_minigame_merge_miniapp_view_CircleLoadingV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3).measure(i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10923048w(Context context, C10924048x builder) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builder, "builder");
        C10912048l c10912048l = new C10912048l(context, new C10913048m(builder.LIZ, builder.LIZIZ, builder.LIZJ));
        this.a = c10912048l;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (C496360JRv.LIZIZ(72.0f) + builder.LIZ), (int) (C496360JRv.LIZIZ(72.0f) + builder.LIZ));
        layoutParams.addRule(13, -1);
        addView(c10912048l, layoutParams);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c10912048l, "progress", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(1200L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        this.b = objectAnimatorOfFloat;
        setBackground(ResUtils.getDrawable(context, R.drawable.__res_0x7f084892));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new RelativeLayout.LayoutParams((int) C496360JRv.LIZIZ(72.0f), (int) C496360JRv.LIZIZ(72.0f)));
    }
}
