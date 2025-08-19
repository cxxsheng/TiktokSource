package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eaw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288391Eaw extends View {
    public InterfaceC2288411Eay a;
    public final C2288401Eax b;
    public final float c;

    public final InterfaceC2288411Eay getCommandProvider() {
        return this.a;
    }

    public final C2288401Eax getDrawContext() {
        return this.b;
    }

    public final void setCommandProvider(InterfaceC2288411Eay interfaceC2288411Eay) {
        this.a = interfaceC2288411Eay;
    }

    public C2288391Eaw(Context context) {
        super(context);
        C2288401Eax c2288401Eax = new C2288401Eax();
        this.b = c2288401Eax;
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        this.c = resources.getDisplayMetrics().density;
        c2288401Eax.LIZLLL.LJIIL = this;
    }

    public final void LIZ(List<? extends AbstractC2291291Efc> list) {
        if (!list.isEmpty()) {
            Iterator<? extends AbstractC2291291Efc> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(this.b);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C2288401Eax c2288401Eax = this.b;
        c2288401Eax.LIZIZ.clearShadowLayer();
        ((ArrayList) c2288401Eax.LIZLLL.LJIIIZ).clear();
        C2288401Eax c2288401Eax2 = this.b;
        c2288401Eax2.LIZ = canvas;
        Canvas canvasLIZ = c2288401Eax2.LIZ();
        float f = this.c;
        canvasLIZ.scale(f, f);
        InterfaceC2288411Eay interfaceC2288411Eay = this.a;
        if (interfaceC2288411Eay != null) {
            LIZ(interfaceC2288411Eay.LIZ());
            LIZ(interfaceC2288411Eay.LIZIZ());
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
                CatcherTrace.reportThrowable(e, "c.b.a.lola.Android2DCanvas", "com_bytedance_android_lola_Android2DCanvas_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
