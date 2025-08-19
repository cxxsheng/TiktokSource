package Y;

import X.AbstractC20207713vM;
import X.AbstractC2206581BHp;
import X.C03W1;
import X.C0ME7;
import X.C0RFP;
import X.C1288590jWo;
import X.C1682640tmN;
import X.C1AHQ;
import X.C1AN2;
import X.C1AN5;
import X.C1B63;
import X.C1B6K;
import X.C1B8B;
import X.C1B8F;
import X.C1B8W;
import X.C1B8Z;
import X.C1BBR;
import X.C1BBY;
import X.C20207613vL;
import X.C21331418Td;
import X.C2179271AAo;
import X.C2180821AGn;
import X.C2198751Auk;
import X.C2203631B6g;
import X.C2203671B6k;
import X.C2204291B8u;
import X.C2206511BHi;
import X.C2206531BHk;
import X.C2206601BHr;
import X.C2206611BHs;
import X.C2206681BHz;
import X.C704502iG;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.MotionEventCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchBeat;
import com.ss.android.ugc.aweme.c2feed.helper.FallFeedChunkPreloader;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.PreloadAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2PrefetchComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.VideoPreloadComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.VideoPreloadComponentV2;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecBackBtnAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecBackBtnExp;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.FloatSideBarPresenter;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.SelectedBtnComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming;
import com.ss.android.ugc.aweme.miniluna.collection.MDLunaOtherCollectFragment;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsDelegate;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.LyricsViewController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LongLyricsRecyclerView;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.MLVideoPublishActionComponent;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.PreloadTriggerType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MediaPreloadComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.TheFirstRefreshComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.feature.FeatureProviderComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.PublishInsertComponent;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.xsearch.searchlist.infinite.XSearchInfiniteList;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ASListenerS32S0100000_46 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 1:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$14(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$15(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrollStateChanged$16(this, recyclerView, i);
                break;
            case 18:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 19:
                onScrollStateChanged$17(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 13:
            case 14:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 6:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 11:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 15:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 16:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 18:
                onScrolled$9(this, recyclerView, i, i2);
                break;
            case 19:
                onScrolled$10(this, recyclerView, i, i2);
                break;
        }
    }

    public final void LLJJIJIL$0(RecyclerView recyclerView) {
        C2206511BHi c2206511BHi;
        MutableLiveData<AbstractC2206581BHp> mutableLiveData;
        MutableLiveData<AbstractC2206581BHp> mutableLiveData2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        SelectedBtnComponent selectedBtnComponent = (SelectedBtnComponent) this.l0;
        if (selectedBtnComponent.q) {
            return;
        }
        C2RecBackBtnExp c2RecBackBtnExp = C2RecBackBtnAnimExp.LIZ;
        String str = selectedBtnComponent.s;
        if (str == null) {
            str = "";
        }
        boolean z = !C2RecBackBtnAnimExp.LIZJ(str);
        if (!recyclerView.canScrollVertically(-1)) {
            ((SelectedBtnComponent) this.l0).h = 0;
        }
        SelectedBtnComponent selectedBtnComponent2 = (SelectedBtnComponent) this.l0;
        if (selectedBtnComponent2.h > ((Number) selectedBtnComponent2.i.getValue()).intValue()) {
            C2206511BHi c2206511BHi2 = ((SelectedBtnComponent) this.l0).f;
            if (c2206511BHi2 != null && System.currentTimeMillis() - c2206511BHi2.LJ >= 500) {
                AbstractC2206581BHp abstractC2206581BHp = c2206511BHi2.LIZLLL;
                C2206611BHs c2206611BHs = C2206611BHs.LIZ;
                if (!Intrinsics.areEqual(abstractC2206581BHp, c2206611BHs)) {
                    c2206511BHi2.LIZLLL = c2206611BHs;
                    c2206511BHi2.LIZIZ(c2206511BHi2.LIZ, c2206511BHi2.LIZIZ);
                    C2206531BHk c2206531BHk = c2206511BHi2.LIZJ;
                    if (c2206531BHk != null && (mutableLiveData2 = c2206531BHk.d) != null) {
                        IMExtKt.setValueSafely(mutableLiveData2, c2206611BHs);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!z || (c2206511BHi = ((SelectedBtnComponent) this.l0).f) == null || System.currentTimeMillis() - c2206511BHi.LJ < 500) {
            return;
        }
        AbstractC2206581BHp abstractC2206581BHp2 = c2206511BHi.LIZLLL;
        C2206601BHr c2206601BHr = C2206601BHr.LIZ;
        if (Intrinsics.areEqual(abstractC2206581BHp2, c2206601BHr)) {
            return;
        }
        c2206511BHi.LIZLLL = c2206601BHr;
        c2206511BHi.LIZIZ(c2206511BHi.LIZIZ, c2206511BHi.LIZ);
        C2206531BHk c2206531BHk2 = c2206511BHi.LIZJ;
        if (c2206531BHk2 == null || (mutableLiveData = c2206531BHk2.d) == null) {
            return;
        }
        IMExtKt.setValueSafely(mutableLiveData, c2206601BHr);
    }

    public ASListenerS32S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$5(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            aSListenerS32S0100000_46.LLJJIJIL$0(recyclerView);
        }
    }

    public static final void onScrollStateChanged$10(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        MLVideoPublishActionComponent mLVideoPublishActionComponent;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (function0 = (mLVideoPublishActionComponent = (MLVideoPublishActionComponent) aSListenerS32S0100000_46.l0).e) != null) {
            mLVideoPublishActionComponent.LJJ(function0);
        }
    }

    public static final void onScrollStateChanged$13(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            PacKTiming.LIZJ((PacKTiming) ((FeatureProviderComponent) aSListenerS32S0100000_46.l0).e.getValue());
        }
    }

    public static final void onScrollStateChanged$14(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        PublishInsertComponent publishInsertComponent;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (function0 = (publishInsertComponent = (PublishInsertComponent) aSListenerS32S0100000_46.l0).e) != null) {
            publishInsertComponent.LJJIIJZLJL(function0);
        }
    }

    public static final void onScrollStateChanged$17(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1B8B c1b8b = (C1B8B) aSListenerS32S0100000_46.l0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        c1b8b.LIZJ = z;
    }

    public static final void onScrollStateChanged$0(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        OScrollStateHelper oScrollStateHelperLJIIJJI;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((C704502iG) C2PrefetchBeat.LIZJ.getValue()).LIZJ();
            C1B63 c1b63 = ((C2PrefetchComponent) aSListenerS32S0100000_46.l0).LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (oScrollStateHelperLJIIJJI = c1b63.LJIIJJI()) != null) {
                ((ArrayList) oScrollStateHelperLJIIJJI.f11462t).remove(aSListenerS32S0100000_46);
            }
        }
    }

    public static final void onScrollStateChanged$12(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        TheFirstRefreshComponent.i = i;
        ((TheFirstRefreshComponent) aSListenerS32S0100000_46.l0).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged V2, newState: ");
        sb.append(i);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
    }

    public static final void onScrollStateChanged$6(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            MDCollectFragment mDCollectFragment = (MDCollectFragment) aSListenerS32S0100000_46.l0;
            if (mDCollectFragment.f9588t == null) {
                mDCollectFragment.f9588t = new C1288590jWo("dsp_scroll");
            }
            C1288590jWo c1288590jWo = ((MDCollectFragment) aSListenerS32S0100000_46.l0).f9588t;
            if (c1288590jWo != null) {
                c1288590jWo.LIZ();
                return;
            }
            return;
        }
        C1288590jWo c1288590jWo2 = ((MDCollectFragment) aSListenerS32S0100000_46.l0).f9588t;
        if (c1288590jWo2 == null) {
            return;
        }
        c1288590jWo2.LIZIZ();
    }

    public static final void onScrollStateChanged$7(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            MDLunaOtherCollectFragment mDLunaOtherCollectFragment = (MDLunaOtherCollectFragment) aSListenerS32S0100000_46.l0;
            if (mDLunaOtherCollectFragment.u == null) {
                mDLunaOtherCollectFragment.u = new C1288590jWo("dsp_scroll");
            }
            C1288590jWo c1288590jWo = ((MDLunaOtherCollectFragment) aSListenerS32S0100000_46.l0).u;
            if (c1288590jWo != null) {
                c1288590jWo.LIZ();
                return;
            }
            return;
        }
        C1288590jWo c1288590jWo2 = ((MDLunaOtherCollectFragment) aSListenerS32S0100000_46.l0).u;
        if (c1288590jWo2 == null) {
            return;
        }
        c1288590jWo2.LIZIZ();
    }

    public static final void onScrollStateChanged$8(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        C2198751Auk c2198751Auk;
        LyricsViewController lyricsViewController;
        LongLyricsRecyclerView longLyricsRecyclerView;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        IndicatorAndLyricsDelegate indicatorAndLyricsDelegate = (IndicatorAndLyricsDelegate) aSListenerS32S0100000_46.l0;
        indicatorAndLyricsDelegate.LIZLLL(Integer.valueOf(i));
        if (i == 0 && (c2198751Auk = indicatorAndLyricsDelegate.LJ) != null && (lyricsViewController = c2198751Auk.LIZ) != null) {
            LongLyricsRecyclerView longLyricsRecyclerView2 = lyricsViewController.LIZJ;
            if ((longLyricsRecyclerView2 == null || !longLyricsRecyclerView2.c) && (longLyricsRecyclerView = lyricsViewController.LIZJ) != null && longLyricsRecyclerView.getScrollState() == 0 && (numLIZ = lyricsViewController.LIZ()) != null) {
                lyricsViewController.LJ(numLIZ.intValue(), false);
            }
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS32S0100000_46 aSListenerS32S0100000_46, final RecyclerView recyclerView, int i) {
        C2203671B6k c2203671B6k;
        View view;
        SmartRefreshLayout smartRefreshLayout;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        final C2203631B6g c2203631B6g = (C2203631B6g) aSListenerS32S0100000_46.l0;
        if (!c2203631B6g.d && (c2203671B6k = c2203631B6g.b) != null && (view = c2203671B6k.LIZ) != null) {
            ViewParent parent = view.getParent();
            C2Feed c2FeedLIZLLL = c2203631B6g.LIZLLL();
            if (c2FeedLIZLLL != null) {
                smartRefreshLayout = c2FeedLIZLLL.f;
            } else {
                smartRefreshLayout = null;
            }
            if (Intrinsics.areEqual(parent, smartRefreshLayout) && i == 0) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1B6i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (recyclerView.computeVerticalScrollOffset() == 0) {
                            c2203631B6g.LJJIFFI();
                        }
                    }
                });
            }
        }
    }

    public static final void onScrollStateChanged$11(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            MediaPreloadComponent mediaPreloadComponent = (MediaPreloadComponent) aSListenerS32S0100000_46.l0;
            C1B6K c1b6k = mediaPreloadComponent.d;
            if (c1b6k != null) {
                ItemImgDisplayManager.LJ(false);
                TimonTransmit.android_view_View_removeCallbacks(recyclerView, c1b6k);
                mediaPreloadComponent.d = null;
            }
            if (ItemImgDisplayManager.LIZ()) {
                ItemImgDisplayManager.LJIIIZ(PreloadTriggerType.Idle);
                return;
            } else {
                ((MediaPreloadComponent) aSListenerS32S0100000_46.l0).LJJIIJZLJL();
                return;
            }
        }
        if (!MLScrollPreloadAllCardVideoExperiments.LIZ()) {
            return;
        }
        ((MediaPreloadComponent) aSListenerS32S0100000_46.l0).LJIILIIL().M70(new PreloadAction(PreloadAction.ActionType.CANCEL_PRELOAD), IDispatcher.EventType.NONE);
    }

    public static final void onScrollStateChanged$15(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        OScrollStateHelper oScrollStateHelper = (OScrollStateHelper) aSListenerS32S0100000_46.l0;
        oScrollStateHelper.g = i;
        oScrollStateHelper.y = 0;
        if (i == 0) {
            oScrollStateHelper.LJ(CardContextState.TriggerReason.SCROLL);
        }
        OScrollStateHelper oScrollStateHelper2 = (OScrollStateHelper) aSListenerS32S0100000_46.l0;
        if (oScrollStateHelper2.k && i == 2) {
            oScrollStateHelper2.LJ(CardContextState.TriggerReason.SCROLL);
        }
        Iterator<RecyclerView.OnScrollListener> it = ((OScrollStateHelper) aSListenerS32S0100000_46.l0).f11462t.iterator();
        while (it.hasNext()) {
            it.next().onScrollStateChanged(recyclerView, i);
        }
        if (i == 0) {
            ((OScrollStateHelper) aSListenerS32S0100000_46.l0).h = OScrollStateHelper.ScrollDirection.NONE;
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        FloatSideBarPresenter floatSideBarPresenter;
        C1682640tmN c1682640tmN;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        FloatSideBarPresenter floatSideBarPresenter2 = (FloatSideBarPresenter) aSListenerS32S0100000_46.l0;
        if (floatSideBarPresenter2.a == null) {
            return;
        }
        C2206681BHz value = floatSideBarPresenter2.U().g.getValue();
        if (value == null) {
            value = new C2206681BHz(0);
        }
        if (i == 1 && (c1682640tmN = (floatSideBarPresenter = (FloatSideBarPresenter) aSListenerS32S0100000_46.l0).a) != null && c1682640tmN.LIZIZ && value.LIZIZ && !value.LIZ) {
            value.LIZ = true;
            floatSideBarPresenter.U().g.setValue(value);
        }
    }

    public static final void onScrollStateChanged$16(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        if (i == 1) {
            C1AN2 c1an2 = (C1AN2) aSListenerS32S0100000_46.l0;
            c1an2.LJII(c1an2.i.getStartX() + C0RFP.LIZJ, false);
            C1AN2 c1an22 = (C1AN2) aSListenerS32S0100000_46.l0;
            c1an22.b1 = true;
            c1an22.i.setEnabled(false);
            ((C1AN2) aSListenerS32S0100000_46.l0).h.setEnabled(false);
        } else if (i == 0) {
            ((C1AN2) aSListenerS32S0100000_46.l0).setFocusOnMode(false);
            ((C1AN2) aSListenerS32S0100000_46.l0).i.setEnabled(true);
            ((C1AN2) aSListenerS32S0100000_46.l0).h.setEnabled(true);
            C1AN2 c1an23 = (C1AN2) aSListenerS32S0100000_46.l0;
            if (c1an23.b1) {
                c1an23.s.l.setValue(null);
                C1AN2 c1an24 = (C1AN2) aSListenerS32S0100000_46.l0;
                c1an24.b1 = false;
                if (c1an24.s.bl1().size() > 8) {
                    ((C1AN2) aSListenerS32S0100000_46.l0).x1.LIZJ();
                }
            } else {
                if (c1an23.getLayoutManager().findFirstCompletelyVisibleItemPosition() == 0) {
                    C1AN2 c1an25 = (C1AN2) aSListenerS32S0100000_46.l0;
                    c1an25.U = 0L;
                    c1an25.W = c1an25.V - 0;
                    c1an25.s.gl1(0.0f);
                }
                if (((C1AN2) aSListenerS32S0100000_46.l0).getLayoutManager().findLastCompletelyVisibleItemPosition() == ((C1AN2) aSListenerS32S0100000_46.l0).getFrameAdapter().getItemCount() - 1) {
                    C1AN2 c1an26 = (C1AN2) aSListenerS32S0100000_46.l0;
                    long j = c1an26.T;
                    c1an26.V = j;
                    c1an26.W = j - c1an26.U;
                    c1an26.s.gl1(0.0f);
                }
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$2(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        AbstractC20207713vM abstractC20207713vMLJIIJ;
        C20207613vL c20207613vL;
        C2Feed c2FeedLJJIIJZLJL;
        AbstractC20207713vM abstractC20207713vMLJIIJ2;
        C20207613vL c20207613vL2;
        C2Feed c2FeedLJJIIJZLJL2;
        AbstractC20207713vM abstractC20207713vMLJIIJ3;
        C20207613vL c20207613vL3;
        C2Feed c2FeedLJJIIJZLJL3;
        AbstractC20207713vM abstractC20207713vMLJIIJ4;
        C20207613vL c20207613vL4;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            FallFeedChunkPreloader fallFeedChunkPreloader = (FallFeedChunkPreloader) ((VideoPreloadComponent) aSListenerS32S0100000_46.l0).d.getValue();
            if (fallFeedChunkPreloader != null) {
                fallFeedChunkPreloader.LJIIIZ = true;
            }
            C2Feed c2FeedLJJIIJZLJL4 = ((VideoPreloadComponent) aSListenerS32S0100000_46.l0).LJJIIJZLJL();
            if (c2FeedLJJIIJZLJL4 != null && (abstractC20207713vMLJIIJ3 = c2FeedLJJIIJZLJL4.LJIIJ()) != null && (c20207613vL3 = abstractC20207713vMLJIIJ3.LIZIZ) != null && c20207613vL3.LIZLLL() && (c2FeedLJJIIJZLJL3 = ((VideoPreloadComponent) aSListenerS32S0100000_46.l0).LJJIIJZLJL()) != null && (abstractC20207713vMLJIIJ4 = c2FeedLJJIIJZLJL3.LJIIJ()) != null && (c20207613vL4 = abstractC20207713vMLJIIJ4.LIZIZ) != null && (c20207613vL4.LJIIIIZZ() & 1) == 1) {
                VideoPreloadComponent videoPreloadComponent = (VideoPreloadComponent) aSListenerS32S0100000_46.l0;
                if (videoPreloadComponent.e) {
                    return;
                }
                videoPreloadComponent.LJJIJ();
                return;
            }
            return;
        }
        C2Feed c2FeedLJJIIJZLJL5 = ((VideoPreloadComponent) aSListenerS32S0100000_46.l0).LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL5 != null && (abstractC20207713vMLJIIJ = c2FeedLJJIIJZLJL5.LJIIJ()) != null && (c20207613vL = abstractC20207713vMLJIIJ.LIZIZ) != null && c20207613vL.LIZLLL() && (c2FeedLJJIIJZLJL = ((VideoPreloadComponent) aSListenerS32S0100000_46.l0).LJJIIJZLJL()) != null && (abstractC20207713vMLJIIJ2 = c2FeedLJJIIJZLJL.LJIIJ()) != null && (c20207613vL2 = abstractC20207713vMLJIIJ2.LIZIZ) != null && c20207613vL2.LIZ() && (c2FeedLJJIIJZLJL2 = ((VideoPreloadComponent) aSListenerS32S0100000_46.l0).LJJIIJZLJL()) != null) {
            c2FeedLJJIIJZLJL2.LIZLLL();
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        AbstractC20207713vM abstractC20207713vMLJIIJ;
        C20207613vL c20207613vL;
        C2Feed c2FeedLJJIIJZLJL;
        AbstractC20207713vM abstractC20207713vMLJIIJ2;
        C20207613vL c20207613vL2;
        C2Feed c2FeedLJJIIJZLJL2;
        AbstractC20207713vM abstractC20207713vMLJIIJ3;
        C20207613vL c20207613vL3;
        C2Feed c2FeedLJJIIJZLJL3;
        AbstractC20207713vM abstractC20207713vMLJIIJ4;
        C20207613vL c20207613vL4;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            C2Feed c2FeedLJJIIJZLJL4 = ((VideoPreloadComponentV2) aSListenerS32S0100000_46.l0).LJJIIJZLJL();
            if (c2FeedLJJIIJZLJL4 == null || (abstractC20207713vMLJIIJ3 = c2FeedLJJIIJZLJL4.LJIIJ()) == null || (c20207613vL3 = abstractC20207713vMLJIIJ3.LIZIZ) == null || !c20207613vL3.LIZLLL() || (c2FeedLJJIIJZLJL3 = ((VideoPreloadComponentV2) aSListenerS32S0100000_46.l0).LJJIIJZLJL()) == null || (abstractC20207713vMLJIIJ4 = c2FeedLJJIIJZLJL3.LJIIJ()) == null || (c20207613vL4 = abstractC20207713vMLJIIJ4.LIZIZ) == null || (c20207613vL4.LJIIIIZZ() & 1) != 1 || ((VideoPreloadComponentV2) aSListenerS32S0100000_46.l0).LJIILIIL().y31().LJI) {
                return;
            }
            ((VideoPreloadComponentV2) aSListenerS32S0100000_46.l0).LJJIIZI();
            return;
        }
        C2Feed c2FeedLJJIIJZLJL5 = ((VideoPreloadComponentV2) aSListenerS32S0100000_46.l0).LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL5 != null && (abstractC20207713vMLJIIJ = c2FeedLJJIIJZLJL5.LJIIJ()) != null && (c20207613vL = abstractC20207713vMLJIIJ.LIZIZ) != null && c20207613vL.LIZLLL() && (c2FeedLJJIIJZLJL = ((VideoPreloadComponentV2) aSListenerS32S0100000_46.l0).LJJIIJZLJL()) != null && (abstractC20207713vMLJIIJ2 = c2FeedLJJIIJZLJL.LJIIJ()) != null && (c20207613vL2 = abstractC20207713vMLJIIJ2.LIZIZ) != null && c20207613vL2.LIZ() && (c2FeedLJJIIJZLJL2 = ((VideoPreloadComponentV2) aSListenerS32S0100000_46.l0).LJJIIJZLJL()) != null) {
            c2FeedLJJIIJZLJL2.LIZLLL();
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i) {
        C2Feed c2Feed;
        C2FeedConfig c2FeedConfig;
        C2FeedConfig c2FeedConfig2;
        RecyclerView recyclerView2;
        final List<String> list;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            C1BBY ctx = C1BBR.LJII((C2FeedComponent) aSListenerS32S0100000_46.l0);
            C1B63 c1b63 = ((C2FeedComponent) aSListenerS32S0100000_46.l0).LJIILIIL().getViewContext().LIZ;
            if (c1b63 == null || (list = c1b63.LJIIIZ()) == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(list, "list");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C1BBR.LIZIZ(eventMapBuilderNewBuilder, ctx);
            eventMapBuilderNewBuilder.appendParam("gid_list", list);
            C1BBR.LIZLLL(eventMapBuilderNewBuilder, ctx);
            eventMapBuilderNewBuilder.appendParam(ctx.LIZ().LIZ(C2MobEventName.DUAL_SCENE_SLIDE, new C1B8Z(list) { // from class: X.1B8Y
                public final List<String> LIZ;

                {
                    Intrinsics.checkNotNullParameter(list, "gidList");
                    this.LIZ = list;
                }
            }));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dual_scene_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobSlide", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/PageMobInfo;Ljava/util/List;)V", ProfileManager.VERSION);
            if (Intrinsics.areEqual(ctx.getEventType(), C2Scene.HOMEPAGE_SQUARE.getValue())) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
                C1BBR.LIZIZ(eventMapBuilderNewBuilder2, ctx);
                eventMapBuilderNewBuilder2.appendParam("gid_list", list);
                C1BBR.LIZLLL(eventMapBuilderNewBuilder2, ctx);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_slide", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2RecommendMobSlide", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/PageMobInfo;Ljava/util/List;)V", ProfileManager.VERSION);
            }
            MLCommonService.Companion.getClass();
            IMLCommonService iMLCommonService = C03W1.LIZ;
            String str = ((C2FeedComponent) aSListenerS32S0100000_46.l0).LJJIJIIJI().f.LIZIZ;
            Object value = ((C2FeedComponent) aSListenerS32S0100000_46.l0).d.getValue();
            if (value != null && C1B8W.LIZ == null) {
                C1B8W.LIZ = new WeakReference<>(value);
            }
            iMLCommonService.onC2FeedScrollDragging(str, C1B8W.LIZIZ);
        }
        C1B8F c1b8f = null;
        if (i == 0) {
            C2Feed c2Feed2 = ((C2FeedComponent) aSListenerS32S0100000_46.l0).q;
            if (c2Feed2 != null) {
                recyclerView2 = c2Feed2.getRecyclerView();
            } else {
                recyclerView2 = null;
            }
            C0ME7.LIZJ(recyclerView2);
            MLCommonService.Companion.getClass();
            C03W1.LIZ.onC2FeedScrollIdel(null, ((C2FeedComponent) aSListenerS32S0100000_46.l0).LJJIJIIJI().f.LIZIZ);
        }
        C1B8F c1b8f2 = ((C2FeedComponent) aSListenerS32S0100000_46.l0).g;
        if (c1b8f2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageAbilityConfig");
            c1b8f2 = null;
        }
        if (c1b8f2.LJIIIIZZ) {
            C2FeedComponent c2FeedComponent = (C2FeedComponent) aSListenerS32S0100000_46.l0;
            if (c2FeedComponent.y > 0 && (c2Feed = c2FeedComponent.q) != null && (c2FeedConfig = c2Feed.b) != null && c2FeedConfig.LJI == 0) {
                C1B8F c1b8f3 = c2FeedComponent.g;
                if (c1b8f3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageAbilityConfig");
                    c1b8f3 = null;
                }
                C2179271AAo c2179271AAo = c1b8f3.LIZIZ;
                C2FeedComponent c2FeedComponent2 = (C2FeedComponent) aSListenerS32S0100000_46.l0;
                c2179271AAo.LIZIZ = c2FeedComponent2.y;
                C2Feed c2Feed3 = c2FeedComponent2.q;
                if (c2Feed3 != null && (c2FeedConfig2 = c2Feed3.b) != null) {
                    Lazy lazy = DCPadHelper.LIZ;
                    C1B8F c1b8f4 = c2FeedComponent2.g;
                    if (c1b8f4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageAbilityConfig");
                    } else {
                        c1b8f = c1b8f4;
                    }
                    int i2 = c1b8f.LIZIZ.LIZIZ;
                    if (DCPadHelper.LIZLLL()) {
                        i2 = 30;
                    } else if (((Boolean) DCPadHelper.LIZIZ.getValue()).booleanValue()) {
                        i2 = 18;
                    }
                    c2FeedConfig2.LJI = i2;
                }
                ((C2FeedComponent) aSListenerS32S0100000_46.l0).LJIILIIL().vl0().Hm0(MapsKt__MapsKt.hashMapOf(TuplesKt.to("req_from", "feed_loadmore")));
            }
        }
    }

    public static final void onScrolled$1(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((SelectedBtnComponent) aSListenerS32S0100000_46.l0).h += i2;
        aSListenerS32S0100000_46.LLJJIJIL$0(recyclerView);
    }

    public static final void onScrolled$10(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1B8B) aSListenerS32S0100000_46.l0).LIZIZ.HG();
    }

    public static final void onScrolled$4(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0) {
            MLVideoPublishActionComponent mLVideoPublishActionComponent = (MLVideoPublishActionComponent) aSListenerS32S0100000_46.l0;
            if (mLVideoPublishActionComponent.d) {
                mLVideoPublishActionComponent.c = true;
            }
        }
    }

    public static final void onScrolled$5(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
            FirstScreenCoverDisplayManager.LJIIJ(FirstScreenCoverDisplayManager.StopRecordType.Scroll);
        }
    }

    public static final void onScrolled$6(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0) {
            PublishInsertComponent publishInsertComponent = (PublishInsertComponent) aSListenerS32S0100000_46.l0;
            if (publishInsertComponent.d) {
                publishInsertComponent.c = true;
            }
        }
    }

    public static final void onScrolled$0(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.computeVerticalScrollOffset();
        ((C2180821AGn) aSListenerS32S0100000_46.l0).d.getClass();
        if (i2 > 0) {
            C1AHQ c1ahqC0 = ((C2180821AGn) aSListenerS32S0100000_46.l0).c0();
            c1ahqC0.getClass();
            c1ahqC0.l = "vertical_slide";
        }
    }

    public static final void onScrolled$3(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        View view;
        View view2;
        C2Feed c2FeedLIZLLL;
        RecyclerView recyclerView2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C2203631B6g c2203631B6g = (C2203631B6g) aSListenerS32S0100000_46.l0;
        C2203671B6k c2203671B6k = c2203631B6g.b;
        if (c2203671B6k != null && (view = c2203671B6k.LIZ) != null) {
            ViewParent parent = view.getParent();
            C2Feed c2FeedLIZLLL2 = c2203631B6g.LIZLLL();
            SmartRefreshLayout smartRefreshLayout = null;
            if (c2FeedLIZLLL2 != null) {
                smartRefreshLayout = c2FeedLIZLLL2.f;
            }
            if (Intrinsics.areEqual(parent, smartRefreshLayout)) {
                if (i2 == 0 && (c2FeedLIZLLL = c2203631B6g.LIZLLL()) != null && (recyclerView2 = c2FeedLIZLLL.getRecyclerView()) != null && (numValueOf = Integer.valueOf(recyclerView2.computeVerticalScrollOffset())) != null && numValueOf.intValue() == 0) {
                    c2203631B6g.LJJIFFI();
                    return;
                }
                int i3 = c2203631B6g.c - i2;
                c2203631B6g.c = i3;
                if (i3 > 0) {
                    c2203631B6g.c = 0;
                    return;
                }
                C2203671B6k c2203671B6k2 = c2203631B6g.b;
                if (c2203671B6k2 != null && (view2 = c2203671B6k2.LIZ) != null) {
                    view2.setTranslationY(i3);
                }
            }
        }
    }

    public static final void onScrolled$8(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        if (i == 0) {
            return;
        }
        if (((C1AN2) aSListenerS32S0100000_46.l0).p1.booleanValue()) {
            C1AN2 c1an2 = (C1AN2) aSListenerS32S0100000_46.l0;
            c1an2.getClass();
            float fAbs = Math.abs(i) * c1an2.w.LIZ;
            if (i > 0) {
                long j = (long) (c1an2.V + fAbs);
                c1an2.V = j;
                long j2 = c1an2.T;
                if (j >= j2) {
                    c1an2.V = j2;
                }
                c1an2.U = c1an2.V - c1an2.g1;
            } else {
                long j3 = (long) (c1an2.U - fAbs);
                c1an2.U = j3;
                if (j3 <= 0) {
                    c1an2.U = 0L;
                }
                c1an2.V = c1an2.U + c1an2.g1;
            }
            c1an2.LJIIL();
            c1an2.LJIIJJI();
            c1an2.LJJIL();
        } else {
            ((C1AN2) aSListenerS32S0100000_46.l0).LJI(i);
        }
        C1AN2 c1an22 = (C1AN2) aSListenerS32S0100000_46.l0;
        if (!c1an22.b1) {
            c1an22.s.gl1(c1an22.B);
            C1AN2 c1an23 = (C1AN2) aSListenerS32S0100000_46.l0;
            C1AN5 c1an5 = c1an23.y1;
            if (c1an5 != null) {
                c1an5.LIZJ(c1an23.getSelectedTime());
            }
        }
    }

    public static final void onScrolled$9(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        float width = recyclerView.getWidth() / 2.0f;
        double d = ((XSearchInfiniteList) aSListenerS32S0100000_46.l0).mMaxScale;
        float width2 = recyclerView.getWidth() * 0.6f;
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i3);
            if (Math.abs(width - ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight()) / 2.0f)) < width2) {
                numberValueOf = Double.valueOf(d - ((d - 1.0f) * new FastOutSlowInInterpolator().getInterpolation(r9 / width2)));
            } else {
                numberValueOf = Float.valueOf(1.0f);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setScaleX(numberValueOf.floatValue());
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setScaleY(numberValueOf.floatValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$2(Y.ASListenerS32S0100000_46 r6, androidx.recyclerview.widget.RecyclerView r7, int r8, int r9) {
        /*
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r7 = r6.l0
            com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsDelegate r7 = (com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsDelegate) r7
            r1 = 0
            r7.LIZLLL(r1)
            com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment r0 = r7.LIZIZ
            com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme r0 = X.C2198441AuF.LIZ(r0)
            java.lang.Integer r0 = r0.k
            if (r0 == 0) goto L55
            X.1Auk r0 = r7.LJ
            if (r0 == 0) goto L55
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L55
            int r2 = r0.intValue()
            T extends X.0lTQ r0 = r7.LIZJ
            com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsViewModel r0 = (com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsViewModel) r0
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.LyricsLiveDataController r6 = r0.Zk1()
            java.lang.Integer r0 = r6.l
            if (r0 == 0) goto L74
            int r0 = r0.intValue()
            if (r2 != r0) goto L74
            java.util.concurrent.CopyOnWriteArrayList<X.1Aum> r0 = r6.f
            if (r0 == 0) goto L43
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            X.1Aum r1 = (X.AbstractC2198771Aum) r1
        L43:
            boolean r0 = r1 instanceof X.C2198641AuZ
            if (r0 == 0) goto L74
            X.1AuZ r1 = (X.C2198641AuZ) r1
            if (r1 == 0) goto L74
            java.lang.Boolean r1 = r1.LJIIJ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L74
        L55:
            X.0lTO r0 = r7.LIZLLL
            if (r0 == 0) goto L73
            X.1Anh r0 = r0.LJLLLL()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter r2 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZ
            java.lang.String r1 = r0.a
            java.lang.Class<X.1AkE> r0 = X.InterfaceC2192231AkE.class
            r2.getClass()
            X.1AwX r0 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZLLL(r0, r1)
            com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService r0 = (com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService) r0
            if (r0 == 0) goto L73
            r0.LJIJI()
        L73:
            return
        L74:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r6.l = r0
            java.lang.Integer r0 = r6.g
            if (r0 == 0) goto L55
            int r9 = r0.intValue()
            java.util.List r5 = r6.LIZLLL()
            if (r5 == 0) goto L55
            java.lang.Integer r0 = r6.l
            if (r0 == 0) goto Lc2
            int r8 = r0.intValue()
            r0 = r5
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            java.util.Iterator r4 = r0.iterator()
            r3 = 0
        L98:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r2 = r4.next()
            int r1 = r3 + 1
            if (r3 >= 0) goto La9
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        La9:
            X.1Aum r2 = (X.AbstractC2198771Aum) r2
            boolean r0 = r2 instanceof X.C2198641AuZ
            if (r0 == 0) goto Lbe
            X.1AuZ r2 = (X.C2198641AuZ) r2
            if (r3 != r8) goto Lc0
            boolean r0 = r6.j
            if (r0 != 0) goto Lc0
            r0 = 1
        Lb8:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.LJIIJ = r0
        Lbe:
            r3 = r1
            goto L98
        Lc0:
            r0 = 0
            goto Lb8
        Lc2:
            X.1AuW r3 = new X.1AuW
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            boolean r1 = r6.j
            com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.data.UpdateLyricsMethod r0 = com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.data.UpdateLyricsMethod.SELECTED_LYRIC_CHANGED
            r3.<init>(r5, r2, r1, r0)
            r6.LIZIZ(r3)
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS32S0100000_46.onScrolled$2(Y.ASListenerS32S0100000_46, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    public static final void onScrolled$7(ASListenerS32S0100000_46 aSListenerS32S0100000_46, RecyclerView recyclerView, int i, int i2) {
        OScrollStateHelper.ScrollDirection scrollDirection;
        OScrollStateHelper.ScrollDirection scrollDirection2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        OScrollStateHelper oScrollStateHelper = (OScrollStateHelper) aSListenerS32S0100000_46.l0;
        RecyclerView recyclerView2 = oScrollStateHelper.d;
        if (recyclerView2 != null && recyclerView2.isAttachedToWindow() && (!oScrollStateHelper.f11461m || (i * i) + (i2 * i2) >= ((Number) oScrollStateHelper.f.getValue()).floatValue() * ((Number) oScrollStateHelper.f.getValue()).floatValue())) {
            int i3 = oScrollStateHelper.v;
            if (i3 == 0) {
                if (i != 0) {
                    if (i > 0) {
                        scrollDirection2 = OScrollStateHelper.ScrollDirection.RIGHT;
                    } else {
                        scrollDirection2 = OScrollStateHelper.ScrollDirection.LEFT;
                    }
                    oScrollStateHelper.h = scrollDirection2;
                }
            } else if (i3 == 1 && i2 != 0) {
                if (i2 > 0) {
                    scrollDirection = OScrollStateHelper.ScrollDirection.BOTTOM;
                } else {
                    scrollDirection = OScrollStateHelper.ScrollDirection.TOP;
                }
                oScrollStateHelper.h = scrollDirection;
            }
        }
        OScrollStateHelper oScrollStateHelper2 = (OScrollStateHelper) aSListenerS32S0100000_46.l0;
        oScrollStateHelper2.y++;
        if (oScrollStateHelper2.g == 1) {
            if (!oScrollStateHelper2.i) {
                if (oScrollStateHelper2.l) {
                    List<C2204291B8u> list = oScrollStateHelper2.C;
                    if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            if (((C2204291B8u) it.next()).LIZIZ()) {
                                ((OScrollStateHelper) aSListenerS32S0100000_46.l0).LJFF(i2);
                                break;
                            }
                        }
                    }
                }
            } else {
                ((OScrollStateHelper) aSListenerS32S0100000_46.l0).LJFF(i2);
                break;
            }
        }
        OScrollStateHelper oScrollStateHelper3 = (OScrollStateHelper) aSListenerS32S0100000_46.l0;
        if (oScrollStateHelper3.j && oScrollStateHelper3.g == 2) {
            oScrollStateHelper3.LJFF(i2);
        }
        Iterator it2 = ((ArrayList) ((OScrollStateHelper) aSListenerS32S0100000_46.l0).f11462t).iterator();
        while (it2.hasNext()) {
            ((RecyclerView.OnScrollListener) it2.next()).onScrolled(recyclerView, i, i2);
        }
    }
}
