package Y;

import X.AbstractC913000Zl1;
import X.C0APH;
import X.C0ZP4;
import X.C0ZVG;
import X.C1621630sBy;
import X.C878690YSi;
import X.C903440ZPn;
import X.C905210ZWi;
import X.C906000ZZj;
import X.C907990Zcw;
import X.C913010Zl2;
import X.C916080Zpz;
import X.C926430a6g;
import X.C932000aFf;
import X.C932160aFv;
import X.C932530aGW;
import X.C932630aGg;
import X.C932730aGq;
import X.C939060aR3;
import X.C942010aVo;
import X.InterfaceC932060aFl;
import X.InterfaceC942030aVq;
import android.view.View;
import android.view.ViewStub;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderInfoHandler;
import com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderView;
import com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.xelement.live.LynxLiveView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.feed.widget.gamesticker.LivePreviewGameStickerWidgetV2;
import com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendPresenter;
import com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelMultiTabView;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelTouchEventFrameLayout;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveMultiTabScene;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AObserverS252S0100000_22 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$10(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ALambdaS906S0100000_22.m3207lambda$semisugar$invoke$lambda0$0$0((LynxLiveView) aObserverS252S0100000_22.l0, (Boolean) obj);
    }

    public static final void onChanged$11(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ALambdaS906S0100000_22.m3208lambda$semisugar$invoke$lambda1$0$1((LynxLiveView) aObserverS252S0100000_22.l0, (Boolean) obj);
    }

    public static final void onChanged$12(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ALambdaS906S0100000_22.m3209lambda$semisugar$invoke$lambda2$0$2((LynxLiveView) aObserverS252S0100000_22.l0, (Boolean) obj);
    }

    public static final void onChanged$13(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ALambdaS906S0100000_22.m3210lambda$semisugar$invoke$lambda3$0$3((LynxLiveView) aObserverS252S0100000_22.l0, (String) obj);
    }

    public static final void onChanged$14(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ALambdaS906S0100000_22.m3211lambda$semisugar$invoke$lambda4$0$4((LynxLiveView) aObserverS252S0100000_22.l0, (String) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
        }
    }

    public final void LIZ$0(Map<String, ? extends Object> value) {
        ILivePlayerClient iLivePlayerClient;
        Integer num;
        Intrinsics.checkNotNullParameter(value, "value");
        WeakReference<ILivePlayerClient> weakReference = ((C905210ZWi) this.l0).LIZ;
        if (weakReference != null) {
            iLivePlayerClient = weakReference.get();
        } else {
            iLivePlayerClient = null;
        }
        if (!Intrinsics.areEqual(value, ((C905210ZWi) this.l0).LIZIZ) && iLivePlayerClient != null) {
            Object obj = value.get("enable");
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            int iIntValue = 0;
            if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                Object obj2 = value.get("position");
                if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
                    iIntValue = num.intValue();
                }
                iLivePlayerClient.setAudioStereo(new C906000ZZj(true, iIntValue, String.valueOf(C916080Zpz.LIZIZ(value))));
                return;
            }
            if (!Intrinsics.areEqual(obj, Boolean.FALSE)) {
                return;
            }
            iLivePlayerClient.setAudioStereo(new C906000ZZj(false, 0, ""));
        }
    }

    public static final void onChanged$2(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ((AbstractC913000Zl1) aObserverS252S0100000_22.l0).reset();
    }

    public static final /* bridge */ /* synthetic */ void onChanged$38(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        aObserverS252S0100000_22.LIZ$0((Map) obj);
    }

    public AObserverS252S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$16(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ((VideoViewHolder) aObserverS252S0100000_22.l0).onProgressBarStateChanged(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$29(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ILivePlayerView.PlayerCallback playerCallback = ((C907990Zcw) aObserverS252S0100000_22.l0).k;
        if (playerCallback != null) {
            playerCallback.onInteractSeiUpdate(obj);
        }
    }

    public static final void onChanged$0(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        AbstractC913000Zl1 abstractC913000Zl1 = (AbstractC913000Zl1) aObserverS252S0100000_22.l0;
        abstractC913000Zl1.getClass();
        if (((Boolean) obj).booleanValue()) {
            abstractC913000Zl1.reset();
        }
    }

    public static final void onChanged$1(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        AbstractC913000Zl1 abstractC913000Zl1 = (AbstractC913000Zl1) aObserverS252S0100000_22.l0;
        abstractC913000Zl1.getClass();
        if (((Boolean) obj).booleanValue()) {
            UIUtils.setViewVisibility(abstractC913000Zl1.F, 0);
            abstractC913000Zl1.f2683J = System.currentTimeMillis();
        }
    }

    public static final void onChanged$17(AObserverS252S0100000_22 aObserverS252S0100000_22, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LivePreviewGameStickerWidgetV2 livePreviewGameStickerWidgetV2 = (LivePreviewGameStickerWidgetV2) aObserverS252S0100000_22.l0;
        livePreviewGameStickerWidgetV2.yi((C0ZVG) livePreviewGameStickerWidgetV2.Nh(C0ZVG.class));
    }

    public static final void onChanged$18(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedLiveBottomExtendPresenter feedLiveBottomExtendPresenter = (FeedLiveBottomExtendPresenter) aObserverS252S0100000_22.l0;
        feedLiveBottomExtendPresenter.B = zBooleanValue;
        feedLiveBottomExtendPresenter.LJJLIIIIJ(true);
    }

    public static final void onChanged$27(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ILivePlayerView.PlayerCallback playerCallback;
        C907990Zcw c907990Zcw = (C907990Zcw) aObserverS252S0100000_22.l0;
        Boolean bool = (Boolean) obj;
        c907990Zcw.getClass();
        if (bool != null && bool.booleanValue() && (playerCallback = c907990Zcw.k) != null) {
            playerCallback.onPlayDisplayed();
        }
    }

    public static final void onChanged$28(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        C907990Zcw c907990Zcw = (C907990Zcw) aObserverS252S0100000_22.l0;
        Boolean bool = (Boolean) obj;
        if (c907990Zcw.c != null && bool != null && bool.booleanValue() && c907990Zcw.j) {
            c907990Zcw.c.mute("LegacyLivePlayerView.registerPlayerEventListener");
        }
    }

    public static final void onChanged$3(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        AbstractC913000Zl1 abstractC913000Zl1 = (AbstractC913000Zl1) aObserverS252S0100000_22.l0;
        abstractC913000Zl1.getClass();
        if (((Boolean) obj).booleanValue()) {
            abstractC913000Zl1.reset();
        }
    }

    public static final void onChanged$31(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        C907990Zcw c907990Zcw = (C907990Zcw) aObserverS252S0100000_22.l0;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            c907990Zcw.getClass();
            return;
        }
        ILivePlayerView.PlayerCallback playerCallback = c907990Zcw.k;
        if (playerCallback == null) {
            return;
        }
        playerCallback.onMute(bool.booleanValue());
    }

    public static final void onChanged$32(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        C907990Zcw c907990Zcw = (C907990Zcw) aObserverS252S0100000_22.l0;
        String str = (String) obj;
        if (str == null) {
            c907990Zcw.getClass();
            return;
        }
        ILivePlayerView.PlayerCallback playerCallback = c907990Zcw.k;
        if (playerCallback == null) {
            return;
        }
        playerCallback.onError(str);
    }

    public static final void onChanged$33(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ILivePlayerView.PlayerCallback playerCallback;
        C907990Zcw c907990Zcw = (C907990Zcw) aObserverS252S0100000_22.l0;
        c907990Zcw.getClass();
        if (((Boolean) obj).booleanValue() && (playerCallback = c907990Zcw.k) != null) {
            playerCallback.onPlayComplete();
        }
    }

    public static final void onChanged$5(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            MultiRenderInfoHandler multiRenderInfoHandler = (MultiRenderInfoHandler) aObserverS252S0100000_22.l0;
            multiRenderInfoHandler.LIZLLL(multiRenderInfoHandler.LIZ.LJ.LIZ, "playing", false);
        }
    }

    public static final void onChanged$6(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            MultiRenderInfoHandler multiRenderInfoHandler = (MultiRenderInfoHandler) aObserverS252S0100000_22.l0;
            multiRenderInfoHandler.LIZLLL(multiRenderInfoHandler.LIZ.LJ.LIZ, "playPrepared", false);
        }
    }

    public static final void onChanged$7(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MultiRenderInfoHandler) aObserverS252S0100000_22.l0).LIZ(BuildConfig.BUILD_TYPE);
        }
    }

    public static final void onChanged$9(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MultiRenderInfoHandler) aObserverS252S0100000_22.l0).LIZ("streamPull");
        }
    }

    public static final void onChanged$15(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        RecyclerView.RecycledViewPool recycledViewPool;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView = ((DitoFragment) aObserverS252S0100000_22.l0).l;
        if (recyclerView != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.setMaxRecycledViews(((Number) it.getFirst()).intValue(), ((Number) it.getSecond()).intValue());
        }
    }

    public static final void onChanged$19(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ReplayPaidInfo replayPaidInfo;
        InterfaceC942030aVq interfaceC942030aVq;
        long jLongValue = ((Number) obj).longValue();
        Episode episode = ((C942010aVo) aObserverS252S0100000_22.l0).p;
        if (episode != null && (replayPaidInfo = episode.replayPaidInfo) != null && !replayPaidInfo.hasViewRight() && (interfaceC942030aVq = ((C942010aVo) aObserverS252S0100000_22.l0).a) != null) {
            interfaceC942030aVq.LIZJ(0, jLongValue);
        }
    }

    public static final void onChanged$21(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        MutableLiveData<Boolean> mutableLiveData;
        Long l = (Long) obj;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = ((C932160aFv) aObserverS252S0100000_22.l0).LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            if (l != null && l.longValue() == 0) {
                return;
            }
            ((C932160aFv) aObserverS252S0100000_22.l0).LJIJJ(true);
        }
    }

    public static final void onChanged$23(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        if (!((Boolean) obj).booleanValue() && (liveTabFeedCommonViewModelLIZLLL = ((C932160aFv) aObserverS252S0100000_22.l0).LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            ((C932160aFv) aObserverS252S0100000_22.l0).LJIJJ(true);
        }
    }

    public static final void onChanged$24(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        Integer num = (Integer) obj;
        int i = ((C932160aFv) aObserverS252S0100000_22.l0).h;
        if (num != null && num.intValue() == i) {
            return;
        }
        C932160aFv c932160aFv = (C932160aFv) aObserverS252S0100000_22.l0;
        Intrinsics.checkNotNull(num);
        c932160aFv.h = num.intValue();
        ((C932160aFv) aObserverS252S0100000_22.l0).LJIJI();
    }

    public static final void onChanged$26(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!Intrinsics.areEqual(Boolean.valueOf(((KMPRevisitComponent) aObserverS252S0100000_22.l0).C), bool)) {
            KMPRevisitComponent kMPRevisitComponent = (KMPRevisitComponent) aObserverS252S0100000_22.l0;
            Intrinsics.checkNotNull(bool);
            kMPRevisitComponent.C = bool.booleanValue();
            ((C932630aGg) ((KMPRevisitComponent) aObserverS252S0100000_22.l0).f13742m.getValue()).LIZLLL(((KMPRevisitComponent) aObserverS252S0100000_22.l0).y);
        }
    }

    public static final void onChanged$30(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        ILivePlayerView.PlayerCallback playerCallback;
        C907990Zcw c907990Zcw = (C907990Zcw) aObserverS252S0100000_22.l0;
        Pair pair = (Pair) obj;
        c907990Zcw.getClass();
        if (pair != null && ((Integer) pair.getFirst()).intValue() != 0 && (playerCallback = c907990Zcw.k) != null) {
            playerCallback.onVideoSizeChanged(((Integer) pair.getFirst()).intValue(), ((Integer) pair.getSecond()).intValue());
        }
    }

    public static final void onChanged$35(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        C926430a6g c926430a6g = (C926430a6g) aObserverS252S0100000_22.l0;
        c926430a6g.getClass();
        if (((Boolean) obj).booleanValue() && c926430a6g.f2714m.getVisibility() == 8 && !c926430a6g.f2715t) {
            c926430a6g.f2714m.setVisibility(0);
        }
    }

    public static final void onChanged$36(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        C926430a6g c926430a6g = (C926430a6g) aObserverS252S0100000_22.l0;
        c926430a6g.getClass();
        if (((Boolean) obj).booleanValue()) {
            if (c926430a6g.f2714m.getVisibility() == 0) {
                c926430a6g.f2714m.setVisibility(8);
            }
            c926430a6g.r2();
        }
    }

    public static final void onChanged$37(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeVM isLiveEnd ");
        sb.append(zBooleanValue);
        ALogger.i("GameLiveButtonPresenter", StringBuilderCache.release(sb));
        if (zBooleanValue && ((C939060aR3) aObserverS252S0100000_22.l0).q.isShowing()) {
            ((C939060aR3) aObserverS252S0100000_22.l0).q.LIZIZ();
        }
    }

    public static final void onChanged$4(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        AbstractC913000Zl1 abstractC913000Zl1 = (AbstractC913000Zl1) aObserverS252S0100000_22.l0;
        String str = (String) obj;
        if (str != null) {
            C913010Zl2 c913010Zl2 = abstractC913000Zl1.L;
            if (c913010Zl2 != null && c913010Zl2.LIZLLL()) {
                if (abstractC913000Zl1.K == null) {
                    FloatFeedViewHandler floatFeedViewHandler = new FloatFeedViewHandler(8);
                    abstractC913000Zl1.K = floatFeedViewHandler;
                    floatFeedViewHandler.setFeedContext(abstractC913000Zl1);
                }
                abstractC913000Zl1.K.onSei(str);
                return;
            }
            return;
        }
        abstractC913000Zl1.getClass();
    }

    public static final void onChanged$20(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        ALog.d("EntEpisodePlayer", "paidStatusObserver 购票未履约，无权限");
                        return;
                    }
                    return;
                } else {
                    InterfaceC942030aVq interfaceC942030aVq = ((C942010aVo) aObserverS252S0100000_22.l0).a;
                    if (interfaceC942030aVq != null) {
                        interfaceC942030aVq.LIZ(1);
                    }
                    ALog.d("EntEpisodePlayer", "paidStatusObserver 试看结束");
                    return;
                }
            }
            ALog.d("EntEpisodePlayer", "paidStatusObserver 试看中");
            return;
        }
        InterfaceC942030aVq interfaceC942030aVq2 = ((C942010aVo) aObserverS252S0100000_22.l0).a;
        if (interfaceC942030aVq2 != null) {
            interfaceC942030aVq2.LIZIZ(CollectionsKt__CollectionsKt.emptyList(), true);
        }
        ALog.d("EntEpisodePlayer", "paidStatusObserver 有权限");
    }

    public static final void onChanged$34(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        C926430a6g c926430a6g = (C926430a6g) aObserverS252S0100000_22.l0;
        Pair pair = (Pair) obj;
        if (c926430a6g.l.getPlayerView() != null && pair != null) {
            if (c926430a6g.f2714m.getVisibility() == 8) {
                c926430a6g.f2714m.setVisibility(0);
            }
            C878690YSi.LIZJ(c926430a6g.l.getPlayerView(), c926430a6g.f2714m.getWidth(), c926430a6g.f2714m.getHeight(), ((Integer) pair.getFirst()).intValue(), ((Integer) pair.getSecond()).intValue());
        }
    }

    public static final void onChanged$8(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        C0ZP4 it = (C0ZP4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MultiRenderInfoHandler multiRenderInfoHandler = (MultiRenderInfoHandler) aObserverS252S0100000_22.l0;
        if (multiRenderInfoHandler.LIZ.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sceneChange: ");
            sb.append(it.LIZ());
            multiRenderInfoHandler.LIZ(StringBuilderCache.release(sb));
            return;
        }
        C903440ZPn c903440ZPn = multiRenderInfoHandler.LIZIZ;
        MultiRenderView multiRenderViewLIZIZ = c903440ZPn.LIZIZ();
        if (multiRenderViewLIZIZ == null) {
            return;
        }
        LivePlayerView livePlayerViewLIZ = c903440ZPn.LIZ();
        if (livePlayerViewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(livePlayerViewLIZ, multiRenderViewLIZIZ);
        }
        LivePlayerView livePlayerViewLIZ2 = c903440ZPn.LIZ();
        if (livePlayerViewLIZ2 == null) {
            return;
        }
        livePlayerViewLIZ2.setExtraRenderView(null);
    }

    public static final void onChanged$25(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            Boolean boolValueOf = null;
            if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = ((KMPRevisitComponent) aObserverS252S0100000_22.l0).e;
                if (liveChannelTouchEventFrameLayout != null) {
                    liveChannelTouchEventFrameLayout.setNeedIntercept(true);
                }
                String str = ((KMPRevisitComponent) aObserverS252S0100000_22.l0).d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need intercept on false: ");
                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout2 = ((KMPRevisitComponent) aObserverS252S0100000_22.l0).e;
                if (liveChannelTouchEventFrameLayout2 != null) {
                    boolValueOf = Boolean.valueOf(liveChannelTouchEventFrameLayout2.getNeedIntercept());
                }
                sb.append(boolValueOf);
                C932530aGW.LJ(str, StringBuilderCache.release(sb));
            } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout3 = ((KMPRevisitComponent) aObserverS252S0100000_22.l0).e;
                if (liveChannelTouchEventFrameLayout3 != null) {
                    liveChannelTouchEventFrameLayout3.setNeedIntercept(false);
                }
                String str2 = ((KMPRevisitComponent) aObserverS252S0100000_22.l0).d;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("need intercept on true: ");
                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout4 = ((KMPRevisitComponent) aObserverS252S0100000_22.l0).e;
                if (liveChannelTouchEventFrameLayout4 != null) {
                    boolValueOf = Boolean.valueOf(liveChannelTouchEventFrameLayout4.getNeedIntercept());
                }
                sb2.append(boolValueOf);
                C932530aGW.LJ(str2, StringBuilderCache.release(sb2));
            }
            C932730aGq c932730aGq = ((KMPRevisitComponent) aObserverS252S0100000_22.l0).B;
            if (c932730aGq != null) {
                c932730aGq.LIZIZ(bool.booleanValue());
            }
        }
    }

    public static final void onChanged$22(AObserverS252S0100000_22 aObserverS252S0100000_22, Object obj) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        View viewInflate;
        LiveChannelMultiTabView liveChannelMultiTabView;
        MutableLiveData<Boolean> mutableLiveData3;
        Long l = (Long) obj;
        String str = ((C932160aFv) aObserverS252S0100000_22.l0).d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger: ");
        sb.append(l);
        C932530aGW.LIZIZ(str, StringBuilderCache.release(sb));
        if ((l == null || l.longValue() != 0) && (liveTabFeedCommonViewModelLIZLLL = ((C932160aFv) aObserverS252S0100000_22.l0).LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            final C932160aFv c932160aFv = (C932160aFv) aObserverS252S0100000_22.l0;
            if (!c932160aFv.e) {
                C932530aGW.LJ(c932160aFv.d, "disable show top bar");
                return;
            }
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = c932160aFv.LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL2.h) != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE)) {
                C932530aGW.LJ(c932160aFv.d, "top bar is showing, return directly");
                return;
            }
            if (c932160aFv.j == null) {
                C932530aGW.LIZIZ(c932160aFv.d, "inflate view");
                ViewStub viewStub = c932160aFv.i;
                if (viewStub != null) {
                    viewInflate = viewStub.inflate();
                } else {
                    viewInflate = null;
                }
                c932160aFv.j = viewInflate;
                if (viewInflate != null && (liveChannelMultiTabView = (LiveChannelMultiTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zwv)) != null) {
                    liveChannelMultiTabView.LIZIZ(c932160aFv.c);
                    LiveMultiTabScene scene = LiveMultiTabScene.TOP_BAR_MULTI_TAB;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    liveChannelMultiTabView.i = scene;
                    C932000aFf c932000aFf = liveChannelMultiTabView.c;
                    if (c932000aFf != null) {
                        c932000aFf.d = scene;
                    }
                    liveChannelMultiTabView.setRvFadingLength(C1621630sBy.LIZJ(20.0f));
                    liveChannelMultiTabView.h = new InterfaceC932060aFl() { // from class: X.0aFz
                        @Override // X.InterfaceC932060aFl
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC932060aFl
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC932060aFl
                        public final void onDismiss() {
                        }

                        @Override // X.InterfaceC932060aFl
                        public final void onShow() {
                        }

                        @Override // X.InterfaceC932060aFl
                        public final void onScrollStateChanged(int i) {
                            if (i == 0) {
                                c932160aFv.LJIJI();
                            }
                        }
                    };
                } else {
                    liveChannelMultiTabView = null;
                }
                c932160aFv.k = liveChannelMultiTabView;
            }
            UIUtils.setViewVisibility(c932160aFv.j, 0);
            View view = c932160aFv.j;
            if (view != null && view.getScaleX() != 1.0f) {
                view.setScaleX(1.0f);
            }
            View view2 = c932160aFv.j;
            if (view2 != null && view2.getScaleY() != 1.0f) {
                view2.setScaleY(1.0f);
            }
            View view3 = c932160aFv.j;
            if (view3 != null && view3.getAlpha() != 1.0f) {
                view3.setAlpha(1.0f);
            }
            LiveChannelMultiTabView liveChannelMultiTabView2 = c932160aFv.k;
            if (liveChannelMultiTabView2 != null) {
                List<C0APH> list = c932160aFv.f;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c932160aFv.d);
                sb2.append(" % showTopBar");
                liveChannelMultiTabView2.LIZ(StringBuilderCache.release(sb2), list);
            }
            c932160aFv.b.post(new Runnable() { // from class: X.0aFy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveChannelMultiTabView liveChannelMultiTabView3 = c932160aFv.k;
                    if (liveChannelMultiTabView3 != null) {
                        liveChannelMultiTabView3.LIZJ();
                    }
                }
            });
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = c932160aFv.LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL3.h) != null) {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
            c932160aFv.b.postDelayed(c932160aFv.n, c932160aFv.l);
        }
    }
}
