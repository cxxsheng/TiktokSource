package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653080Pcl extends View {
    public final ScrollLyricConfigV2 a;
    public final float b;
    public final int c;
    public int d;

    public final ScrollLyricConfigV2 getConfig() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyricv2.v.LyricCountDownView", "com_bytedance_android_livesdk_ktvimpl_base_lyricv2_view_LyricCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = (canvas.getWidth() / 2) - this.b;
        int height = canvas.getHeight();
        int i = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            float f = height / 2.0f;
            canvas.drawCircle((this.b * i2) + width, f, f, this.a.LIZJ);
        }
        int i3 = this.d;
        for (int i4 = 0; i4 < i3; i4++) {
            float f2 = height / 2.0f;
            canvas.drawCircle((this.b * i4) + width, f2, f2, this.a.LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C653080Pcl(Context context, ScrollLyricConfigV2 config) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = UtilityKotlinExtentionsKt.LJIIIZ(10);
        this.c = 3;
    }
}
