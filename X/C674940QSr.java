package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0QSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674940QSr extends AbstractC839410Wpc {
    @Override // X.AbstractC839410Wpc
    public final void LIZJ() {
    }

    @Override // X.AbstractC839410Wpc
    public final void LIZIZ() {
        if (getItemViews().size() > 6) {
            setScrollViewHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 340, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            setScrollViewHeight(-2);
        }
    }

    public final int getSelectedItem() {
        int i = 0;
        for (Object obj : getItemViews()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((C810660VkL) obj).D1()) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // X.AbstractC839410Wpc, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.v.CustomSingleSelectionPanelView", "com_ss_android_ugc_aweme_c2feed_view_CustomSingleSelectionPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C674940QSr(int i, Context context, Boolean bool) {
        super(i, context, null, bool, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
