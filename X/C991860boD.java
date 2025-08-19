package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.opt.NearbyFeedEmptyScene;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0boD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991860boD extends AbstractC2287641EZj implements InterfaceC2287851Ea4 {
    public final NearbyPageType d;
    public final DoubleColorBallAnimationView e;
    public final TextView f;
    public final TextView g;
    public Runnable h;
    public boolean i;

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout refreshLayout, boolean z) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public View getView() {
        return this;
    }

    public final Runnable getListenerTask() {
        return this.h;
    }

    public final NearbyPageType getPageType() {
        return this.d;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public C2287831Ea2 getSpinnerStyle() {
        C2287831Ea2 Translate = C2287831Ea2.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    public final void setListenerTask(Runnable runnable) {
        this.h = runnable;
    }

    public final void setLoading(boolean z) {
        this.i = z;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287851Ea4
    public final boolean LIZIZ(boolean z) {
        if (z) {
            this.e.setVisibility(8);
            this.f.setVisibility(8);
            UtilityKotlinExtentionsKt.LJIL(this.g);
            new C991900boH(this.d).LIZ(NearbyFeedEmptyScene.BOTTOM_DISPLAY);
            return z;
        }
        this.e.setVisibility(0);
        if (this.d == NearbyPageType.TAB_NEARBY) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
        }
        this.g.setVisibility(8);
        return z;
    }

    @Override // X.AbstractC2287641EZj, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.v.NearbyC2FeedFooter", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_view_NearbyC2FeedFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C991860boD(Context context, NearbyPageType pageType) throws Throwable {
        View viewLJIIIZ;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.d = pageType;
        if (NearbyC2MultiTabOptExperiment.LJ(pageType) && (viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d2697, context, "homepage_groupon")) != null) {
            addView(viewLJIIIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NearbyC2FeedFooter c2: ");
            sb.append(viewLJIIIZ);
            StringBuilderCache.release(sb);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2697, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fp0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2q6_res_0x7f0ababe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2q7_res_0x7f0ababf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.b = C2287831Ea2.LIZJ;
        if (pageType == NearbyPageType.TAB_NEARBY) {
            textView.setVisibility(8);
        }
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        this.e.startAnimate();
        NearbyPageType pageType = this.d;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(pageType));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_dual_show_loadmore", mapBuilder);
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        super.LJIILLIIL(refreshLayout, oldState, newState);
        if (newState == RefreshState.None) {
            Runnable runnable = this.h;
            if (runnable != null) {
                runnable.run();
            }
            this.h = null;
            this.i = false;
            return;
        }
        if (newState != RefreshState.LoadFinish) {
            return;
        }
        this.i = true;
    }
}
