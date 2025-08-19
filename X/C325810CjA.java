package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundLinearlayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.list.slice.elements.oftenbuy.OrderListOftenBuyRecyclerView;
import com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.OftenShopPullLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325810CjA extends SlcRoundLinearlayout {
    public Map<Integer, View> a;

    public final OrderListOftenBuyRecyclerView getRecyclerView() {
        return (OrderListOftenBuyRecyclerView) LIZIZ(R.id.shy);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final View LIZIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundLinearlayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.lis.sl.ele.oftenbuy.OrderListSlcOftenBuyElementView", "com_bytedance_android_shopping_orderlist_list_slice_elements_oftenbuy_OrderListSlcOftenBuyElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C325810CjA(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d2761, this, true);
        ((OftenShopPullLayout) LIZIZ(R.id.sh0)).setEasyPullListener(new C0E2P() { // from class: X.0CjB
            public float LIZ;

            @Override // X.C0E2P
            public final void LIZIZ() {
            }

            @Override // X.C0E2P
            public final void LIZJ() {
            }

            @Override // X.C0E2P
            public final void LIZ() {
                ISlcViewManager slcViewManager;
                if (this.LIZ > 0.95f && (slcViewManager = SlcViewExtensionsKt.getSlcViewManager(this.LIZIZ)) != null) {
                    slcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction("showMore", null), this.LIZIZ, slcViewManager.getDataCtx(), null);
                }
                this.LIZ = 0.0f;
            }

            @Override // X.C0E2P
            public final void LIZLLL(float f) {
                this.LIZ = f;
                if (f > 0.95f) {
                    ((ImageView) this.LIZIZ.LIZIZ(R.id.shz)).setImageResource(R.drawable.__res_0x7f084b0e);
                    ((TextView) this.LIZIZ.LIZIZ(R.id.sh1)).setText("释放加载");
                } else {
                    ((ImageView) this.LIZIZ.LIZIZ(R.id.shz)).setImageResource(R.drawable.__res_0x7f084b0d);
                    ((TextView) this.LIZIZ.LIZIZ(R.id.sh1)).setText("查看更多");
                }
            }
        });
    }
}
