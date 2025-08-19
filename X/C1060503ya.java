package X;

import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.notification.view.AVRemoteRoundImageView;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1060503ya extends RelativeLayout {
    public boolean a;

    public final void LIZ(int i, List<String> excludeUidList) {
        Intrinsics.checkNotNullParameter(excludeUidList, "excludeUidList");
    }

    private final AVRemoteRoundImageView getAvatar() {
        throw null;
    }

    private final DmtTextView getGroupCount() {
        throw null;
    }

    private final DmtTextView getName() {
        throw null;
    }

    public final ImageView getSelectView() {
        throw null;
    }

    private final void setClickEnabled(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        getAvatar().setAlpha(f);
        getName().setAlpha(f);
        getSelectView().setAlpha(f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PublishImShareItemView", "com_ss_android_ugc_aweme_shortvideo_ui_PublishImShareItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
