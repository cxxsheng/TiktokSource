package Y;

import X.C098S;
import X.C0GX3;
import X.C0MRZ;
import X.C0RFP;
import X.C0SVS;
import X.C1016980cSj;
import X.C112J;
import X.C112K;
import X.C1353130lCu;
import X.C1422405al;
import X.C1516505pw;
import X.C1783040wOJ;
import X.C1865690yXc;
import X.C1AG5;
import X.C1AMT;
import X.C1AN3;
import X.C1AN8;
import X.C1ANW;
import X.C1ANX;
import X.C1AWC;
import X.C1AWY;
import X.C1AWZ;
import X.C1BGA;
import X.C1BH2;
import X.C1BM6;
import X.C1BM7;
import X.C1BMF;
import X.C1BNP;
import X.C1BTG;
import X.C20640815j1;
import X.C2182321AMh;
import X.C2182331AMi;
import X.C2182511ANa;
import X.C2201081AyV;
import X.C2207031BJi;
import X.C2207391BKs;
import X.C2207481BLb;
import X.C2208461BOv;
import X.C2208711BPu;
import X.C2209211BRs;
import X.C713310Rri;
import X.C715290Ruu;
import X.C715310Ruw;
import X.C719470S3y;
import X.C788130Up6;
import X.C902903Ya;
import X.InterfaceC1659480tB1;
import X.InterfaceC2209561BTb;
import X.InterfaceC699930RQu;
import X.InterpolatorC1218690hi4;
import X.ViewOnTouchListenerC1079040e4p;
import Y.AObjectS80S1200000_46;
import Y.ARunnableS382S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Property;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.util.Consumer;
import androidx.core.util.Pair;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent$scheduleShowPinchQuitGuide$1;
import com.ss.android.ugc.aweme.c2recommend.entrance.guide.C2RecommendTrigger;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntranceByPinchExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryContinueDragExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryHotZoneExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.VEEffectSeekLayout;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.experiment.C2RecommendEntryLongPressPanelSettingExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryActiveStatePresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryDragPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.C2PopupWindowDragFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.FeedC2EntryLongPressPopupWindow;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.FeedVideoRedPacketPresenter;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.MPFBottom2TabReplaceComponent;
import com.ss.android.ugc.aweme.homepage.tab.BaseTabVisibilityManager;
import com.ss.android.ugc.aweme.homepage.tab.mob.Entrance;
import com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.main.MainFragment;
import com.ss.android.ugc.aweme.main.MainPageFragment;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.main.experiment.HpFixTopTabPageSelectedFromTetris;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.VEVideoEditViewV2;
import com.ss.android.ugc.aweme.shortvideo.ui.EffectChooseVideoCoverView;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeStorageUtils;
import com.ss.android.ugc.incentive_social.goldlike.viewmodel.GoldLikePresenter;
import com.ss.android.ugc.incentive_social.sendgold.vm.SendGoldPresenter;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VECommonCallback;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class AObserverS273S0100000_46 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$30(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        ((MainPageFragment) aObserverS273S0100000_46.l0).lambda$observeTriggerMainPageResume$7((Boolean) obj);
    }

    public static final void onChanged$32(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        ((MainPageFragment) aObserverS273S0100000_46.l0).lambda$onViewCreated$1((Triple) obj);
    }

    public static final void onChanged$33(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        ((MainPageFragment) aObserverS273S0100000_46.l0).lambda$onViewCreated$2((Integer) obj);
    }

    public static final void onChanged$34(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        ((MainPageFragment) aObserverS273S0100000_46.l0).lambda$onViewCreated$3((Integer) obj);
    }

    public static final void onChanged$35(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        ((MainPageFragment) aObserverS273S0100000_46.l0).lambda$initView$5((Boolean) obj);
    }

    public static final void onChanged$49(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        VEVideoEditViewV2.LJIL((VEVideoEditViewV2) aObserverS273S0100000_46.l0, (Pair) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws NumberFormatException {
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
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
        }
    }

    public static final void onChanged$43(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        ((VideoEditView) aObserverS273S0100000_46.l0).LJJIFFI();
    }

    public static final void onChanged$44(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        ((VideoEditView) aObserverS273S0100000_46.l0).LJJII();
    }

    public AObserverS273S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$19(AObserverS273S0100000_46 aObserverS273S0100000_46, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedC2RecommendEntryPresenter) aObserverS273S0100000_46.l0).LJJJLIIL();
    }

    public static final void onChanged$2(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        C1422405al c1422405al = (C1422405al) aObserverS273S0100000_46.l0;
        if (c1422405al != null) {
            c1422405al.LLLLLLLLLL();
        }
    }

    public static final void onChanged$26(AObserverS273S0100000_46 aObserverS273S0100000_46, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1BGA) aObserverS273S0100000_46.l0).LIZ();
    }

    public static final void onChanged$27(AObserverS273S0100000_46 aObserverS273S0100000_46, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1BGA) aObserverS273S0100000_46.l0).LIZ();
    }

    public static final void onChanged$3(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        C1422405al c1422405al = (C1422405al) aObserverS273S0100000_46.l0;
        if (c1422405al != null) {
            c1422405al.LLLLLLZZ();
        }
    }

    public static final void onChanged$37(AObserverS273S0100000_46 aObserverS273S0100000_46, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2201081AyV) aObserverS273S0100000_46.l0).LJJ();
    }

    public static final void onChanged$41(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        ((VideoEditView) aObserverS273S0100000_46.l0).LJJIII((VideoSegment) obj);
    }

    public static final void onChanged$42(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        ((VideoEditView) aObserverS273S0100000_46.l0).LJJIIJ((Pair) obj);
    }

    public static final void onChanged$16(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        FeedC2EntryLongPressPopupWindow feedC2EntryLongPressPopupWindow;
        if (((Boolean) obj).booleanValue() && (feedC2EntryLongPressPopupWindow = ((FeedC2RecommendEntryActiveStatePresenter) aObserverS273S0100000_46.l0).u) != null) {
            FeedC2EntryLongPressPopupWindow.LIZIZ(feedC2EntryLongPressPopupWindow, true, true, null, 4);
        }
    }

    public static final void onChanged$20(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Keva keva = C2207481BLb.LIZ;
            if (!C2207481BLb.LJIIIIZZ()) {
                ((FeedC2RecommendEntryPresenter) aObserverS273S0100000_46.l0).LJJLIIIIJ();
            }
        }
    }

    public static final void onChanged$21(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Keva keva = C2207481BLb.LIZ;
            if (!C2207481BLb.LJIIIIZZ()) {
                ((FeedC2RecommendEntryPresenter) aObserverS273S0100000_46.l0).LJJLIIIIJ();
            }
        }
    }

    public static final void onChanged$4(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        Boolean bool = (Boolean) obj;
        if (c2182511ANa.LJJIJIIJIL && bool != null && bool.booleanValue()) {
            c2182511ANa.LJIIJ();
        }
    }

    public static final void onChanged$40(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        VideoEditView videoEditView = (VideoEditView) aObserverS273S0100000_46.l0;
        C1AMT c1amt = videoEditView.L0;
        int i = c1amt.LIZJ + 90;
        c1amt.LIZJ = i;
        if (i >= 360) {
            c1amt.LIZJ = 0;
        }
        if (videoEditView.T == 0) {
            videoEditView.g.il1(c1amt, 0);
        }
    }

    public static final void onChanged$47(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        VEVideoEditViewV2 vEVideoEditViewV2 = (VEVideoEditViewV2) aObserverS273S0100000_46.l0;
        C1AMT c1amt = vEVideoEditViewV2.E;
        if (c1amt != null) {
            int i = c1amt.LIZJ + 90;
            c1amt.LIZJ = i;
            if (i >= 360) {
                c1amt.LIZJ = 0;
            }
            if (vEVideoEditViewV2.C == 0) {
                vEVideoEditViewV2.s.il1(c1amt, 0);
            }
        }
    }

    public static final void onChanged$56(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        C1016980cSj it = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Observer) aObserverS273S0100000_46.l0).onChanged(it.LIZIZ);
    }

    public static final void onChanged$57(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        C1AG5 adapter = (C1AG5) aObserverS273S0100000_46.l0;
        PagedList pagedList = (PagedList) obj;
        Intrinsics.checkNotNullParameter(adapter, "$adapter");
        RecyclerView recyclerView = adapter.e;
        if (recyclerView != null) {
            adapter.j.LIZIZ(pagedList, new ARunnableS95S0300000_46(recyclerView, pagedList, adapter, 5));
        }
    }

    public static final void onChanged$10(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        if (c2182511ANa.LJJIJIIJIL) {
            Pair<Long, Long> playBoundary = c2182511ANa.LJIL.getPlayBoundary();
            Long l = playBoundary.first;
            Long l2 = playBoundary.second;
            if (l != null && l2 != null) {
                c2182511ANa.LIZLLL.setValue(C715290Ruu.LIZLLL(c2182511ANa.LJJII.LIZ(l.intValue())));
                c2182511ANa.LJJIII(l.intValue(), l2.intValue(), false);
            }
        }
    }

    public static final void onChanged$11(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        Long l;
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        if (c2182511ANa.LJJIJIIJIL && (l = c2182511ANa.LJIL.getPlayBoundary().first) != null) {
            c2182511ANa.LIZLLL.setValue(C715290Ruu.LIZIZ(c2182511ANa.LJJII.LIZ(l.intValue())));
            c2182511ANa.LJJIIJ();
        }
    }

    public static final void onChanged$12(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        if (c2182511ANa.LJJIJIIJIL) {
            Pair<Long, Long> playBoundary = c2182511ANa.LJIL.getPlayBoundary();
            Long l = playBoundary.first;
            Long l2 = playBoundary.second;
            if (l != null && l2 != null) {
                c2182511ANa.LIZLLL.setValue(C715290Ruu.LIZLLL(c2182511ANa.LJJII.LIZ(l.intValue())));
                c2182511ANa.LJJIII(l.intValue(), l2.intValue(), true);
            }
        }
    }

    public static final void onChanged$13(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        Long l;
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        if (c2182511ANa.LJJIJIIJIL && (l = c2182511ANa.LJIL.getPlayBoundary().first) != null) {
            c2182511ANa.LIZLLL.setValue(C715290Ruu.LIZIZ(c2182511ANa.LJJII.LIZ(l.intValue())));
            c2182511ANa.LJJIIJ();
        }
    }

    public static final void onChanged$14(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        if (c2182511ANa.LJJIJIIJIL) {
            Pair<Long, Long> playBoundary = c2182511ANa.LJIL.getPlayBoundary();
            Long l = playBoundary.first;
            Long l2 = playBoundary.second;
            if (l != null && l2 != null) {
                c2182511ANa.LIZLLL.setValue(C715290Ruu.LIZLLL(c2182511ANa.LJJII.LIZ(l.intValue())));
                c2182511ANa.LJJIII(l.intValue(), l2.intValue(), false);
            }
        }
    }

    public static final void onChanged$29(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        MainFragment mainFragment = (MainFragment) aObserverS273S0100000_46.l0;
        mainFragment.getClass();
        if (!TextUtils.equals((String) obj, "HOME")) {
            if (mainFragment.o == null) {
                mainFragment.o = (MainTabPreferences) HomeSpManager.getSP(AppContextManager.INSTANCE.getApplicationContext(), MainTabPreferences.class);
            }
            if (mainFragment.o.shouldCloseLiveSquareGuide(true)) {
                EventBusWrapper.post(new C1353130lCu());
            }
        }
    }

    public static final void onChanged$31(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        MainFragment mainFragment = (MainFragment) aObserverS273S0100000_46.l0;
        Boolean bool = (Boolean) obj;
        mainFragment.getClass();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null) {
            ViewUtils.LJIILJJIL(bool.booleanValue(), mainFragment.h);
        } else {
            if (topTabAbility.canShowShadowBackground() != bool.booleanValue()) {
                return;
            }
            ViewUtils.LJIILJJIL(bool.booleanValue(), mainFragment.h);
        }
    }

    public static final void onChanged$45(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        VEVideoEditViewV2 vEVideoEditViewV2 = (VEVideoEditViewV2) aObserverS273S0100000_46.l0;
        long jLongValue = ((Long) obj).longValue();
        if (!vEVideoEditViewV2.V0 && !vEVideoEditViewV2.b1 && jLongValue != -1 && jLongValue != 1) {
            vEVideoEditViewV2.LJII(vEVideoEditViewV2.i.getStartX() + C0RFP.LIZJ + ((jLongValue - vEVideoEditViewV2.U) / vEVideoEditViewV2.w.LIZ), false);
        }
    }

    public static final void onChanged$5(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        Long l = (Long) obj;
        if (c2182511ANa.LJJIJIIJIL && l != null) {
            long jLIZ = c2182511ANa.LJJII.LIZ(l.longValue());
            c2182511ANa.LIZLLL.setValue(C715290Ruu.LIZIZ(jLIZ));
            C1ANW c1anw = c2182511ANa.LJJJI;
            c1anw.LIZIZ = jLIZ;
            c1anw.LIZJ = l.longValue();
            c2182511ANa.LJJII(l.intValue(), true);
        }
    }

    public static final void onChanged$9(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        Long l;
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        if (c2182511ANa.LJJIJIIJIL && (l = c2182511ANa.LJIL.getPlayBoundary().second) != null) {
            c2182511ANa.LIZLLL.setValue(C715290Ruu.LIZIZ(c2182511ANa.LJJII.LIZ(l.intValue())));
            c2182511ANa.LJJIIJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent$scheduleShowPinchQuitGuide$1, java.lang.Runnable] */
    public static final void onChanged$1(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            final C2PinchEntranceComponent c2PinchEntranceComponent = (C2PinchEntranceComponent) aObserverS273S0100000_46.l0;
            c2PinchEntranceComponent.getClass();
            Keva keva = ViewOnTouchListenerC1079040e4p.f2926m;
            if (C2207031BJi.LIZIZ()) {
                ?? r5 = new Runnable() { // from class: com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent$scheduleShowPinchQuitGuide$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strCurrentShowTab;
                        Boolean boolValueOf;
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility != null) {
                            strCurrentShowTab = topTabAbility.currentShowTab(true);
                        } else {
                            strCurrentShowTab = null;
                        }
                        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_square")) {
                            return;
                        }
                        C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) c2PinchEntranceComponent.y.getValue();
                        if (c2PreviewViewModel != null) {
                            boolValueOf = Boolean.valueOf(c2PreviewViewModel.bl1());
                        } else {
                            boolValueOf = null;
                        }
                        if (C098S.LIZIZ(boolValueOf)) {
                            return;
                        }
                        C2PinchEntranceComponent c2PinchEntranceComponent2 = c2PinchEntranceComponent;
                        c2PinchEntranceComponent2.B = null;
                        PopViewManager.LJIIIIZZ(c2PinchEntranceComponent2.LJJLIIJ(), new String[]{"C2PinchEntranceTrigger"}, new ALambdaS872S0100000_41(c2PinchEntranceComponent, 162));
                        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, c2PinchEntranceComponent.LJJLIIJ(), c2PinchEntranceComponent.LJJLIIJ()), C2RecommendTrigger.LIZ);
                    }
                };
                Handler handler = (Handler) c2PinchEntranceComponent.A.getValue();
                C2EntranceByPinchExp.LIZ.getClass();
                handler.postDelayed(r5, C2EntranceByPinchExp.LJ * 1000);
                c2PinchEntranceComponent.B = r5;
                return;
            }
            return;
        }
        C2PinchEntranceComponent c2PinchEntranceComponent2 = (C2PinchEntranceComponent) aObserverS273S0100000_46.l0;
        C2PinchEntranceComponent$scheduleShowPinchQuitGuide$1 c2PinchEntranceComponent$scheduleShowPinchQuitGuide$1 = c2PinchEntranceComponent2.B;
        if (c2PinchEntranceComponent$scheduleShowPinchQuitGuide$1 == null) {
            return;
        }
        QmiHandler.removeCallbacks2((Handler) c2PinchEntranceComponent2.A.getValue(), c2PinchEntranceComponent$scheduleShowPinchQuitGuide$1);
        c2PinchEntranceComponent2.B = null;
    }

    public static final void onChanged$22(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        String str;
        Aweme aweme;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("order_no:");
        VideoItemParams videoItemParams = ((FeedVideoRedPacketPresenter) aObserverS273S0100000_46.l0).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            str = aweme.favourRpNo;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", pageSelect: ");
        sb.append(zBooleanValue);
        sb.append(", isVisible: ");
        sb.append(((FeedVideoRedPacketPresenter) aObserverS273S0100000_46.l0).getQuery().isVisible());
        C0MRZ.LIZ("FeedVideoRedPacketPresenter", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            FeedVideoRedPacketPresenter feedVideoRedPacketPresenter = (FeedVideoRedPacketPresenter) aObserverS273S0100000_46.l0;
            if (feedVideoRedPacketPresenter.j) {
                feedVideoRedPacketPresenter.c0(true);
                return;
            }
        }
        ((FeedVideoRedPacketPresenter) aObserverS273S0100000_46.l0).setModuleVisibility(8);
        ((FeedVideoRedPacketPresenter) aObserverS273S0100000_46.l0).k = false;
    }

    public static final void onChanged$24(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        if (((Number) obj).intValue() == 0) {
            String currentPagerName = ((BaseTabVisibilityManager) aObserverS273S0100000_46.l0).LIZJ().getCurrentPagerName();
            if (Intrinsics.areEqual(currentPagerName, "page_feed")) {
                C1BNP c1bnp = C1BNP.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observePageScrollStateChanged, pageName = ");
                sb.append(currentPagerName);
                sb.append(", onShow");
                c1bnp.LIZLLL("BaseTabVisibilityManager", StringBuilderCache.release(sb));
                ((BaseTabVisibilityManager) aObserverS273S0100000_46.l0).LJ("enter_sidebar_or_profile");
                return;
            }
            C1BNP c1bnp2 = C1BNP.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("observePageScrollStateChanged, pageName = ");
            sb2.append(currentPagerName);
            sb2.append(", onHide");
            c1bnp2.LIZLLL("BaseTabVisibilityManager", StringBuilderCache.release(sb2));
            ((BaseTabVisibilityManager) aObserverS273S0100000_46.l0).LIZLLL("enter_sidebar_or_profile");
        }
    }

    public static final void onChanged$25(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        String strLJI = C2209211BRs.LIZ((FragmentActivity) aObserverS273S0100000_46.l0).d.LJI(((Number) obj).intValue());
        if (Intrinsics.areEqual(strLJI, "page_side_bar") && !Intrinsics.areEqual(MainPageMobHelperNewProxy.LJIILIIL, "page_side_bar")) {
            MainPageMobHelperNewProxy.LIZ.LIZJ(Entrance.HOMEPAGE_LEFT_SIDEBAR);
        } else if (!Intrinsics.areEqual(strLJI, "page_side_bar") && Intrinsics.areEqual(MainPageMobHelperNewProxy.LJIILIIL, "page_side_bar")) {
            MainPageMobHelperNewProxy.LIZ.LIZLLL(2);
        }
        MainPageMobHelperNewProxy.LJIILIIL = strLJI;
    }

    public static final void onChanged$28(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        MainFragment mainFragment = (MainFragment) aObserverS273S0100000_46.l0;
        Integer num = (Integer) obj;
        mainFragment.getClass();
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeTopPageSelected position: ");
        sb.append(num);
        c1btg.LIZLLL("MainFragment", StringBuilderCache.release(sb));
        if (!((Boolean) HpFixTopTabPageSelectedFromTetris.LIZ.getValue()).booleanValue()) {
            int iIntValue = num.intValue();
            C788130Up6.LIZ.getClass();
            InterfaceC2209561BTb interfaceC2209561BTb = (InterfaceC2209561BTb) C788130Up6.LJFF(InterfaceC2209561BTb.class, mainFragment);
            if (interfaceC2209561BTb != null) {
                interfaceC2209561BTb.Po0(iIntValue);
            } else {
                c1btg.LIZ("MainFragment", "observeTopPageSelected pageChangeAbility is null");
            }
        }
    }

    public static final void onChanged$46(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        VEVideoEditViewV2 vEVideoEditViewV2 = (VEVideoEditViewV2) aObserverS273S0100000_46.l0;
        float fFloatValue = ((Float) obj).floatValue();
        int i = vEVideoEditViewV2.C;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    vEVideoEditViewV2.LJJIFFI(fFloatValue, vEVideoEditViewV2.D);
                }
            } else {
                vEVideoEditViewV2.s.v.getValue().totalSpeed = fFloatValue;
                C1AN3 c1an3 = vEVideoEditViewV2.w;
                long j = vEVideoEditViewV2.T;
                vEVideoEditViewV2.s.el1();
                c1an3.LIZJ(j);
                vEVideoEditViewV2.x.LLLLIL(vEVideoEditViewV2.w.LIZ, 0.0f);
                vEVideoEditViewV2.k.scrollToPosition(0);
            }
        } else {
            vEVideoEditViewV2.LJJIFFI(fFloatValue, 0);
            vEVideoEditViewV2.LJJIL();
        }
        vEVideoEditViewV2.LJIIJ();
        vEVideoEditViewV2.s.f12392m.setValue(Float.valueOf(fFloatValue));
    }

    public static final void onChanged$50(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        VEVideoEditViewV2 vEVideoEditViewV2 = (VEVideoEditViewV2) aObserverS273S0100000_46.l0;
        vEVideoEditViewV2.C = 1;
        vEVideoEditViewV2.s.ll1(1);
        int i = C0RFP.LIZ;
        String str = ShortVideoConfig.LJJIIZI;
        vEVideoEditViewV2.p = 0L;
        long jLIZ = C1AN3.LIZ(vEVideoEditViewV2.s.el1(), vEVideoEditViewV2.s.bl1());
        vEVideoEditViewV2.T = jLIZ;
        long j = vEVideoEditViewV2.H0;
        long j2 = vEVideoEditViewV2.L0;
        long j3 = j2 - j;
        vEVideoEditViewV2.W = j3;
        long jMin = Math.min(jLIZ, j3);
        vEVideoEditViewV2.W = jMin;
        vEVideoEditViewV2.U = j;
        vEVideoEditViewV2.V = j2;
        C1AN3 c1an3 = vEVideoEditViewV2.w;
        c1an3.LIZIZ = jMin;
        long j4 = vEVideoEditViewV2.T;
        vEVideoEditViewV2.s.el1();
        c1an3.LIZJ(j4);
        vEVideoEditViewV2.LJJIII();
        vEVideoEditViewV2.s.o.setValue(null);
        C1AMT c1amt = vEVideoEditViewV2.E;
        if (c1amt != null) {
            c1amt.LIZIZ();
        }
        vEVideoEditViewV2.LJIIJ();
        vEVideoEditViewV2.x1.LIZJ();
    }

    public static final void onChanged$52(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        Aweme aweme;
        String authorUid;
        Aweme aweme2;
        Aweme aweme3;
        if (((Boolean) obj).booleanValue()) {
            GoldLikePresenter goldLikePresenter = (GoldLikePresenter) aObserverS273S0100000_46.l0;
            VideoItemParams videoItemParams = goldLikePresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s610326577(...)");
            String aid = null;
            if (goldLikePresenter.shouldShow(videoItemParams)) {
                GoldLikePresenter goldLikePresenter2 = (GoldLikePresenter) aObserverS273S0100000_46.l0;
                if (goldLikePresenter2.isModuleVisible(goldLikePresenter2.a)) {
                    VideoItemParams videoItemParams2 = ((GoldLikePresenter) aObserverS273S0100000_46.l0).videoItemParams;
                    if (videoItemParams2 != null && (aweme3 = videoItemParams2.getAweme()) != null) {
                        authorUid = aweme3.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    VideoItemParams videoItemParams3 = ((GoldLikePresenter) aObserverS273S0100000_46.l0).videoItemParams;
                    if (videoItemParams3 != null) {
                        aweme2 = videoItemParams3.getAweme();
                    } else {
                        aweme2 = null;
                    }
                    C1AWC.LJ(authorUid, aweme2, "bottom_left");
                }
            } else {
                ((GoldLikePresenter) aObserverS273S0100000_46.l0).setModuleVisibility(8);
            }
            VideoItemParams videoItemParams4 = ((GoldLikePresenter) aObserverS273S0100000_46.l0).videoItemParams;
            if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null) {
                aid = aweme.getAid();
            }
            Intrinsics.checkNotNullParameter(String.valueOf(aid), "<set-?>");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1ANk, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1ANf, java.lang.Runnable] */
    public static final void onChanged$8(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        String str;
        final int i;
        final String str2;
        final C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        C715290Ruu c715290Ruu = (C715290Ruu) obj;
        c2182511ANa.getClass();
        if (c715290Ruu != null) {
            if (c715290Ruu.LIZ == 0) {
                c2182511ANa.LJIILJJIL();
                C713310Rri c713310Rri = (C713310Rri) c2182511ANa.LIZJ.getValue();
                if (c2182511ANa.LJIL.getVisibility() == 0) {
                    c2182511ANa.LJJJJL.post(c2182511ANa.LJJLIIIJJIZ);
                    return;
                }
                if (c713310Rri == null || c713310Rri.LJI != 0 || ((str = c713310Rri.LJIILJJIL) != null && StringsKt__StringsJVMKt.startsWith$default(str, "trans", false, 2, null))) {
                    ?? r1 = new Runnable() { // from class: X.1ANk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c2182511ANa.LJJII((int) c2182511ANa.LJJII.LIZJ(), false);
                            if (!c2182511ANa.LIZ()) {
                                c2182511ANa.LJI.postDelayed(this, 0L);
                            }
                        }
                    };
                    c2182511ANa.LJJIIZI = r1;
                    c2182511ANa.LJI.post(r1);
                    return;
                }
                int[] iArr = c713310Rri.LIZ;
                if (iArr != null && iArr.length > 0) {
                    i = iArr[0];
                } else {
                    i = -1;
                }
                String[] strArr = c713310Rri.LIZIZ;
                if (strArr != null && strArr.length > 0) {
                    str2 = strArr[0];
                } else {
                    str2 = "";
                }
                ?? r12 = new Runnable(i, str2) { // from class: X.1ANf
                    public CallbackRunnable _d_p;
                    public final String a;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        long jLIZJ = this.b.LJJII.LIZJ();
                        VEEffectSeekLayout vEEffectSeekLayout = this.b.LJIIIIZZ;
                        String str3 = this.a;
                        int i2 = (int) jLIZJ;
                        if (!vEEffectSeekLayout.f.isEmpty()) {
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            C715310Ruw.LJ("seekToPosWithIndex", new AObjectS80S1200000_46(vEEffectSeekLayout, objectRef, str3, 2));
                            T t2 = objectRef.element;
                            if (t2 != 0) {
                                ((EffectPointModel) t2).setUiEndPoint(i2);
                            }
                            vEEffectSeekLayout.a.postInvalidate();
                        }
                        vEEffectSeekLayout.LJI(i2);
                        this.b.LJI.post(this);
                    }

                    {
                        this.a = str2;
                    }
                };
                c2182511ANa.LJJIIZ = r12;
                c2182511ANa.LJI.post(r12);
                return;
            }
            c2182511ANa.LJIILJJIL();
        }
    }

    public static final void onChanged$18(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        String str;
        if (((Boolean) obj).booleanValue()) {
            FeedC2RecommendEntryDragPresenter feedC2RecommendEntryDragPresenter = (FeedC2RecommendEntryDragPresenter) aObserverS273S0100000_46.l0;
            AnimatorSet animatorSet = feedC2RecommendEntryDragPresenter.w;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = feedC2RecommendEntryDragPresenter.x;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            Keva keva = C1BM6.LIZ;
            ObjectAnimator objectAnimatorLIZ = C1BM6.LIZ(feedC2RecommendEntryDragPresenter.f10032t, 0.0f, 200L);
            C902903Ya.LIZ(objectAnimatorLIZ, new ALambdaS930S0100000_46(feedC2RecommendEntryDragPresenter, 420));
            objectAnimatorLIZ.start();
            FeedC2RecommendEntryDragPresenter feedC2RecommendEntryDragPresenter2 = (FeedC2RecommendEntryDragPresenter) aObserverS273S0100000_46.l0;
            feedC2RecommendEntryDragPresenter2.getClass();
            if (C2RecommendEntryLongPressPanelSettingExp.LIZ()) {
                str = "已隐藏，可长按视频管理";
            } else {
                str = "已隐藏，可在通用设置管理";
            }
            if (feedC2RecommendEntryDragPresenter2.getQContext().context() != null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, feedC2RecommendEntryDragPresenter2.getQContext().context(), str, null, null, 0, false, new DuxToastTopLocation(0, C1BMF.LIZ), false, 188, null);
            }
            C1516505pw.LIZIZ(false);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("to_status", "off");
            C2207391BKs.LIZ(eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("enter_method", "homepage_hot_slide_hide");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("square_interected_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryDragPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryDragPresenter", "updateSettingSwitchStatus", "()V", "0");
            Keva keva2 = C2207481BLb.LIZ;
            C2207481BLb.LJ("slide_hide", C1BM6.LIZLLL(((FeedC2RecommendEntryDragPresenter) aObserverS273S0100000_46.l0).f10032t), true);
        }
    }

    public static final void onChanged$23(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        boolean z;
        String strCurrentShowTab;
        String bottomTabName = (String) obj;
        Intrinsics.checkNotNullParameter(bottomTabName, "bottomTabName");
        String strLIZIZ = C2208711BPu.LIZIZ(bottomTabName);
        if (strLIZIZ != null) {
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(C2208461BOv.LIZIZ().LIZJ(), 1);
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                C1BTG.LIZIZ.LIZLLL("TabEdit", "[Bottom2TabReplace] observeBottomTabLongClick curBottom2Tab is null or empty");
                return;
            }
            if (!Intrinsics.areEqual(strLIZIZ, str)) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Bottom2TabReplace] observeBottomTabLongClick tabId ");
                sb.append(strLIZIZ);
                sb.append(" not equal curBottom2Tab ");
                sb.append(str);
                c1btg.LIZLLL("TabEdit", StringBuilderCache.release(sb));
                return;
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null || !(!Intrinsics.areEqual(strCurrentShowTab, "homepage_home"))) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab(true);
                } else {
                    strCurrentShowTab = "";
                }
            }
            ((MPFBottom2TabReplaceComponent) aObserverS273S0100000_46.l0).Li0(new C20640815j1(strCurrentShowTab, "long_press_tab", str));
        }
    }

    public static final void onChanged$39(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        VideoEditView videoEditView = (VideoEditView) aObserverS273S0100000_46.l0;
        float fFloatValue = ((Float) obj).floatValue();
        int i = videoEditView.T;
        if (i == 1) {
            videoEditView.g.v.getValue().totalSpeed = fFloatValue;
        } else {
            C1AMT c1amt = videoEditView.L0;
            c1amt.LIZLLL = fFloatValue;
            if (i == 0) {
                videoEditView.g.il1(c1amt, 0);
            }
        }
        if (videoEditView.T == 1) {
            videoEditView.D.LIZIZ(videoEditView.g.el1(), videoEditView.g.bl1());
            videoEditView.K.LLLLLIL(videoEditView.D.LIZIZ);
            videoEditView.F.scrollToPosition(0);
        } else {
            videoEditView.D.LIZJ(videoEditView.T, videoEditView.g.bl1().get(videoEditView.U).c, videoEditView.L0.LIZLLL, videoEditView.g.bl1().get(videoEditView.U).LJI(true));
            videoEditView.L.LLLLL(videoEditView.D.LIZIZ, videoEditView.g.bl1().get(videoEditView.U));
            videoEditView.G.scrollToPosition(0);
        }
        videoEditView.LJIIL(0, videoEditView.T2, (videoEditView.b - r0) - C2182331AMi.LIZJ, true);
        videoEditView.LJII();
        if (videoEditView.T == 0) {
            videoEditView.D.LIZ.put(videoEditView.g.bl1().get(videoEditView.U).LJI(true), Float.valueOf(videoEditView.L0.LIZLLL));
        }
        videoEditView.g.f12392m.setValue(Float.valueOf(fFloatValue));
    }

    public static final void onChanged$48(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        VEVideoEditViewV2 vEVideoEditViewV2 = (VEVideoEditViewV2) aObserverS273S0100000_46.l0;
        VideoSegment videoSegment = (VideoSegment) obj;
        vEVideoEditViewV2.LJJ(videoSegment, false);
        vEVideoEditViewV2.C = 1;
        vEVideoEditViewV2.s.ll1(1);
        vEVideoEditViewV2.s.al1(videoSegment.LJI(true));
        int i = C0RFP.LIZ;
        String str = ShortVideoConfig.LJJIIZI;
        vEVideoEditViewV2.p = 0L;
        long jLIZ = C1AN3.LIZ(vEVideoEditViewV2.s.el1(), vEVideoEditViewV2.s.bl1());
        vEVideoEditViewV2.T = jLIZ;
        long jLIZIZ = vEVideoEditViewV2.LIZIZ(Math.min(jLIZ, 3600000L), false);
        vEVideoEditViewV2.W = jLIZIZ;
        C1AN3 c1an3 = vEVideoEditViewV2.w;
        c1an3.LIZIZ = jLIZIZ;
        long j = vEVideoEditViewV2.T;
        vEVideoEditViewV2.s.el1();
        c1an3.LIZJ(j);
        vEVideoEditViewV2.LJJIII();
        long j2 = vEVideoEditViewV2.W;
        long j3 = vEVideoEditViewV2.T;
        long j4 = j2 - 0;
        vEVideoEditViewV2.W = j4;
        vEVideoEditViewV2.W = Math.min(j3, j4);
        vEVideoEditViewV2.U = 0L;
        vEVideoEditViewV2.V = j2;
        vEVideoEditViewV2.k.scrollToPosition(0);
        C1783040wOJ c1783040wOJ = vEVideoEditViewV2.x;
        float f = vEVideoEditViewV2.w.LIZ;
        c1783040wOJ.getClass();
        if (!Lists.isEmpty(c1783040wOJ.f)) {
            ((ArrayList) c1783040wOJ.f).remove(videoSegment);
            c1783040wOJ.LLLLIL(f, 0.0f);
        }
        vEVideoEditViewV2.s.q.setValue(videoSegment);
        C1AMT c1amt = vEVideoEditViewV2.E;
        if (c1amt != null) {
            c1amt.LIZIZ();
        }
        vEVideoEditViewV2.LJIIJ();
    }

    public static final void onChanged$51(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        VEVideoEditViewV2 vEVideoEditViewV2 = (VEVideoEditViewV2) aObserverS273S0100000_46.l0;
        vEVideoEditViewV2.LJJ(vEVideoEditViewV2.s.bl1().get(vEVideoEditViewV2.D), true);
        vEVideoEditViewV2.C = 1;
        vEVideoEditViewV2.s.ll1(1);
        C1AMT c1amt = vEVideoEditViewV2.E;
        float f = vEVideoEditViewV2.U;
        float f2 = c1amt.LIZLLL;
        c1amt.LIZ = (long) (f * f2);
        c1amt.LIZIZ = (long) (vEVideoEditViewV2.V * f2);
        vEVideoEditViewV2.s.il1(c1amt, vEVideoEditViewV2.D);
        int i = C0RFP.LIZ;
        String str = ShortVideoConfig.LJJIIZI;
        vEVideoEditViewV2.p = 0L;
        long jLIZ = C1AN3.LIZ(vEVideoEditViewV2.s.el1(), vEVideoEditViewV2.s.bl1());
        vEVideoEditViewV2.T = jLIZ;
        long jLIZIZ = vEVideoEditViewV2.LIZIZ(Math.min(jLIZ, 3600000L), false);
        vEVideoEditViewV2.W = jLIZIZ;
        C1AN3 c1an3 = vEVideoEditViewV2.w;
        c1an3.LIZIZ = jLIZIZ;
        vEVideoEditViewV2.U = 0L;
        vEVideoEditViewV2.V = jLIZIZ;
        long j = vEVideoEditViewV2.T;
        vEVideoEditViewV2.s.el1();
        c1an3.LIZJ(j);
        vEVideoEditViewV2.LJJIII();
        vEVideoEditViewV2.k.scrollToPosition(0);
        vEVideoEditViewV2.x.LLLLIL(vEVideoEditViewV2.w.LIZ, 0.0f);
        vEVideoEditViewV2.s.p.setValue(null);
        C1AMT c1amt2 = vEVideoEditViewV2.E;
        if (c1amt2 != null) {
            c1amt2.LIZIZ();
        }
        vEVideoEditViewV2.LJIIJ();
        vEVideoEditViewV2.x1.LIZJ();
    }

    public static final void onChanged$53(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        String aid;
        String aid2;
        String aid3;
        String aid4;
        String aid5;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        kotlin.Pair it = (kotlin.Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).floatValue() > 60.0f) {
            Object second = it.getSecond();
            VideoItemParams videoItemParams = ((GoldLikePresenter) aObserverS273S0100000_46.l0).videoItemParams;
            String aid6 = null;
            if (videoItemParams != null && (aweme4 = videoItemParams.getAweme()) != null) {
                aid = aweme4.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(second, aid)) {
                LruCache<String, C1AWZ> lruCache = C1AWY.LIZ;
                VideoItemParams videoItemParams2 = ((GoldLikePresenter) aObserverS273S0100000_46.l0).videoItemParams;
                if (videoItemParams2 != null && (aweme3 = videoItemParams2.getAweme()) != null) {
                    aid2 = aweme3.getAid();
                } else {
                    aid2 = null;
                }
                C1AWZ c1awzLIZ = C1AWY.LIZ(aid2);
                if (c1awzLIZ == null || !c1awzLIZ.LIZ) {
                    VideoItemParams videoItemParams3 = ((GoldLikePresenter) aObserverS273S0100000_46.l0).videoItemParams;
                    if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                        aid3 = aweme2.getAid();
                    } else {
                        aid3 = null;
                    }
                    C1AWZ c1awzLIZ2 = C1AWY.LIZ(aid3);
                    if ((c1awzLIZ2 == null || !c1awzLIZ2.LIZIZ) && GoldLikeStorageUtils.LIZ(true) < ((Number) GoldLikeStorageUtils.LJ.getValue()).intValue() && !GoldLikeStorageUtils.LIZLLL()) {
                        Aweme aweme5 = ((GoldLikePresenter) aObserverS273S0100000_46.l0).f;
                        if (aweme5 != null) {
                            aid4 = aweme5.getAid();
                        } else {
                            aid4 = null;
                        }
                        C1AWZ c1awzLIZ3 = C1AWY.LIZ(aid4);
                        if (c1awzLIZ3 == null || !c1awzLIZ3.LIZJ) {
                            Aweme aweme6 = ((GoldLikePresenter) aObserverS273S0100000_46.l0).f;
                            if (aweme6 != null) {
                                aid5 = aweme6.getAid();
                            } else {
                                aid5 = null;
                            }
                            C1AWY.LIZIZ(aid5, true, false, false);
                            ((GoldLikePresenter) aObserverS273S0100000_46.l0).setModuleVisibility(0);
                            ((GoldLikePresenter) aObserverS273S0100000_46.l0).U(false);
                            GoldLikePresenter goldLikePresenter = (GoldLikePresenter) aObserverS273S0100000_46.l0;
                            VideoItemParams videoItemParams4 = goldLikePresenter.videoItemParams;
                            if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null) {
                                aid6 = aweme.getAid();
                            }
                            goldLikePresenter.h = aid6;
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$54(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        String aid;
        String aid2;
        String aid3;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        String awemeId = (String) obj;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        VideoItemParams videoItemParams = ((GoldLikePresenter) aObserverS273S0100000_46.l0).videoItemParams;
        String aid4 = null;
        if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(awemeId, aid)) {
            LruCache<String, C1AWZ> lruCache = C1AWY.LIZ;
            VideoItemParams videoItemParams2 = ((GoldLikePresenter) aObserverS273S0100000_46.l0).videoItemParams;
            if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            C1AWZ c1awzLIZ = C1AWY.LIZ(aid2);
            if (c1awzLIZ == null || !c1awzLIZ.LIZ) {
                C1AWZ c1awzLIZ2 = C1AWY.LIZ(awemeId);
                if (c1awzLIZ2 == null || !c1awzLIZ2.LIZIZ) {
                    Aweme aweme4 = ((GoldLikePresenter) aObserverS273S0100000_46.l0).f;
                    if (aweme4 != null) {
                        aid3 = aweme4.getAid();
                    } else {
                        aid3 = null;
                    }
                    C1AWY.LIZIZ(aid3, true, false, true);
                    ((GoldLikePresenter) aObserverS273S0100000_46.l0).setModuleVisibility(0);
                    ((GoldLikePresenter) aObserverS273S0100000_46.l0).U(true);
                    GoldLikePresenter goldLikePresenter = (GoldLikePresenter) aObserverS273S0100000_46.l0;
                    VideoItemParams videoItemParams3 = goldLikePresenter.videoItemParams;
                    if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null) {
                        aid4 = aweme.getAid();
                    }
                    goldLikePresenter.h = aid4;
                }
            }
        }
    }

    public static final void onChanged$0(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        FrameLayout frameLayout;
        int iLJFF;
        if (((Boolean) obj).booleanValue()) {
            C1BM7 c1bm7 = (C1BM7) aObserverS273S0100000_46.l0;
            FrameLayout frameLayout2 = c1bm7.q;
            if (frameLayout2 != null) {
                frameLayout2.setAlpha(0.0f);
            }
            FrameLayout frameLayout3 = c1bm7.r;
            if (frameLayout3 != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (ScreenUtils.getScreenWidth(frameLayout3.getContext()) * 0.33f), -1);
                layoutParams.gravity = 8388613;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams);
            }
            FrameLayout frameLayout4 = c1bm7.s;
            if (frameLayout4 != null && (frameLayout = c1bm7.u) != null) {
                int height = frameLayout.getHeight();
                FrameLayout frameLayout5 = c1bm7.u;
                if (frameLayout5 != null) {
                    int width = frameLayout5.getWidth();
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C2RecommendEntryHotZoneExp.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int iRoundToInt2 = (height - iRoundToInt) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C2RecommendEntryHotZoneExp.LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                        C2ViewHelper.LIZ.getClass();
                        iLJFF = C2ViewHelper.LJFF() + iRoundToInt;
                        iRoundToInt = C2ViewHelper.LJII(null);
                    } else {
                        C2ViewHelper.LIZ.getClass();
                        iLJFF = C2ViewHelper.LJFF();
                    }
                    int iRoundToInt3 = width + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    ViewGroup.LayoutParams layoutParams2 = frameLayout4.getLayoutParams();
                    layoutParams2.height = iRoundToInt2;
                    UnitExtensionKt.setMargins(frameLayout4, 0, iLJFF + iRoundToInt, iRoundToInt3, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, layoutParams2);
                }
            }
            final C1BM7 c1bm72 = (C1BM7) aObserverS273S0100000_46.l0;
            ObjectAnimator objectAnimator = c1bm72.w;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = c1bm72.x;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            Keva keva = C1BM6.LIZ;
            ObjectAnimator objectAnimatorLIZ = C1BM6.LIZ(c1bm72.q, 1.0f, 50L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorLIZ, new AnimatorListenerAdapter() { // from class: X.0wAh
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FrameLayout frameLayout6 = c1bm72.q;
                    if (frameLayout6 != null) {
                        ViewExtensionsKt.LJIIIIZZ(frameLayout6);
                    }
                }
            });
            c1bm72.w = objectAnimatorLIZ;
            objectAnimatorLIZ.start();
            return;
        }
        final C1BM7 c1bm73 = (C1BM7) aObserverS273S0100000_46.l0;
        ObjectAnimator objectAnimator3 = c1bm73.w;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        ObjectAnimator objectAnimator4 = c1bm73.x;
        if (objectAnimator4 != null) {
            objectAnimator4.cancel();
        }
        Keva keva2 = C1BM6.LIZ;
        ObjectAnimator objectAnimatorLIZ2 = C1BM6.LIZ(c1bm73.q, 0.0f, 50L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorLIZ2, new AnimatorListenerAdapter() { // from class: X.0wAg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                FrameLayout frameLayout6 = c1bm73.q;
                if (frameLayout6 != null) {
                    ViewExtensionsKt.makeGone(frameLayout6);
                }
            }
        });
        c1bm73.x = objectAnimatorLIZ2;
        objectAnimatorLIZ2.start();
    }

    public static final void onChanged$17(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            FeedC2RecommendEntryDragPresenter feedC2RecommendEntryDragPresenter = (FeedC2RecommendEntryDragPresenter) aObserverS273S0100000_46.l0;
            Keva keva = C1BM6.LIZ;
            feedC2RecommendEntryDragPresenter.y = C1BM6.LIZJ(feedC2RecommendEntryDragPresenter.f10032t);
            Keva keva2 = C2207481BLb.LIZ;
            if (!C2207481BLb.LJIIIIZZ()) {
                FeedC2RecommendEntryDragPresenter feedC2RecommendEntryDragPresenter2 = (FeedC2RecommendEntryDragPresenter) aObserverS273S0100000_46.l0;
                AnimatorSet animatorSet = feedC2RecommendEntryDragPresenter2.w;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = feedC2RecommendEntryDragPresenter2.x;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                ObjectAnimator objectAnimatorLIZ = C1BM6.LIZ(feedC2RecommendEntryDragPresenter2.f10032t, 0.6f, 50L);
                ObjectAnimator[] objectAnimatorArrLJ = C1BM6.LJ(feedC2RecommendEntryDragPresenter2.f10032t, 0.95f, 0.95f);
                AnimatorSet animatorSet3 = new AnimatorSet();
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.add(objectAnimatorLIZ);
                spreadBuilder.addSpread(objectAnimatorArrLJ);
                animatorSet3.playTogether((Animator[]) spreadBuilder.toArray(new Animator[spreadBuilder.size()]));
                feedC2RecommendEntryDragPresenter2.w = animatorSet3;
                animatorSet3.start();
                return;
            }
            return;
        }
        Keva keva3 = C2207481BLb.LIZ;
        if (!C2207481BLb.LJIIIIZZ()) {
            FeedC2RecommendEntryDragPresenter feedC2RecommendEntryDragPresenter3 = (FeedC2RecommendEntryDragPresenter) aObserverS273S0100000_46.l0;
            AnimatorSet animatorSet4 = feedC2RecommendEntryDragPresenter3.w;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
            AnimatorSet animatorSet5 = feedC2RecommendEntryDragPresenter3.x;
            if (animatorSet5 != null) {
                animatorSet5.cancel();
            }
            Keva keva4 = C1BM6.LIZ;
            ObjectAnimator objectAnimatorLIZ2 = C1BM6.LIZ(feedC2RecommendEntryDragPresenter3.f10032t, 1.0f, 50L);
            ObjectAnimator[] objectAnimatorArrLJ2 = C1BM6.LJ(feedC2RecommendEntryDragPresenter3.f10032t, 1.0f, 1.0f);
            AnimatorSet animatorSet6 = new AnimatorSet();
            SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
            spreadBuilder2.add(objectAnimatorLIZ2);
            spreadBuilder2.addSpread(objectAnimatorArrLJ2);
            animatorSet6.playTogether((Animator[]) spreadBuilder2.toArray(new Animator[spreadBuilder2.size()]));
            feedC2RecommendEntryDragPresenter3.x = animatorSet6;
            animatorSet6.start();
        }
        FeedC2RecommendEntryDragPresenter feedC2RecommendEntryDragPresenter4 = (FeedC2RecommendEntryDragPresenter) aObserverS273S0100000_46.l0;
        if (feedC2RecommendEntryDragPresenter4.y != null) {
            Keva keva5 = C1BM6.LIZ;
            float[] fArrLIZJ = C1BM6.LIZJ(feedC2RecommendEntryDragPresenter4.f10032t);
            float[] fArr = feedC2RecommendEntryDragPresenter4.y;
            if (fArr == null) {
                return;
            }
            if (!Arrays.equals(fArrLIZJ, fArr)) {
                Map mapLIZLLL = C1BM6.LIZLLL(feedC2RecommendEntryDragPresenter4.f10032t);
                float f = fArr[0];
                AhaUtil.Companion.getClass();
                int iLIZIZ = C1865690yXc.LIZIZ(f);
                float f2 = fArr[1];
                int iLIZIZ2 = C1865690yXc.LIZIZ(f2);
                mapLIZLLL.put("dip_to_search_before", String.valueOf(iLIZIZ));
                mapLIZLLL.put("dip_to_head_before", String.valueOf(iLIZIZ2));
                mapLIZLLL.put("distance_to_search_before", String.valueOf((int) f));
                mapLIZLLL.put("distance_to_head_before", String.valueOf((int) f2));
                C2207481BLb.LJ("change_position", mapLIZLLL, false);
            }
        }
        feedC2RecommendEntryDragPresenter4.y = null;
    }

    public static final void onChanged$38(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        float fLJIIIIZZ;
        float f;
        VideoEditView videoEditView = (VideoEditView) aObserverS273S0100000_46.l0;
        Long l = (Long) obj;
        videoEditView.getClass();
        if (l != null) {
            videoEditView.S = l.longValue();
            CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->getOriginVideoPlayProgress: duration: %d", Long.valueOf(videoEditView.S)));
            int i = videoEditView.T;
            long j = videoEditView.S;
            if (!videoEditView.w) {
                CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->updateCurPointerLocation: editState: %d, currentOriginProgress: %d", Integer.valueOf(i), Long.valueOf(j)));
                if (j != -1 && j != 1) {
                    float f2 = 0.0f;
                    if (i == 1) {
                        C2182321AMh c2182321AMh = videoEditView.D;
                        List<VideoSegment> listBl1 = videoEditView.g.bl1();
                        float fEl1 = videoEditView.g.el1();
                        c2182321AMh.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < listBl1.size(); i2++) {
                            if (!listBl1.get(i2).j) {
                                arrayList.add(listBl1.get(i2));
                            }
                        }
                        long j2 = j;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList.size()) {
                                long jLJ = (long) ((r14.LJ() - r14.LJIIIIZZ()) / (((VideoSegment) arrayList.get(i3)).LJII() * fEl1));
                                if (j2 <= jLJ) {
                                    break;
                                }
                                f2 += jLJ / c2182321AMh.LJ;
                                j2 -= jLJ;
                                i3++;
                            } else {
                                i3 = 0;
                                break;
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            if (i3 == 0 && ((VideoSegment) arrayList.get(i3)).LJIIIIZZ() != 0) {
                                fLJIIIIZZ = j2;
                                f = c2182321AMh.LJ;
                            } else {
                                fLJIIIIZZ = j2 - ((VideoSegment) arrayList.get(i3)).LJIIIIZZ();
                                f = c2182321AMh.LJ;
                            }
                            f2 += fLJIIIIZZ / (fEl1 * f);
                        }
                        f2 -= videoEditView.P;
                    } else if (i == 2 || i == 0) {
                        f2 = ((j * 1.0f) / videoEditView.D.LJ) - videoEditView.P;
                    }
                    InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VEEffectSeekLayout->updateCurPointerLocation2: width = ");
                    sb.append(f2);
                    sb.append(";time = ");
                    sb.append(j);
                    sb.append(" startSlideX = ");
                    sb.append(videoEditView.j.getStartX());
                    sb.append(" startToZero = ");
                    sb.append(videoEditView.P);
                    interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
                    videoEditView.LJIIIIZZ(videoEditView.j.getStartX() + f2, false);
                }
            }
        }
    }

    public static final void onChanged$55(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        boolean z;
        String authorUid;
        String str;
        boolean z2;
        AwemeLiteStruct liteInfoV2;
        Aweme aweme;
        AwemeLiteStruct liteInfoV22;
        if (((Boolean) obj).booleanValue()) {
            SendGoldPresenter sendGoldPresenter = (SendGoldPresenter) aObserverS273S0100000_46.l0;
            VideoItemParams videoItemParams = sendGoldPresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-158241952(...)");
            ViewGroup viewGroup = null;
            String aid = null;
            if (sendGoldPresenter.shouldShow(videoItemParams)) {
                SendGoldPresenter sendGoldPresenter2 = (SendGoldPresenter) aObserverS273S0100000_46.l0;
                VideoItemParams videoItemParams2 = sendGoldPresenter2.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams2, "access$getVideoItemParams$p$s-158241952(...)");
                sendGoldPresenter2.tryShowModule(videoItemParams2);
                SendGoldPresenter sendGoldPresenter3 = (SendGoldPresenter) aObserverS273S0100000_46.l0;
                Aweme aweme2 = sendGoldPresenter3.f;
                if (aweme2 != null && (liteInfoV2 = aweme2.getLiteInfoV2()) != null && liteInfoV2.hasInteractionGiftTab && (aweme = sendGoldPresenter3.f) != null && (liteInfoV22 = aweme.getLiteInfoV2()) != null && liteInfoV22.showInteractionGiftTab) {
                    z = true;
                } else {
                    z = false;
                }
                sendGoldPresenter3.g = z;
                String eventType = sendGoldPresenter3.videoItemParams.getEventType();
                Aweme aweme3 = sendGoldPresenter3.f;
                if (aweme3 != null) {
                    authorUid = aweme3.getAuthorUid();
                } else {
                    authorUid = null;
                }
                Aweme aweme4 = sendGoldPresenter3.f;
                if (aweme4 != null) {
                    aid = aweme4.getAid();
                }
                boolean zU = sendGoldPresenter3.U();
                if (sendGoldPresenter3.g) {
                    str = "gold_coins";
                } else {
                    str = "free_goid_coins";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (eventType == null) {
                    eventType = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                if (authorUid == null) {
                    authorUid = "";
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                if (aid == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("item_id", aid);
                eventMapBuilderNewBuilder.appendParam("is_from_task_list", zU ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("button_content", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_coins_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldCoinsShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
                FragmentActivity fragmentActivityActivity = sendGoldPresenter3.getQContext().activity();
                if ((fragmentActivityActivity instanceof FragmentActivity) && fragmentActivityActivity != null) {
                    C788130Up6.LIZ.getClass();
                    InterfaceC1659480tB1 interfaceC1659480tB1 = (InterfaceC1659480tB1) C788130Up6.LJFF(InterfaceC1659480tB1.class, fragmentActivityActivity);
                    if (interfaceC1659480tB1 != null && interfaceC1659480tB1.LLIIL(fragmentActivityActivity)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (!Keva.getRepo("repo_lite_send_gold").getBoolean("key_send_gold_shine_familiar", false)) {
                            Keva.getRepo("repo_lite_send_gold").storeBoolean("key_send_gold_shine_familiar", true);
                            sendGoldPresenter3.V();
                            return;
                        }
                        return;
                    }
                    if (Keva.getRepo("repo_lite_send_gold").getBoolean("key_send_gold_shine_feed", false)) {
                        return;
                    }
                    Keva.getRepo("repo_lite_send_gold").storeBoolean("key_send_gold_shine_feed", true);
                    sendGoldPresenter3.V();
                    return;
                }
                return;
            }
            ViewGroup viewGroup2 = ((SendGoldPresenter) aObserverS273S0100000_46.l0).a;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.1ANg, com.ss.android.vesdk.VECommonCallback] */
    public static final void onChanged$6(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        EffectChooseVideoCoverView effectChooseVideoCoverView;
        final C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        Boolean bool = (Boolean) obj;
        c2182511ANa.getClass();
        if (bool != null) {
            final boolean zBooleanValue = bool.booleanValue();
            c2182511ANa.LJJIJIIJIL = zBooleanValue;
            if (!zBooleanValue) {
                c2182511ANa.LJIIZILJ.setVisibility(8);
                c2182511ANa.LJIJ.setVisibility(8);
            }
            C0SVS.LIZIZ(c2182511ANa.LJIIJ, zBooleanValue, c2182511ANa.LJFF(), c2182511ANa.LJJIJ, new Consumer() { // from class: X.1ANZ
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj2) {
                    C2182511ANa c2182511ANa2 = c2182511ANa;
                    if (zBooleanValue) {
                        c2182511ANa2.LJIIZILJ.setVisibility(0);
                        c2182511ANa2.LJIJ.setVisibility(0);
                    } else {
                        c2182511ANa2.getClass();
                    }
                }
            });
            if (zBooleanValue) {
                C0GX3 c0gx3 = c2182511ANa.LJJJLIIL;
                if (c0gx3 != null) {
                    c0gx3.LJJLIL(c2182511ANa.LJJJLL);
                }
                if (c2182511ANa.LJIIIIZZ != null) {
                    c2182511ANa.LIZLLL.setValue(C715290Ruu.LIZLLL(0L));
                    c2182511ANa.LJJII(0, false);
                    C0SVS.LIZ(c2182511ANa.LJIIJJI, true);
                    ImageView imageView = c2182511ANa.LJIIJJI;
                    if (imageView != null && !c2182511ANa.LJJLIIIJ) {
                        imageView.setVisibility(0);
                    }
                }
                c2182511ANa.LJIJ();
                if (c2182511ANa.LJJIIJ == null) {
                    ?? r1 = new VECommonCallback() { // from class: X.1ANg
                        @Override // com.ss.android.vesdk.VECommonCallback
                        public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                            VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.ss.android.vesdk.VECommonCallback
                        public final void onCallback(int i, int i2, float f, String str) {
                            C2182511ANa c2182511ANa2 = c2182511ANa;
                            if (i == 4098) {
                                C713310Rri c713310Rri = (C713310Rri) c2182511ANa2.LIZJ.getValue();
                                if (c2182511ANa2.LJJIJIIJIL) {
                                    if (c713310Rri == null || c713310Rri.LJI != 0) {
                                        c2182511ANa2.LJI.post(new ARunnableS382S0100000_46(c2182511ANa2, 9));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            c2182511ANa2.getClass();
                        }
                    };
                    c2182511ANa.LJJIIJ = r1;
                    c2182511ANa.LJJIFFI.LJJJI(r1);
                }
            } else {
                C0GX3 c0gx32 = c2182511ANa.LJJJLIIL;
                if (c0gx32 != null) {
                    c0gx32.LJJIJIIJIL(c2182511ANa.LJJJLL);
                }
            }
            if (bool.booleanValue()) {
                c2182511ANa.LJJIJL.ib0(C719470S3y.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c2182511ANa.LJJIJIL.getResources(), R.color.__res_0x7f061bc6), c2182511ANa.LJI(), c2182511ANa.LJFF(), c2182511ANa.LJII(), AVScreenAdaptPresenter.LIZ.LIZLLL(), 0, false, false, 960));
                c2182511ANa.LJIL.LJJIIJZLJL();
            } else {
                c2182511ANa.LJJIJL.ib0(C719470S3y.LIZ(ViewCompat.MEASURED_STATE_MASK, c2182511ANa.LJI(), c2182511ANa.LJFF(), c2182511ANa.LJII(), AVScreenAdaptPresenter.LIZ.LIZLLL()));
            }
            if (bool.booleanValue()) {
                if (c2182511ANa.LIZ.getVideoEditorType() == 13 || (c2182511ANa.LIZ.isCutVideoFeature() && c2182511ANa.LJJLIIIIJ)) {
                    c2182511ANa.LJJLIIIIJ = false;
                    if (c2182511ANa.LJJIII != null && (effectChooseVideoCoverView = c2182511ANa.LJIJJLI) != null && effectChooseVideoCoverView.getAdapter() != null) {
                        c2182511ANa.LJIILLIIL();
                        VideoCoverDataSource videoCoverDataSource = c2182511ANa.LJJIII;
                        videoCoverDataSource.LIZ.reset();
                        videoCoverDataSource.LIZJ = false;
                        ReplaySubject<kotlin.Pair<Integer, Bitmap>> replaySubjectCreate = ReplaySubject.create();
                        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
                        videoCoverDataSource.LIZIZ = replaySubjectCreate;
                        if (c2182511ANa.LJIJJLI.getAdapter() instanceof C1AN8) {
                            C1AN8 c1an8 = (C1AN8) c2182511ANa.LJIJJLI.getAdapter();
                            c1an8.g = c1an8.a.LIZ().subscribe(new AConsumerS133S0100000_46(c1an8, BuildConfig.VERSION_CODE));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [X.1ANh] */
    public static final void onChanged$7(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        int i;
        String str;
        final C2182511ANa c2182511ANa = (C2182511ANa) aObserverS273S0100000_46.l0;
        final C713310Rri c713310Rri = (C713310Rri) obj;
        c2182511ANa.getClass();
        if (c713310Rri != null) {
            final long j = c713310Rri.LIZJ;
            int i2 = c713310Rri.LJI;
            if (i2 == 0) {
                try {
                    int[] iArr = c713310Rri.LIZ;
                    if (iArr != null && iArr.length > 0) {
                        i = iArr[0];
                    } else {
                        i = -1;
                    }
                    String[] strArr = c713310Rri.LIZIZ;
                    if (strArr != null && strArr.length > 0) {
                        str = strArr[0];
                    } else {
                        str = "";
                    }
                    c2182511ANa.LJIIIIZZ.LIZ(i, c713310Rri.LJ, c713310Rri.LJIIIIZZ, str, c713310Rri.LJII);
                    return;
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.vee1", "lam3filefopobs7", "java/lang/NullPointerException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(e.getMessage());
                    sb.append(" ");
                    sb.append(c713310Rri.toString());
                    throw new NullPointerException(StringBuilderCache.release(sb));
                }
            }
            if (i2 == 5) {
                c2182511ANa.LJIJJ(C1ANX.LJ(c713310Rri.LJ, c713310Rri.LJFF), true, true);
                return;
            }
            if (i2 == 7) {
                c2182511ANa.LJIL.LJJ(false, true, null);
                return;
            }
            if (i2 == 8) {
                c2182511ANa.LJIIIIZZ.setVisibility(8);
                c2182511ANa.LJIL.setVisibility(0);
                c2182511ANa.LJIIZILJ((int) c713310Rri.LJ, (int) c713310Rri.LJFF);
                c2182511ANa.LJIL.LJJ(false, true, new Consumer() { // from class: X.1ANh
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj2) {
                        int i3;
                        String str2;
                        C2182511ANa c2182511ANa2 = c2182511ANa;
                        C713310Rri c713310Rri2 = c713310Rri;
                        long j2 = j;
                        c2182511ANa2.getClass();
                        int[] iArr2 = c713310Rri2.LIZ;
                        if (iArr2 != null && iArr2.length > 0) {
                            i3 = iArr2[0];
                        } else {
                            i3 = -1;
                        }
                        String[] strArr2 = c713310Rri2.LIZIZ;
                        if (strArr2 != null && strArr2.length > 0) {
                            str2 = strArr2[0];
                        } else {
                            str2 = "";
                        }
                        c2182511ANa2.LJIIIIZZ.LIZ(i3, j2, c713310Rri2.LJIIIIZZ, str2, c713310Rri2.LJII);
                        c2182511ANa2.LJIL.LJJ(true, true, null);
                    }
                });
                return;
            }
            ArrayList<EffectPointModel> effectPointModels = c2182511ANa.LJIIIIZZ.getEffectPointModels();
            int i3 = c713310Rri.LJI;
            if (i3 == 1) {
                if (!effectPointModels.isEmpty()) {
                    EffectPointModel effectPointModel = effectPointModels.get(effectPointModels.size() - 1);
                    VEEffectSeekLayout vEEffectSeekLayout = c2182511ANa.LJIIIIZZ;
                    effectPointModel.getIndex();
                    String uuid = effectPointModel.getUuid();
                    long j2 = c713310Rri.LJFF;
                    vEEffectSeekLayout.getClass();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    C715310Ruw.LJ("endEffect", new AObjectS80S1200000_46(vEEffectSeekLayout, objectRef, uuid, 0));
                    T t2 = objectRef.element;
                    if (t2 != 0) {
                        ((EffectPointModel) t2).setUiEndPoint((int) j2);
                        vEEffectSeekLayout.a.postInvalidate();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i3 == 2) {
                c2182511ANa.LJIILL(c713310Rri.LIZIZ[0]);
                return;
            }
            if (i3 == 3) {
                MutableLiveData<C715290Ruu> mutableLiveData = c2182511ANa.LIZLLL;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(C715290Ruu.LIZLLL(0L));
                }
                c2182511ANa.LJJII((int) c2182511ANa.LJJII.LIZ(0L), false);
                VEEffectSeekLayout vEEffectSeekLayout2 = c2182511ANa.LJIIIIZZ;
                vEEffectSeekLayout2.f.clear();
                vEEffectSeekLayout2.a.postInvalidate();
                return;
            }
            if (i3 == 4 && c2182511ANa.LJJJJI != null) {
                for (int length = c713310Rri.LIZ.length - 1; length >= 0; length--) {
                    c2182511ANa.LJIILL(c713310Rri.LIZIZ[length]);
                }
            }
        }
    }

    public static final void onChanged$15(AObserverS273S0100000_46 aObserverS273S0100000_46, Object obj) {
        String aid;
        MutableLiveData<String> mutableLiveData;
        FrameLayout frameLayout;
        kotlin.Pair<Float, Float> pair;
        C2PopupWindowDragFrameLayout c2PopupWindowDragFrameLayout;
        FrameLayout frameLayout2;
        View view;
        int iLJFF;
        float f = 0.0f;
        if (((Boolean) obj).booleanValue()) {
            final FeedC2RecommendEntryActiveStatePresenter feedC2RecommendEntryActiveStatePresenter = (FeedC2RecommendEntryActiveStatePresenter) aObserverS273S0100000_46.l0;
            C2LongClickFrameLayout c2LongClickFrameLayout = feedC2RecommendEntryActiveStatePresenter.q;
            if (c2LongClickFrameLayout != null && (frameLayout = feedC2RecommendEntryActiveStatePresenter.r) != null) {
                c2LongClickFrameLayout.performHapticFeedback(0, 1);
                FragmentActivity activity = feedC2RecommendEntryActiveStatePresenter.LJJIZ().feedItemFragment.getActivity();
                if (activity != null) {
                    feedC2RecommendEntryActiveStatePresenter.v = C1BM6.LIZJ(c2LongClickFrameLayout);
                    if (feedC2RecommendEntryActiveStatePresenter.u == null) {
                        final FeedC2EntryLongPressPopupWindow feedC2EntryLongPressPopupWindow = new FeedC2EntryLongPressPopupWindow(activity);
                        feedC2RecommendEntryActiveStatePresenter.u = feedC2EntryLongPressPopupWindow;
                        Function1<Float, Unit> onDismissListener = feedC2RecommendEntryActiveStatePresenter.w;
                        Function0<Unit> onRightSlideListener = feedC2RecommendEntryActiveStatePresenter.x;
                        Function0<Unit> onLeftSlideListener = feedC2RecommendEntryActiveStatePresenter.y;
                        Function0<Unit> onClickPositiveButtonListener = feedC2RecommendEntryActiveStatePresenter.z;
                        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
                        Intrinsics.checkNotNullParameter(onRightSlideListener, "onRightSlideListener");
                        Intrinsics.checkNotNullParameter(onLeftSlideListener, "onLeftSlideListener");
                        Intrinsics.checkNotNullParameter(onClickPositiveButtonListener, "onClickPositiveButtonListener");
                        EventBusWrapper.register(feedC2EntryLongPressPopupWindow);
                        feedC2EntryLongPressPopupWindow.LJIIL = c2LongClickFrameLayout;
                        feedC2EntryLongPressPopupWindow.LJIILIIL = frameLayout;
                        feedC2EntryLongPressPopupWindow.LJIILL = onRightSlideListener;
                        feedC2EntryLongPressPopupWindow.LJIILJJIL = onDismissListener;
                        feedC2EntryLongPressPopupWindow.LJIILLIIL = onLeftSlideListener;
                        feedC2EntryLongPressPopupWindow.LJIIZILJ = onClickPositiveButtonListener;
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c2LongClickFrameLayout, iArr);
                        int i = iArr[1];
                        C2ViewHelper c2ViewHelper = C2ViewHelper.LIZ;
                        FragmentActivity fragmentActivity = feedC2EntryLongPressPopupWindow.LIZ;
                        c2ViewHelper.getClass();
                        float fLJII = ((i - C2ViewHelper.LJII(fragmentActivity)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - c2LongClickFrameLayout.getTranslationY();
                        int iRoundToInt = iArr[0] - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        C2PopupWindowDragFrameLayout c2PopupWindowDragFrameLayout2 = feedC2EntryLongPressPopupWindow.LIZLLL;
                        if (c2PopupWindowDragFrameLayout2 != null) {
                            ViewGroup.LayoutParams layoutParams = c2PopupWindowDragFrameLayout2.getLayoutParams();
                            IMExtKt.LJIILL(c2PopupWindowDragFrameLayout2, (int) fLJII);
                            IMExtKt.setLeftMargin(c2PopupWindowDragFrameLayout2, iRoundToInt);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2PopupWindowDragFrameLayout2, layoutParams);
                            c2PopupWindowDragFrameLayout2.setTranslationY(c2LongClickFrameLayout.getTranslationY());
                        }
                        if (C2RecommendNewEntryLongPressDragExp.LIZJ() && (frameLayout2 = feedC2EntryLongPressPopupWindow.LJIIIZ) != null && (view = feedC2EntryLongPressPopupWindow.LJIILIIL) != null) {
                            int height = view.getHeight();
                            View view2 = feedC2EntryLongPressPopupWindow.LJIILIIL;
                            if (view2 != null) {
                                int width = view2.getWidth();
                                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C2RecommendEntryHotZoneExp.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                int iRoundToInt3 = (height - iRoundToInt2) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C2RecommendEntryHotZoneExp.LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                                    iLJFF = C2ViewHelper.LJFF() + iRoundToInt2;
                                    iRoundToInt2 = C2ViewHelper.LJII(null);
                                } else {
                                    iLJFF = C2ViewHelper.LJFF();
                                }
                                int iRoundToInt4 = width + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                                layoutParams2.height = iRoundToInt3;
                                UnitExtensionKt.setMargins(frameLayout2, 0, iLJFF + iRoundToInt2, iRoundToInt4, 0);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams2);
                                String strLJ = FeedC2EntryLongPressPopupWindow.LJ();
                                DuxTextView duxTextView = feedC2EntryLongPressPopupWindow.LJIIJ;
                                if (duxTextView != null) {
                                    duxTextView.setText(strLJ);
                                }
                                ViewExtensionsKt.LJIIIIZZ(frameLayout2);
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(feedC2EntryLongPressPopupWindow, c2LongClickFrameLayout, 0, 0, 0);
                        AnimatorSet animatorSet = feedC2EntryLongPressPopupWindow.LJIJ;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = feedC2EntryLongPressPopupWindow.LJIJI;
                        if (animatorSet2 != null) {
                            animatorSet2.cancel();
                        }
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.33f, 1.0f, 0.68f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(feedC2EntryLongPressPopupWindow.LIZIZ, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(200L);
                        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.07o0
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }
                        });
                        Intrinsics.checkNotNull(objectAnimatorOfFloat);
                        InterpolatorC1218690hi4 interpolatorC1218690hi42 = new InterpolatorC1218690hi4(0.33f, 1.0f, 0.68f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(feedC2EntryLongPressPopupWindow.LJIIL, (Property<View, Float>) View.ALPHA, 0.0f);
                        objectAnimatorOfFloat2.setDuration(200L);
                        objectAnimatorOfFloat2.setInterpolator(interpolatorC1218690hi42);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0wUg
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view3 = feedC2EntryLongPressPopupWindow.LJIIL;
                                if (view3 != null) {
                                    ViewExtensionsKt.makeGone(view3);
                                }
                                View view4 = feedC2EntryLongPressPopupWindow.LJIIL;
                                if (view4 != null) {
                                    view4.setAlpha(1.0f);
                                }
                            }
                        });
                        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                        animatorSet3.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        feedC2EntryLongPressPopupWindow.LJIJ = animatorSet3;
                        animatorSet3.start();
                        if (((Boolean) C2EntryContinueDragExp.LIZ.getValue()).booleanValue()) {
                            FeedC2EntryLongPressPopupWindow feedC2EntryLongPressPopupWindow2 = feedC2RecommendEntryActiveStatePresenter.u;
                            if (feedC2EntryLongPressPopupWindow2 != null && (c2PopupWindowDragFrameLayout = feedC2EntryLongPressPopupWindow2.LIZLLL) != null) {
                                c2PopupWindowDragFrameLayout.setPerformDownEvent(true);
                            }
                            FeedItemFragmentVM feedItemFragmentVM = feedC2RecommendEntryActiveStatePresenter.s;
                            if (feedItemFragmentVM != null && (pair = feedItemFragmentVM.t4) != null) {
                                FeedC2EntryLongPressPopupWindow feedC2EntryLongPressPopupWindow3 = feedC2RecommendEntryActiveStatePresenter.u;
                                if (feedC2EntryLongPressPopupWindow3 != null) {
                                    MotionEvent motionEventObtain = MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 0, pair.getFirst().floatValue(), pair.getSecond().floatValue(), 0);
                                    Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(...)");
                                    C2PopupWindowDragFrameLayout c2PopupWindowDragFrameLayout3 = feedC2EntryLongPressPopupWindow3.LIZLLL;
                                    if (c2PopupWindowDragFrameLayout3 != null) {
                                        c2PopupWindowDragFrameLayout3.dispatchTouchEvent(motionEventObtain);
                                    }
                                }
                                FeedItemFragmentVM feedItemFragmentVM2 = feedC2RecommendEntryActiveStatePresenter.s;
                                if (feedItemFragmentVM2 != null) {
                                    feedItemFragmentVM2.t4 = null;
                                }
                            }
                            c2LongClickFrameLayout.setOnTouchListenerInDrag(new C1BH2() { // from class: X.1BME
                                @Override // X.C1BH2
                                public void onDispatchTouchEvent(MotionEvent ev) {
                                    C2PopupWindowDragFrameLayout c2PopupWindowDragFrameLayout4;
                                    Intrinsics.checkNotNullParameter(ev, "ev");
                                    FeedC2EntryLongPressPopupWindow feedC2EntryLongPressPopupWindow4 = feedC2RecommendEntryActiveStatePresenter.u;
                                    if (feedC2EntryLongPressPopupWindow4 != null && (c2PopupWindowDragFrameLayout4 = feedC2EntryLongPressPopupWindow4.LIZLLL) != null) {
                                        c2PopupWindowDragFrameLayout4.dispatchTouchEvent(ev);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        FeedC2RecommendEntryActiveStatePresenter feedC2RecommendEntryActiveStatePresenter2 = (FeedC2RecommendEntryActiveStatePresenter) aObserverS273S0100000_46.l0;
        if (feedC2RecommendEntryActiveStatePresenter2.q == null) {
            return;
        }
        if (C2RecommendNewEntryLongPressDragExp.LIZJ()) {
            C2LongClickFrameLayout c2LongClickFrameLayout2 = feedC2RecommendEntryActiveStatePresenter2.q;
            if (c2LongClickFrameLayout2 != null) {
                Keva keva = C1BM6.LIZ;
                if (keva != null) {
                    f = keva.getFloat("drag_translateY", 0.0f);
                }
                c2LongClickFrameLayout2.setTranslationY(C1BM6.LIZIZ(c2LongClickFrameLayout2, f, null));
            }
            if (feedC2RecommendEntryActiveStatePresenter2.v != null) {
                Keva keva2 = C1BM6.LIZ;
                float[] fArrLIZJ = C1BM6.LIZJ(feedC2RecommendEntryActiveStatePresenter2.q);
                float[] fArr = feedC2RecommendEntryActiveStatePresenter2.v;
                if (fArr != null) {
                    if (!Arrays.equals(fArrLIZJ, fArr)) {
                        Keva keva3 = C2207481BLb.LIZ;
                        Map mapLIZLLL = C1BM6.LIZLLL(feedC2RecommendEntryActiveStatePresenter2.q);
                        float f2 = fArr[0];
                        AhaUtil.Companion.getClass();
                        int iLIZIZ = C1865690yXc.LIZIZ(f2);
                        float f3 = fArr[1];
                        int iLIZIZ2 = C1865690yXc.LIZIZ(f3);
                        mapLIZLLL.put("dip_to_search_before", String.valueOf(iLIZIZ));
                        mapLIZLLL.put("dip_to_head_before", String.valueOf(iLIZIZ2));
                        mapLIZLLL.put("distance_to_search_before", String.valueOf((int) f2));
                        mapLIZLLL.put("distance_to_head_before", String.valueOf((int) f3));
                        C2207481BLb.LJ("change_position", mapLIZLLL, false);
                    }
                }
                aid = null;
            }
            aid = null;
            feedC2RecommendEntryActiveStatePresenter2.v = null;
        } else {
            aid = null;
        }
        C2AcViewModel c2AcViewModel = (C2AcViewModel) feedC2RecommendEntryActiveStatePresenter2.f10031t.getValue();
        if (c2AcViewModel == null || (mutableLiveData = c2AcViewModel.s) == null) {
            return;
        }
        Aweme awemeLJJIJLIJ = feedC2RecommendEntryActiveStatePresenter2.LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        }
        mutableLiveData.setValue(aid);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0386  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$36(Y.AObserverS273S0100000_46 r29, java.lang.Object r30) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS273S0100000_46.onChanged$36(Y.AObserverS273S0100000_46, java.lang.Object):void");
    }
}
