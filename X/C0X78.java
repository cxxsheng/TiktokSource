package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.anim.WaveDrawable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X78, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X78 extends View {
    public final C0X7A a;
    public final List<WaveDrawable> b;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<WaveDrawable> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().stop();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator<WaveDrawable> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().draw(canvas);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.com.sheo.com7.SheoBreathWeaveView", "com_ss_android_ad_splash_common_sheo_components_SheoBreathWeaveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (super.verifyDrawable(who)) {
            return true;
        }
        List<WaveDrawable> list = this.b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<WaveDrawable> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(who, it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public C0X78(Context context, C0X7A extraData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        new LinkedHashMap();
        super(context);
        this.a = extraData;
        this.b = new ArrayList();
    }
}
