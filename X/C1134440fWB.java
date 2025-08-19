package X;

import android.content.ComponentCallbacks2;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.luckybird.pendant.core.view.material.drag.PendantAvoidService;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import com.ss.android.ugc.luckybird.pendant.service.NewPendantFeedComponent;
import com.ss.android.ugc.pendant.feed_vv_style.FeedVVType;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fWB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134440fWB {
    public static void LIZIZ(C1132190fSY c1132190fSY) {
        Float fLIZ;
        if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE) && NewPendantFeedComponent.o) {
            C778710UZu c778710UZuLIZ = c1132190fSY.LIZ();
            if (c778710UZuLIZ != null) {
                fLIZ = c778710UZuLIZ.LIZ();
            } else {
                fLIZ = null;
            }
            LJ(fLIZ, true);
            return;
        }
        LJ(Float.valueOf(1.0f), false);
    }

    public static void LJFF(float f) {
        PlayVideoTask playVideoTask;
        InterfaceC1134780fWj interfaceC1134780fWjLIZ = C1137150faY.LIZ();
        IBaseTask iBaseTaskLIZ = null;
        if (interfaceC1134780fWjLIZ != null) {
            iBaseTaskLIZ = interfaceC1134780fWjLIZ.LIZ();
        }
        if ((iBaseTaskLIZ instanceof PlayVideoTask) && (playVideoTask = (PlayVideoTask) iBaseTaskLIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update count down rate ");
            sb.append(f);
            C1137170faa.LIZ(4, "NewPendantFeedComponent", StringBuilderCache.release(sb));
            C1137320fap c1137320fap = playVideoTask.LJFF;
            if (c1137320fap != null) {
                c1137320fap.LIZIZ(f);
            }
        }
    }

    public static void LIZLLL(Aweme aweme) {
        String aid;
        String aid2;
        boolean z;
        Object obj;
        C1132190fSY c1132190fSY;
        List<C778720UZv> listLIZIZ;
        Object obj2;
        Map<String, Object> map;
        Object obj3;
        Map<String, Object> map2;
        C1134720fWd c1134720fWd;
        C1133690fUy c1133690fUy;
        Map<String, Object> map3;
        String strLIZIZ;
        C1134720fWd currentData;
        C1133690fUy c1133690fUy2;
        C1134290fVw c1134290fVwLJFF;
        if (Intrinsics.areEqual(NewPendantFeedComponent.f14053m, aweme)) {
            C1137170faa.LIZ(4, "NewPendantFeedComponent", "aweme is same return1");
            return;
        }
        NewPendantFeedComponent.n = NewPendantFeedComponent.f14053m;
        NewPendantFeedComponent.f14053m = aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme:changed id: ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1137170faa.LIZ(4, "NewPendantFeedComponent", StringBuilderCache.release(sb));
        if (NewPendantFeedComponent.f14053m == null) {
            NewPendantFeedComponent.o = false;
            FeedVVType feedVVType = FeedVVType.NONE;
            Intrinsics.checkNotNullParameter(feedVVType, "<set-?>");
            NewPendantFeedComponent.s = feedVVType;
            LIZJ(feedVVType.getType(), null);
            LJ(Float.valueOf(1.0f), false);
            return;
        }
        TransmitHandler transmitHandler = NewPendantFeedComponent.f14054t;
        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        Aweme aweme2 = NewPendantFeedComponent.f14053m;
        if (aweme2 != null && aweme2.isLive()) {
            transmitHandler.postDelayed(new Runnable() { // from class: X.0fWi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String aid3;
                    C1134650fWW c1134650fWW = C1134650fWW.LIZ;
                    NewPendantFeedComponent.l.getClass();
                    Aweme aweme3 = NewPendantFeedComponent.f14053m;
                    if (aweme3 != null) {
                        aid3 = aweme3.getAid();
                    } else {
                        aid3 = null;
                    }
                    LuckyVideoPlayState luckyVideoPlayState = LuckyVideoPlayState.PLAYING;
                    c1134650fWW.getClass();
                    C1134650fWW.LJII(aid3, luckyVideoPlayState, "live");
                }
            }, 200L);
        } else {
            Aweme aweme3 = NewPendantFeedComponent.n;
            if (aweme3 != null && aweme3.isLive()) {
                C1134650fWW c1134650fWW = C1134650fWW.LIZ;
                Aweme aweme4 = NewPendantFeedComponent.n;
                if (aweme4 != null) {
                    aid2 = aweme4.getAid();
                } else {
                    aid2 = null;
                }
                LuckyVideoPlayState luckyVideoPlayState = LuckyVideoPlayState.PAUSED;
                c1134650fWW.getClass();
                C1134650fWW.LJII(aid2, luckyVideoPlayState, "live");
            }
        }
        C1134960fX1.LIZ = null;
        C1134960fX1.LIZIZ = null;
        C1134960fX1.LIZJ = 0;
        C1134960fX1.LIZLLL = 0;
        C1134960fX1.LJ = 0;
        if (aweme != null && aweme.isAd()) {
            z = true;
        } else {
            z = false;
        }
        NewPendantFeedComponent.o = z;
        if (!z) {
            IncentivePendantPresenter.LIZ.getClass();
            MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
            if (mainPendantView != null && (currentData = mainPendantView.getCurrentData()) != null && (c1133690fUy2 = currentData.LIZ) != null && (c1134290fVwLJFF = c1133690fUy2.LJFF()) != null) {
                strLIZIZ = c1134290fVwLJFF.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (Intrinsics.areEqual(strLIZIZ, "playlet_inner_ad")) {
                C1137170faa.LIZ(4, "NewPendantFeedComponent", "onAwemeChanged, recover origin pendant data when not ad");
                MainPendantView mainPendantView2 = IncentivePendantPresenter.LIZIZ;
                if (mainPendantView2 != null) {
                    mainPendantView2.D2(null);
                }
            }
        }
        if (PendantAvoidService.LIZ(aweme)) {
            float fDip2Px = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 114.0f) + UIUtils.getStatusBarHeight(r10.getApplicationContext());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("change pendant top margin ");
            sb2.append(fDip2Px);
            C1137170faa.LIZ(4, "NewPendantFeedComponent", StringBuilderCache.release(sb2));
            LuckyBirdServiceImpl.LIZ().LJIIL("ad", fDip2Px, true);
        } else {
            Float fValueOf = Float.valueOf(LuckyBirdServiceImpl.LIZ().getPendantOriginTopMargin());
            if (fValueOf.floatValue() != 0.0f) {
                float fFloatValue = fValueOf.floatValue();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("recover pendant top margin ");
                sb3.append(fFloatValue);
                C1137170faa.LIZ(4, "NewPendantFeedComponent", StringBuilderCache.release(sb3));
                LuckyBirdServiceImpl.LIZ().LJIIL("ad", fFloatValue, false);
            }
        }
        IncentivePendantPresenter.LIZ.getClass();
        C1135780fYL c1135780fYL = IncentivePendantPresenter.LJII;
        if (c1135780fYL != null && (map3 = c1135780fYL.LJFF) != null) {
            obj = map3.get("playlet_black_box_node");
        } else {
            obj = null;
        }
        if (obj instanceof C1132190fSY) {
            c1132190fSY = (C1132190fSY) obj;
        } else {
            c1132190fSY = null;
        }
        LIZIZ(c1132190fSY);
        C1135780fYL c1135780fYL2 = IncentivePendantPresenter.LJII;
        if (c1135780fYL2 != null && (c1134720fWd = c1135780fYL2.LIZLLL) != null && (c1133690fUy = c1134720fWd.LIZ) != null) {
            listLIZIZ = c1133690fUy.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        LIZ(listLIZIZ, false);
        if (NewPendantFeedComponent.o) {
            C1137170faa.LIZ(3, "NewPendantFeedComponent", "onPageSelected, try showNormalExtend and getInterruptAdData");
            if (C1134660fWX.LIZ()) {
                C1135780fYL c1135780fYL3 = IncentivePendantPresenter.LJII;
                if (c1135780fYL3 != null && (map2 = c1135780fYL3.LJFF) != null) {
                    obj3 = map2.get("playlet_black_box_node");
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof Boolean)) {
                    obj3 = null;
                }
                if (Intrinsics.areEqual(obj3, Boolean.TRUE)) {
                    C1134660fWX.LIZJ().storeLong("change_pandent_when_ad", System.currentTimeMillis());
                    C1137170faa.LIZ(3, "NewPendantFeedComponent", "onPageSelected, showNormalExtend and getInterruptAdData");
                    LuckyBirdServiceImpl.LIZ().LJIIZILJ("playlet_ad", new C1134720fWd(new C1133690fUy(null, null, null, new C1134310fVy("bubble", new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8("看视频赚金币更多", "#FFFFFF", true, null, 15.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8("跳过后无格外奖励", "#FFFFFF", false, null, 12.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), null, new C1126140fIn(5000, null), null, null, null, 0, null, null, null), null, null, null, 0, null), (List) null, 6), null);
                    return;
                }
                return;
            }
            return;
        }
        if (!C1694520u5X.LIZIZ.LJFF(aweme)) {
            return;
        }
        C1137170faa.LIZ(3, "NewPendantFeedComponent", "onPageSelected, try showNormalExtend and getUnlockData");
        if (!C1134660fWX.LIZIZ()) {
            return;
        }
        C1135780fYL c1135780fYL4 = IncentivePendantPresenter.LJII;
        if (c1135780fYL4 != null && (map = c1135780fYL4.LJFF) != null) {
            obj2 = map.get("playlet_black_box_node");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof Boolean)) {
            obj2 = null;
        }
        if (!Intrinsics.areEqual(obj2, Boolean.TRUE)) {
            return;
        }
        C1134660fWX.LIZJ().storeLong("change_pandent_when_iaa", System.currentTimeMillis());
        C1137170faa.LIZ(3, "NewPendantFeedComponent", "onPageSelected, showNormalExtend and getUnlockData");
        LuckyBirdServiceImpl.LIZ().LJIIZILJ("playlet_ads_not_pay", new C1134720fWd(new C1133690fUy(null, null, null, new C1134310fVy("bubble", new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8("解锁本集金币更多", "#FFFFFF", true, null, 15.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8("立即解锁", "#FFDB7F", false, null, 12.0f, null)), null, null, null, Boolean.FALSE, new C1126860fJx(null, 11, 11, 0, null, Integer.valueOf(R.drawable.__res_0x7f084b76), "#FFC531"), null, null, null, null, null, null, true, null), null, new C1126140fIn(5000, null), null, null, new C1134330fW0(null, "SEND_EVENT_FOR_PLAYLET", null, null, false, null, null), 0, null, null, null), null, null, null, 0, null), (List) null, 6), null);
    }

    public static void LJ(Float f, boolean z) {
        float fFloatValue;
        String strLJII;
        if (NewPendantFeedComponent.r != z) {
            C1134350fW2 c1134350fW2 = new C1134350fW2(new C1134270fVu(null, null, null, null, new C1126860fJx(null, 0, 0, 0, null, Integer.valueOf(R.drawable.__res_0x7f084b70), null)), null, null, null, null, null, null, null, null, null, null);
            String str = NewPendantFeedComponent.p;
            C1134720fWd c1134720fWd = new C1134720fWd(new C1133690fUy(c1134350fW2, null, null, null, null, str, null, 0, null), (List) null, 6);
            if (z) {
                NewPendantFeedComponent.r = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C1134810fWm(PendantAnimationViewType.CENTER_LOTTIE.getViewType(), new C1135710fYE(new C1135880fYV(new C1135700fYD(null, null, null, new C1135970fYe("ad_coins_ad_vv_highlight", "ad_coins_ad_vv_highlight.json"), true), null, 30), null, null, false, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
                c1134720fWd.LIZIZ = arrayList;
                C1133690fUy c1133690fUy = c1134720fWd.LIZ;
                if (c1133690fUy != null) {
                    c1133690fUy.LJIIJ(str);
                }
            } else {
                NewPendantFeedComponent.r = false;
                C1133690fUy c1133690fUy2 = c1134720fWd.LIZ;
                if (c1133690fUy2 != null) {
                    c1133690fUy2.LJIIJ(NewPendantFeedComponent.q);
                }
            }
            ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
            C1133690fUy c1133690fUy3 = c1134720fWd.LIZ;
            if (c1133690fUy3 == null || (strLJII = c1133690fUy3.LJII()) == null) {
                strLJII = "ad_refresh";
            }
            iLuckybirdServiceLIZ.LJIIZILJ(strLJII, c1134720fWd, null);
        }
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        LJFF(fFloatValue);
    }

    public static void LIZ(List list, boolean z) {
        String str;
        boolean z2;
        String str2;
        PlayletVideoParam playletVideoParamM;
        String playletId;
        SeriesStructV2 seriesStructV2;
        Aweme aweme;
        float f;
        int iLIZ;
        float f2;
        FeedVVType feedVVType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealAwemePendantRate ");
        sb.append(list);
        sb.append(",  isFromDoneRead ");
        sb.append(z);
        C1137170faa.LIZ(4, "NewPendantFeedComponent", StringBuilderCache.release(sb));
        HashMap<String, Integer> map = C0G8K.LIZ;
        String str3 = null;
        if (C1748690vUu.LIZIZ(null)) {
            list = null;
            HashMap<String, Integer> map2 = C0G8K.LIZ;
        }
        LuckyPageSceneServiceImpl.LIZ.getClass();
        C790710UtG c790710UtG = LuckyPageSceneServiceImpl.LIZJ;
        if (c790710UtG != null && (str = c790710UtG.LIZ) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1399518935) {
                if (iHashCode != 749929307) {
                    if (iHashCode != 1077888201 || !str.equals("homepage_playlet_stream")) {
                        return;
                    }
                } else if (!str.equals("feed_recommend")) {
                    return;
                }
                if (NewPendantFeedComponent.f14053m == null) {
                    feedVVType = FeedVVType.NONE;
                } else {
                    feedVVType = FeedVVType.NORMAL;
                }
                Intrinsics.checkNotNullParameter(feedVVType, "<set-?>");
                NewPendantFeedComponent.s = feedVVType;
                Aweme aweme2 = NewPendantFeedComponent.f14053m;
                if (aweme2 != null && aweme2.isSeriesAweme()) {
                    FeedVVType feedVVType2 = FeedVVType.PLAYLET;
                    Intrinsics.checkNotNullParameter(feedVVType2, "<set-?>");
                    NewPendantFeedComponent.s = feedVVType2;
                } else {
                    Aweme aweme3 = NewPendantFeedComponent.f14053m;
                    if (aweme3 != null && C20034213Kf.LIZ(aweme3)) {
                        FeedVVType feedVVType3 = FeedVVType.LIFE;
                        Intrinsics.checkNotNullParameter(feedVVType3, "<set-?>");
                        NewPendantFeedComponent.s = feedVVType3;
                    }
                }
                if (NewPendantFeedComponent.r) {
                    return;
                }
                LIZJ(NewPendantFeedComponent.s.getType(), list);
                return;
            }
            if (!str.equals("playlet_detail")) {
                return;
            }
            Aweme aweme4 = NewPendantFeedComponent.f14053m;
            if (aweme4 != null && aweme4.isAd()) {
                z2 = true;
            } else {
                z2 = false;
            }
            float f3 = 1.0f;
            if (z2 && (aweme = NewPendantFeedComponent.f14053m) != null && !aweme.isLive() && (C1134960fX1.LIZ != null || C1134960fX1.LIZIZ != null)) {
                C1137170faa.LIZ(3, "NewPendantFeedComponent", "inner ad playlet change rate");
                IncentivePendantPresenter.LIZ.getClass();
                C1135780fYL c1135780fYL = IncentivePendantPresenter.LJII;
                if (c1135780fYL != null) {
                    f = c1135780fYL.LJII;
                    iLIZ = c1135780fYL.LIZ();
                } else {
                    f = 0.0f;
                    iLIZ = 0;
                }
                float f4 = (1 - f) * iLIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("currentProcess:");
                sb2.append(f);
                sb2.append(", totalCount:");
                sb2.append(iLIZ);
                sb2.append(", remainingCount:");
                sb2.append(f4);
                sb2.append(",circleTime:");
                sb2.append(C1134960fX1.LJ);
                C779860Ubl.LIZJ("PlayletInAdSpeedManager", StringBuilderCache.release(sb2));
                int i = C1134960fX1.LJ;
                if (i != 0) {
                    if (i != 1) {
                        C779860Ubl.LIZJ("PlayletInAdSpeedManager", "inner ad get 1.0f rate");
                    } else {
                        int i2 = C1134960fX1.LIZLLL;
                        if (i2 > 0 && f4 > 0.0f) {
                            f2 = f4 / i2;
                            if (f2 > 1.0f) {
                                C1134960fX1.LJFF = true;
                            }
                            C1134960fX1.LIZLLL = 0;
                            f3 = f2;
                        }
                    }
                } else {
                    int i3 = C1134960fX1.LIZJ;
                    if (i3 > 0 && f4 > 0.0f) {
                        f2 = f4 / i3;
                        if (f2 > 1.0f) {
                            C1134960fX1.LJFF = true;
                        }
                        C1134960fX1.LIZLLL = 0;
                        f3 = f2;
                    }
                }
                LJFF(f3);
                return;
            }
            if (z) {
                C1137170faa.LIZ(3, "NewPendantFeedComponent", "from done read, resume 1.0 rate");
                LJFF(1.0f);
                return;
            }
            HashMap<String, Integer> map3 = C0G8K.LIZ;
            Aweme aweme5 = NewPendantFeedComponent.f14053m;
            ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = ActivityStack.getTopActivity();
            }
            String str4 = "";
            if (aweme5 == null || (seriesStructV2 = aweme5.seriesInfo) == null || (str2 = seriesStructV2.seriesId) == null) {
                str2 = "";
            }
            if (StringsKt__StringsKt.isBlank(str2) && (currentActivity instanceof InterfaceC1129310fNu)) {
                InterfaceC1129310fNu interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity;
                if (interfaceC1129310fNu != null && (playletVideoParamM = interfaceC1129310fNu.M()) != null && (playletId = playletVideoParamM.getPlayletId()) != null) {
                    str4 = playletId;
                }
                str2 = str4;
            }
            C790710UtG c790710UtG2 = LuckyPageSceneServiceImpl.LIZLLL;
            if (c790710UtG2 != null) {
                str3 = c790710UtG2.LIZ;
            }
            if (Intrinsics.areEqual(str3, "task_page_scene") || !Intrinsics.areEqual(str2, C0G8K.LIZLLL)) {
                return;
            }
            LJFF(C0G8K.LJ);
            C0G8K.LIZIZ.add(str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r14, java.util.List r15) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1134440fWB.LIZJ(java.lang.String, java.util.List):void");
    }
}
