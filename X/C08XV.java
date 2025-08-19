package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08XV, reason: invalid class name */
/* loaded from: classes45.dex */
public class C08XV<T extends View> extends LinearLayout {
    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.lis7.ecc9", "com_bytedance_android_livesdk_livecommerce_iron_listheader_ECCacheItemLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08XV(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(int i, C08XW<T> itemViewHelper) {
        Intrinsics.checkNotNullParameter(itemViewHelper, "itemViewHelper");
        try {
            if (i == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                setVisibility(8);
                return;
            }
            setVisibility(0);
            int childCount = getChildCount();
            int iMax = Math.max(childCount, i);
            for (int i2 = 0; i2 < iMax; i2++) {
                if (i2 < childCount && i2 < i) {
                    View childAt = getChildAt(i2);
                    if (childAt != null) {
                        childAt.setVisibility(0);
                    }
                    View childAt2 = getChildAt(i2);
                    if (!(childAt2 instanceof View)) {
                        childAt2 = null;
                    }
                    itemViewHelper.LIZIZ(i2, childAt2);
                } else if (i <= i2 && i2 < childCount) {
                    View childAt3 = getChildAt(i2);
                    if (childAt3 != null) {
                        childAt3.setVisibility(8);
                    }
                } else if (childCount <= i2 && i2 < i) {
                    View viewLIZ = itemViewHelper.LIZ();
                    itemViewHelper.LIZIZ(i2, viewLIZ);
                    addView(viewLIZ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.lis7.ecc9", "reflay", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08XV(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
