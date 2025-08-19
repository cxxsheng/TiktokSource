package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Clz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327560Clz extends C331970Ct6 {
    public Function0<Integer> h;

    public final Function0<Integer> getCoverAreaHeight() {
        return this.h;
    }

    public final boolean LJFF() {
        RecyclerView rvTop;
        RecyclerView rvTop2 = getRvTop();
        if ((rvTop2 == null || !rvTop2.canScrollVertically(1)) && ((rvTop = getRvTop()) == null || !rvTop.canScrollVertically(-1))) {
            return false;
        }
        return true;
    }

    public final int getMainFeedDefaultVisibleHeight() {
        int height;
        RecyclerView rvTop = getRvTop();
        int iIntValue = 0;
        if (rvTop != null) {
            height = rvTop.getHeight();
        } else {
            height = 0;
        }
        Function0<Integer> function0 = this.h;
        if (function0 != null) {
            iIntValue = function0.invoke().intValue();
        }
        return height - iIntValue;
    }

    public final void setCoverAreaHeight(Function0<Integer> function0) {
        this.h = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C327560Clz(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C331970Ct6, androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.wid.PdpNestedScrollView", "com_bytedance_android_shopping_anchorv4_widgets_PdpNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
