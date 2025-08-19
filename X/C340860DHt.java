package X;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C340860DHt extends FrameLayout {
    public C0DKC a;
    public C0DE8 b;

    public final C0DE8 getAnchorInflowFeedItem() {
        return this.b;
    }

    public final C0DKC getHeaderNode() {
        return this.a;
    }

    public final void setAnchorInflowFeedItem(C0DE8 c0de8) {
        this.b = c0de8;
    }

    public final void setHeaderNode(C0DKC c0dkc) {
        this.a = c0dkc;
    }

    public void LIZ(C0DE8 anchorInflowFeedItem) {
        C0DKC c0dkcLJII;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        C0DHV c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ != null) {
            c0dkcLJII = c0dhvLJIIIIZZ.LJII();
        } else {
            c0dkcLJII = null;
        }
        this.a = c0dkcLJII;
        this.b = anchorInflowFeedItem;
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.HeaderNodeView", "com_bytedance_android_shopping_feed_resourcecard_view_HeaderNodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C340860DHt(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        float f = 12;
        setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
    }
}
