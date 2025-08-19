package com.bytedance.android.live.liveinteract.feed;

import X.C0XNL;
import X.C666250Py0;
import X.C666520PyR;
import X.C666830Pyw;
import X.C668640Q4l;
import X.InterfaceC668580Q4f;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.liveinteract.feed.MultiLinkGameFeedView;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.feed.datamerge.LinkMicGameFeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class MultiLinkGameFeedView extends CommonMultiLinkFeedView {
    public boolean V;

    @Override // com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView, androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return LJJIJL();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onAttachedToWindow();
        View rootView = getRootView();
        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4ju_res_0x7f0ac635)) != null) {
            ALogger.i("MultiLinkGameFeedView", "show videoTalkCover");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onDetachedFromWindow();
        View rootView = getRootView();
        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4ju_res_0x7f0ac635)) != null) {
            ALogger.i("MultiLinkGameFeedView", "hide videoTalkCover");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView
    public final FeedViewWindowListHelper LJJIZ(LinkWindowLayoutConfig layoutConfig) {
        int size;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        List<C666830Pyw> listLJIIIIZZ = layoutConfig.LJIIIIZZ();
        int size2 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        List<C668640Q4l> listLJIIJJI = layoutConfig.LJIIJJI();
        if (listLJIIJJI != null) {
            size2 = listLJIIJJI.size();
        }
        return new LinkMicGameFeedViewWindowListHelper(getMRoom(), layoutConfig, new C666250Py0(size + size2), getFeedViewDataMergeCenter(), new ALambdaS846S0100000_15(this, 163));
    }

    @Override // com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.f.MultiLinkGameFeedView", "com_bytedance_android_live_liveinteract_feed_MultiLinkGameFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onSeiUpdated(SeiAppData seiAppData) throws JSONException {
        boolean z;
        super.onSeiUpdated(seiAppData);
        if (seiAppData.getPositionStashStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.V) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSeiUpdated, isMicSeatStash change from ");
            sb.append(this.V);
            sb.append(" to ");
            sb.append(z);
            sb.append(", status: ");
            sb.append(seiAppData.getPositionStashStatus());
            ALogger.i("MultiLinkGameFeedView", StringBuilderCache.release(sb));
            this.V = z;
            C666520PyR.LIZ(z, getContainerWidth(), getContainerHeight(), new InterfaceC668580Q4f() { // from class: X.0Q8I
                @Override // X.InterfaceC668580Q4f
                public final void LIZ(C668770Q4y request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    ALogger.e("MultiLinkGameFeedView", "onSeiUpdated loadLayoutConfig onFailed ");
                }

                @Override // X.InterfaceC668580Q4f
                public final void LIZIZ(C668770Q4y request, final C304500Bpt response) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    ALogger.i("MultiLinkGameFeedView", "onSeiUpdated loadLayoutConfig success ");
                    final MultiLinkGameFeedView multiLinkGameFeedView = this.LIZ;
                    MainThreadPostUtils.LJ(new Runnable() { // from class: X.0Q8L
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            multiLinkGameFeedView.LJJIIZI(response.LIZ);
                            FeedViewWindowListHelper windowListHepler = multiLinkGameFeedView.getWindowListHepler();
                            if (windowListHepler != null) {
                                windowListHepler.LJIILLIIL();
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView
    public final void LJJIIJZLJL(final int i, final int i2) {
        if (getHasAdjustWindowUI()) {
            return;
        }
        setHasAdjustWindowUI(true);
        C666520PyR.LIZ(this.V, getContainerWidth(), getContainerHeight(), new InterfaceC668580Q4f() { // from class: X.0Q8B
            @Override // X.InterfaceC668580Q4f
            public final void LIZ(C668770Q4y request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ALogger.e("MultiLinkGameFeedView", "tryAdjustWindowUI loadLayoutConfig onFailed");
            }

            @Override // X.InterfaceC668580Q4f
            public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                ALogger.i("MultiLinkGameFeedView", "tryAdjustWindowUI loadLayoutConfig success");
                this.LIZ.LJIJJ(i, i2, 0, response.LIZ);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkGameFeedView(Context context, SeiAppData seiAppData, int i, int i2, int i3) {
        boolean z;
        super(context, i, i2, i3, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
        if (seiAppData.getPositionStashStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, isCurrentMicSeatStash: ");
        sb.append(this.V);
        ALogger.i("MultiLinkGameFeedView", StringBuilderCache.release(sb));
    }
}
