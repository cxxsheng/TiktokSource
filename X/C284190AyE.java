package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.text.AndroidText;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284190AyE extends AndroidText {
    public final List<InterfaceC284200AyF> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C284190AyE(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
    }

    @Override // com.lynx.tasm.behavior.ui.text.AndroidText, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator<InterfaceC284200AyF> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        ((ArrayList) this.a).clear();
    }

    @Override // com.lynx.tasm.behavior.ui.text.AndroidText, com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.el.MonitorTextDrawView", "com_bytedance_android_ec_hybrid_element_MonitorTextDrawView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
