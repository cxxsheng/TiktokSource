package X;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.widget.InFlowPriceViewV0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339930DEe extends FrameLayout {
    public final ViewGroup a;
    public final TextView b;
    public C339950DEg c;
    public InFlowPriceViewV0 d;
    public C339960DEh e;
    public C0DJV f;
    public Integer g;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.InFlowPriceAreaView", "com_bytedance_android_shopping_feed_widget_InFlowPriceAreaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C339930DEe(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dd8, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dd8, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.um3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ut1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = textView;
        C0D55.LIZJ(textView, 2, 13.0f);
    }

    public final void setStyle(int i) {
        InFlowPriceViewV0 inFlowPriceViewV0;
        C339950DEg c339950DEg;
        C0DJV c0djv;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        this.g = Integer.valueOf(i);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        if (C337190D3q.LIZ()) {
                            View view = ShoppingAsyncCacheInflater.Companion.get(context).getView("ec_inflow_full_price_view_v2", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DFv
                                @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                                public final View createView(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    return new C0DJV(activity);
                                }
                            });
                            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.InFlowPriceViewV2");
                            c0djv = (C0DJV) view;
                        } else {
                            c0djv = new C0DJV(context);
                        }
                        this.f = c0djv;
                        if (c0djv != null) {
                            C048J.LIZIZ(this.a, c0djv);
                            return;
                        }
                        return;
                    }
                    return;
                }
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C339960DEh c339960DEh = new C339960DEh(context2);
                C048J.LIZIZ(this.a, c339960DEh);
                this.e = c339960DEh;
                return;
            }
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            if (C337190D3q.LIZ()) {
                View view2 = ShoppingAsyncCacheInflater.Companion.get(context3).getView("ec_inflow_card_price_view_v1", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DFu
                    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                    public final View createView(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        return new C339950DEg(activity);
                    }
                });
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.InFlowPriceViewV1");
                c339950DEg = (C339950DEg) view2;
            } else {
                c339950DEg = new C339950DEg(context3);
            }
            this.c = c339950DEg;
            if (c339950DEg == null) {
                return;
            }
            C048J.LIZIZ(this.a, c339950DEg);
            return;
        }
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        if (C337190D3q.LIZ()) {
            View view3 = ShoppingAsyncCacheInflater.Companion.get(context4).getView("ec_inflow_card_price_view_v0", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DFt
                @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                public final View createView(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return new InFlowPriceViewV0(activity);
                }
            });
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.InFlowPriceViewV0");
            inFlowPriceViewV0 = (InFlowPriceViewV0) view3;
        } else {
            inFlowPriceViewV0 = new InFlowPriceViewV0(context4);
        }
        this.d = inFlowPriceViewV0;
        if (inFlowPriceViewV0 == null) {
            return;
        }
        C048J.LIZIZ(this.a, inFlowPriceViewV0);
    }
}
