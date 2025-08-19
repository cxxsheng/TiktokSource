package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1382205Mj extends LinearLayout {
    public C1382105Mi a;

    public final C1382105Mi getSkeleton() {
        return this.a;
    }

    public final void setSkeleton(C1382105Mi c1382105Mi) {
        this.a = c1382105Mi;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        C1382105Mi c1382105Mi = this.a;
        if (c1382105Mi != null) {
            c1382105Mi.setVisibility(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.PhotoSearchSkeletonView", "com_ss_android_ugc_aweme_search_vision_widget_PhotoSearchSkeletonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382205Mj(Context context, PhotoEnterModel photoEnterModel) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        this.a = new C1382105Mi(context);
        if (Utils.LJII(photoEnterModel)) {
            C1382105Mi c1382105Mi = this.a;
            if (c1382105Mi != null) {
                c1382105Mi.setRes(R.drawable.__res_0x7f084b8c);
            }
        } else {
            C1382105Mi c1382105Mi2 = this.a;
            if (c1382105Mi2 != null) {
                c1382105Mi2.setRes(R.drawable.__res_0x7f084ba8);
            }
        }
        C1382105Mi c1382105Mi3 = this.a;
        if (c1382105Mi3 != null) {
            addView(c1382105Mi3);
        }
    }
}
