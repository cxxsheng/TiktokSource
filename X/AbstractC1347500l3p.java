package X;

import Y.ACListenerS40S0200000_28;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1347500l3p extends AbstractC1347520l3r {
    public C21615119bm l;

    /* renamed from: m, reason: collision with root package name */
    public View.OnClickListener f3251m;

    public final C21615119bm getMAdViewController() {
        return this.l;
    }

    public final View.OnClickListener getMMusicTitleClick() {
        return this.f3251m;
    }

    public final boolean LIZLLL() {
        boolean zIsAd;
        Aweme mAweme;
        boolean zLJJJLIIL = CommonAdDataBaseUtils.LJJJLIIL(this.a);
        Aweme aweme = this.a;
        if (aweme != null) {
            zIsAd = aweme.isAd();
        } else {
            zIsAd = false;
        }
        if ((zIsAd || !zLJJJLIIL) && ((mAweme = getMAweme()) == null || !mAweme.isWithPromotionalMusic())) {
            return false;
        }
        return true;
    }

    public final void setMAdViewController(C21615119bm c21615119bm) {
        this.l = c21615119bm;
    }

    public final void setMMusicTitleClick(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "<set-?>");
        this.f3251m = onClickListener;
    }

    @Override // X.AbstractC1347520l3r, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.BaseVideoMusicLayout", "com_ss_android_ugc_aweme_interaction_barrage_widget_BaseVideoMusicLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC1347500l3p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1347500l3p(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3251m = new ACListenerS40S0200000_28(this, context, 12);
    }
}
