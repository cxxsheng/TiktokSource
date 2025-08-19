package X;

import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ccb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321740Ccb extends LinearLayout implements C0CPN {
    public static final C0CRI b = new Object() { // from class: X.0CRI
    };
    public InterfaceC318010CRw a;

    @Override // X.InterfaceC317810CRc
    public final void LIZ() {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0CRI] */
    static {
        new ECUrlModel();
    }

    public void setOnIndicatorSelectedListener(InterfaceC318010CRw listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.vie.he.AnchorV4VideoImageIndicator", "com_bytedance_android_shopping_anchorv3_detail_viewholder_header_AnchorV4VideoImageIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
