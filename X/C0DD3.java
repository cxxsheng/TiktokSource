package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatButton;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.IBuyButtonProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use ProductFlowCardBuyButton instead")
/* renamed from: X.0DD3, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DD3 extends AppCompatButton implements IBuyButtonProxy {
    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public int getBuyButtonActivityType() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public Button getView() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DD3(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public final void bind(PromotionProductStruct promotion) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public void setRadius(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.ProductFeedBuyButton", "com_bytedance_android_shopping_feed_view_ProductFeedBuyButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
