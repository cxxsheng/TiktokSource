package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592300N4v extends AndroidView implements InterfaceC283320Awp {
    public final HashSet<WeakReference<LynxBaseUI>> a;

    public final HashSet<WeakReference<LynxBaseUI>> getAutoGoneViewSet() {
        return this.a;
    }

    @Override // X.InterfaceC283320Awp
    public final void reset() {
        Iterator<WeakReference<LynxBaseUI>> it = this.a.iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = it.next().get();
            if (lynxBaseUI instanceof LynxUI) {
                ((LynxUI) lynxBaseUI).setVisibility(1);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C592300N4v(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new HashSet<>();
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.dsl1.lyn29.v.LynxAirAutoGoneElementView", "com_bytedance_android_livesdk_dslservice_lynxair_view_LynxAirAutoGoneElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
