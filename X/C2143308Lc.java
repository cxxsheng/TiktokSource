package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2143308Lc {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.08Lb] */
    public final C2143208Lb LIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC2143408Ld(context) { // from class: X.08Lb
            {
                Intrinsics.checkNotNullParameter(context, "context");
                new LinkedHashMap();
                super(context);
            }

            @Override // X.AbstractC2143408Ld, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.v.DefaultLynxAudioView", "com_bytedance_ies_xelement_defaultimpl_view_DefaultLynxAudioView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }
}
