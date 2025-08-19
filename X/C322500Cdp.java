package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322500Cdp extends LinearLayout {
    public final C337460D4r a;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.a.LJ(canvas);
        super.draw(canvas);
        this.a.LIZLLL(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C322500Cdp(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C337460D4r c337460D4r = new C337460D4r(this);
        this.a = c337460D4r;
        setOrientation(1);
        setBackgroundColor(-1);
        setPadding(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12));
        c337460D4r.LJFF(new Radius(8, 8, 8, 8));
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.off27.AnchorV4OfferRecordsView", "com_bytedance_android_shopping_anchorv4_voavhs_offerrecord_AnchorV4OfferRecordsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.LIZJ(i, i2);
    }
}
