package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.StableFloatChild;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.StableFloatFloatGroup;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.046S, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C046S extends C046R {
    public final HashMap<StableFloatChild, StableFloatFloatGroup> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C046S(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new HashMap<>();
    }

    @Override // X.C046R, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.floatmanager.parent.StableFloatContainer", "com_ss_android_ugc_aweme_shortvideo_ui_common_floatmanager_parent_StableFloatContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
