package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.presenter;

import X.AbstractC1680730tjI;
import X.AbstractC1680750tjK;
import X.C1675280taV;
import X.C1675600tb1;
import X.C1680550tj0;
import X.C1680630tj8;
import X.C1680640tj9;
import X.C1680690tjE;
import X.C1680700tjF;
import X.C1680720tjH;
import X.C1680890tjY;
import X.C1680930tjc;
import X.C1680990tji;
import X.C1EWE;
import X.C818150VwQ;
import X.C956303hm;
import X.C956403hn;
import X.InterfaceC1680580tj3;
import X.InterfaceC1680610tj6;
import Y.AObjectS165S0100000_28;
import Y.AObjectS170S0100000_33;
import Y.AObjectS63S0200000_1;
import Y.AObserverS263S0100000_33;
import Y.AObserverS382S0200000_1;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardClickEvent;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardDeleteSource;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameOrientation;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.SubscribeStatus;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.viewmodel.DirectPlayCGCardViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class DirectPlayCGCardPresenter extends C818150VwQ {
    public final C1675280taV a;
    public InterfaceC1680610tj6 b;
    public DirectPlayCGCardViewModel c;
    public boolean d;
    public boolean e;
    public final AObjectS170S0100000_33 f = new AObjectS170S0100000_33(this, 3);
    public final AObjectS170S0100000_33 g = new AObjectS170S0100000_33(this, 2);
    public Disposable h;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final String T() {
        Aweme aweme = getAweme();
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    public final Aweme getAweme() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    public final void X() {
        InterfaceC1680580tj3 interfaceC1680580tj3LIZJ = C1680550tj0.LIZJ(T());
        if (interfaceC1680580tj3LIZJ != null) {
            interfaceC1680580tj3LIZJ.LJIIL(AFLambdaS391S0000000_33.get$arr$(8), true);
        }
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        DirectPlayCGCardViewModel directPlayCGCardViewModel = this.c;
        if (directPlayCGCardViewModel != null) {
            directPlayCGCardViewModel.d.removeObserver(this.f);
            directPlayCGCardViewModel.e.removeObserver(this.g);
        }
    }

    public DirectPlayCGCardPresenter(C1675280taV c1675280taV) {
        this.a = c1675280taV;
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Pair<Integer, Integer> pairLIZ;
        C1680990tji<String, Pair<Integer, Integer>> c1680990tji;
        QLiveData<Pair<String, DirectCardClickEvent>> qLiveData;
        C1680990tji<String, AbstractC1680730tjI> c1680990tji2;
        super.onBindSafe(qModel);
        if (this.c == null) {
            this.c = C1680550tj0.LIZLLL();
        }
        InterfaceC1680610tj6 interfaceC1680610tj6 = this.b;
        if (interfaceC1680610tj6 != null) {
            interfaceC1680610tj6.bind(getAweme());
        }
        DirectPlayCGCardViewModel directPlayCGCardViewModel = this.c;
        if (directPlayCGCardViewModel != null && (c1680990tji2 = directPlayCGCardViewModel.d) != null) {
            AbstractC1680730tjI abstractC1680730tjILIZ = c1680990tji2.LIZ(T());
            if (abstractC1680730tjILIZ == null) {
                abstractC1680730tjILIZ = C1680640tj9.LIZ;
            }
            U(abstractC1680730tjILIZ);
            c1680990tji2.observe(getQContext().lifecycleOwner(), this.f);
        }
        DirectPlayCGCardViewModel directPlayCGCardViewModel2 = this.c;
        if (directPlayCGCardViewModel2 != null && (qLiveData = directPlayCGCardViewModel2.e) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.g);
        }
        DirectPlayCGCardViewModel directPlayCGCardViewModel3 = this.c;
        if (directPlayCGCardViewModel3 != null && (c1680990tji = directPlayCGCardViewModel3.c) != null) {
            pairLIZ = c1680990tji.LIZ(T());
        } else {
            pairLIZ = null;
        }
        W(pairLIZ);
    }

    public final void U(AbstractC1680730tjI abstractC1680730tjI) {
        C1680720tjH c1680720tjHLIZLLL;
        DirectPlayCloudGameInfo directPlayCloudGameInfo;
        C1680690tjE c1680690tjELIZIZ;
        GameInfo gameInfo = null;
        Bitmap bitmapLJII = null;
        gameInfo = null;
        gameInfo = null;
        if (abstractC1680730tjI instanceof C1680630tj8) {
            if (((C1680630tj8) abstractC1680730tjI).LIZ) {
                InterfaceC1680610tj6 interfaceC1680610tj6 = this.b;
                if (interfaceC1680610tj6 != null) {
                    InterfaceC1680580tj3 interfaceC1680580tj3LIZJ = C1680550tj0.LIZJ(T());
                    if (interfaceC1680580tj3LIZJ != null) {
                        bitmapLJII = interfaceC1680580tj3LIZJ.LJII();
                    }
                    interfaceC1680610tj6.LIZIZ(bitmapLJII);
                    return;
                }
                return;
            }
            InterfaceC1680610tj6 interfaceC1680610tj62 = this.b;
            if (interfaceC1680610tj62 == null) {
                return;
            }
            interfaceC1680610tj62.LIZLLL();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardStateEventChange invalid ->>> state = ");
        sb.append(abstractC1680730tjI);
        C1EWE.LIZIZ(6, "DirectPlayCGCardPresenter", StringBuilderCache.release(sb));
        InterfaceC1680580tj3 interfaceC1680580tj3LIZJ2 = C1680550tj0.LIZJ(T());
        if (interfaceC1680580tj3LIZJ2 != null && (c1680690tjELIZIZ = interfaceC1680580tj3LIZJ2.LIZIZ()) != null) {
            c1680690tjELIZIZ.LIZLLL(new AbstractC1680750tjK() { // from class: X.0tjA
            });
        }
        InterfaceC1680580tj3 interfaceC1680580tj3LIZJ3 = C1680550tj0.LIZJ(T());
        if (interfaceC1680580tj3LIZJ3 != null && (c1680720tjHLIZLLL = interfaceC1680580tj3LIZJ3.LIZLLL()) != null && (directPlayCloudGameInfo = c1680720tjHLIZLLL.LIZJ) != null) {
            gameInfo = directPlayCloudGameInfo.getGameInfo();
        }
        C1680890tjY.LIZJ(-10008, "card status error", gameInfo);
        C1680550tj0.LJII(DirectCardDeleteSource.SILENT, getAweme(), this.videoItemParams.mFeedContext);
        C956303hm.LIZ("云游戏加载失败, 已为你自动播放下一条视频", 17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.08Fs] */
    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Pair<String, Boolean>> qLiveData;
        C1680990tji<String, Pair<Integer, Integer>> c1680990tji;
        QLiveData<Pair<String, Boolean>> qLiveData2;
        super.observeVM(fragment);
        if (fragment != null && fragment.getActivity() != null) {
            InterfaceC1680610tj6 interfaceC1680610tj6 = this.b;
            if (interfaceC1680610tj6 != 0) {
                interfaceC1680610tj6.setContext(new Object(fragment) { // from class: X.08Fs
                    public final Fragment LIZ;

                    public final int hashCode() {
                        return Objects.hash(this.LIZ);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("CloudGameCardContext:%s", this.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        this.LIZ = fragment;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C2129308Fs)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C2129308Fs) obj).LIZ}, new Object[]{this.LIZ});
                    }
                });
            }
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
            feedItemFragmentVM.K4.observe(fragment, new AObserverS382S0200000_1(this, new AObjectS170S0100000_33(this, 4), 0));
            feedItemFragmentVM.L4.observe(fragment, new AObserverS382S0200000_1(this, new AObjectS170S0100000_33(this, 5), 0));
            feedItemFragmentVM.C3.observe(fragment, new C956403hn(new ALambdaS917S0100000_33(this, 3)));
            feedItemFragmentVM.b.observe(fragment, new AObserverS382S0200000_1(this, new AObjectS165S0100000_28(this, 0), 0));
            DirectPlayCGCardViewModel directPlayCGCardViewModel = this.c;
            if (directPlayCGCardViewModel != null && (qLiveData2 = directPlayCGCardViewModel.f) != null) {
                qLiveData2.observe(fragment, new AObserverS382S0200000_1(this, new AObjectS170S0100000_33(this, 6), 0));
            }
            DirectPlayCGCardViewModel directPlayCGCardViewModel2 = this.c;
            if (directPlayCGCardViewModel2 != null && (c1680990tji = directPlayCGCardViewModel2.c) != null) {
                c1680990tji.observe(fragment, new AObserverS263S0100000_33(this, 2));
            }
            DirectPlayCGCardViewModel directPlayCGCardViewModel3 = this.c;
            if (directPlayCGCardViewModel3 != null && (qLiveData = directPlayCGCardViewModel3.g) != null) {
                qLiveData.observe(fragment, new AObserverS382S0200000_1(this, new AObjectS63S0200000_1(fragment, this, 0), 0));
            }
        }
    }

    public final void V(boolean z) {
        LiveData liveData;
        AbstractC1680730tjI abstractC1680730tjILIZ;
        C1680690tjE c1680690tjELIZIZ;
        String eventType;
        String aid;
        AbstractC1680730tjI abstractC1680730tjILIZ2;
        String str;
        String promoteGameId;
        String gameName;
        C1680990tji<String, AbstractC1680730tjI> c1680990tji;
        String aid2;
        String str2;
        C1680990tji<String, AbstractC1680730tjI> c1680990tji2;
        View renderView;
        InterfaceC1680610tj6 interfaceC1680610tj6;
        LiveData liveData2;
        this.d = z;
        String sceneName = null;
        if (z) {
            InterfaceC1680580tj3 interfaceC1680580tj3LIZJ = C1680550tj0.LIZJ(T());
            if (interfaceC1680580tj3LIZJ != null) {
                interfaceC1680580tj3LIZJ.resume();
            }
            DirectPlayCGCardViewModel directPlayCGCardViewModel = this.c;
            if (directPlayCGCardViewModel != null && (liveData2 = (LiveData) directPlayCGCardViewModel.b.getValue()) != null) {
                liveData2.setValue(getAweme());
            }
            InterfaceC1680580tj3 interfaceC1680580tj3LIZJ2 = C1680550tj0.LIZJ(T());
            if (interfaceC1680580tj3LIZJ2 != null && (renderView = interfaceC1680580tj3LIZJ2.getRenderView()) != null && (interfaceC1680610tj6 = this.b) != null) {
                interfaceC1680610tj6.LIZJ(renderView);
            }
            DirectPlayCGCardViewModel directPlayCGCardViewModel2 = this.c;
            if (directPlayCGCardViewModel2 != null && (c1680990tji2 = directPlayCGCardViewModel2.d) != null) {
                abstractC1680730tjILIZ = c1680990tji2.LIZ(T());
            } else {
                abstractC1680730tjILIZ = null;
            }
            if (Intrinsics.areEqual(abstractC1680730tjILIZ, new C1680630tj8(true))) {
                C956303hm.LIZ("画面加载超时，可进游戏直接体验", 48);
            }
            InterfaceC1680610tj6 interfaceC1680610tj62 = this.b;
            if (interfaceC1680610tj62 != null) {
                interfaceC1680610tj62.onPageSelected();
            }
            if (C1680930tjc.LIZ.getValue().LIZIZ()) {
                InterfaceC1680580tj3 interfaceC1680580tj3LIZJ3 = C1680550tj0.LIZJ(T());
                if (interfaceC1680580tj3LIZJ3 != null) {
                    interfaceC1680580tj3LIZJ3.LJIIJJI();
                }
            } else {
                X();
            }
            InterfaceC1680580tj3 interfaceC1680580tj3LIZJ4 = C1680550tj0.LIZJ(T());
            if (interfaceC1680580tj3LIZJ4 != null && (c1680690tjELIZIZ = interfaceC1680580tj3LIZJ4.LIZIZ()) != null) {
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
                    eventType = "homepage_hot";
                }
                Map mapLIZ = C1680700tjF.LIZ(c1680690tjELIZIZ.LIZ);
                Aweme aweme = c1680690tjELIZIZ.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
                if (directPlayCloudGameInfoLIZIZ != null) {
                    Set<String> set = C1675600tb1.LIZ;
                    if (C1675600tb1.LJII(c1680690tjELIZIZ.LIZ)) {
                        GameInfo gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo();
                        if (gameInfo != null) {
                            if (gameInfo.getSubscribeStatus() == SubscribeStatus.SUBSCRIBED.getValue()) {
                                str2 = ProfileManager.VERSION;
                            } else {
                                str2 = "0";
                            }
                            mapLIZ.put("main_is_subscribed", str2);
                        }
                        GameInfo gameInfo2 = directPlayCloudGameInfoLIZIZ.getGameInfo();
                        if (gameInfo2 != null) {
                            mapLIZ.put("subscription_source", String.valueOf(gameInfo2.getSubscriptionSource()));
                        }
                    }
                    DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = C1680550tj0.LIZLLL();
                    if (directPlayCGCardViewModelLIZLLL != null && (c1680990tji = directPlayCGCardViewModelLIZLLL.d) != null) {
                        Aweme aweme2 = c1680690tjELIZIZ.LIZ;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        abstractC1680730tjILIZ2 = c1680990tji.LIZ(aid2);
                    } else {
                        abstractC1680730tjILIZ2 = null;
                    }
                    if (!Intrinsics.areEqual(abstractC1680730tjILIZ2, new C1680630tj8(false))) {
                        str = "yes";
                    } else {
                        str = "no";
                    }
                    mapLIZ.put("if_time_out_tap", str);
                    GameInfo gameInfo3 = directPlayCloudGameInfoLIZIZ.getGameInfo();
                    if (gameInfo3 != null) {
                        promoteGameId = gameInfo3.getPromoteGameId();
                    } else {
                        promoteGameId = null;
                    }
                    mapLIZ.put("promote_game_id", promoteGameId);
                    GameInfo gameInfo4 = directPlayCloudGameInfoLIZIZ.getGameInfo();
                    if (gameInfo4 != null) {
                        gameName = gameInfo4.getGameName();
                    } else {
                        gameName = null;
                    }
                    mapLIZ.put("game_name", gameName);
                    GameInfo gameInfo5 = directPlayCloudGameInfoLIZIZ.getGameInfo();
                    if (gameInfo5 != null) {
                        sceneName = gameInfo5.getSceneName();
                    }
                    mapLIZ.put("card_name", sceneName);
                }
                mapLIZ.put("enter_from", eventType);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_cg_feed_tap_show", (Map<String, String>) mapLIZ, "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "trackDirectPlayCardRealDisplay", "(Ljava/lang/String;)V", "0");
                if (!c1680690tjELIZIZ.LIZJ) {
                    c1680690tjELIZIZ.LIZJ = true;
                    c1680690tjELIZIZ.LIZIZ(true);
                    return;
                }
                return;
            }
            return;
        }
        X();
        InterfaceC1680580tj3 interfaceC1680580tj3LIZJ5 = C1680550tj0.LIZJ(T());
        if (interfaceC1680580tj3LIZJ5 != null) {
            interfaceC1680580tj3LIZJ5.pause();
        }
        DirectPlayCGCardViewModel directPlayCGCardViewModel3 = this.c;
        if (directPlayCGCardViewModel3 != null && (liveData = (LiveData) directPlayCGCardViewModel3.b.getValue()) != null) {
            liveData.setValue(null);
        }
        InterfaceC1680610tj6 interfaceC1680610tj63 = this.b;
        if (interfaceC1680610tj63 == null) {
            return;
        }
        interfaceC1680610tj63.LIZ();
    }

    public final void W(Pair<Integer, Integer> pair) {
        boolean z;
        C1675280taV c1675280taV;
        GameInfo gameInfo;
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(T());
        if (directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null && gameInfo.getGameOrientation() == GameOrientation.LANDSCAPE.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1675280taV c1675280taV2 = this.a;
            if (c1675280taV2 != null) {
                c1675280taV2.LIZIZ(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ColorUtil.getColorWithAlpha(0.34f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.1f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.0f, ViewCompat.MEASURED_STATE_MASK)}), true);
                c1675280taV2.LIZIZ(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ColorUtil.getColorWithAlpha(0.34f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.1f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.0f, ViewCompat.MEASURED_STATE_MASK)}), false);
            }
            InterfaceC1680610tj6 interfaceC1680610tj6 = this.b;
            if (interfaceC1680610tj6 != null) {
                if (pair == null) {
                    pair = new Pair<>(Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
                }
                interfaceC1680610tj6.setMaskBackground(pair);
                return;
            }
            return;
        }
        if (pair == null) {
            C1680550tj0.LJIIIIZZ(this.a);
            return;
        }
        int iIntValue = pair.getFirst().intValue();
        int iIntValue2 = pair.getSecond().intValue();
        if (iIntValue != -16777216) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iIntValue, iIntValue, ColorUtil.getColorWithAlpha(0.0f, iIntValue)});
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ColorUtil.getColorWithAlpha(0.34f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.1f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.0f, ViewCompat.MEASURED_STATE_MASK)});
            C1675280taV c1675280taV3 = this.a;
            if (c1675280taV3 != null) {
                c1675280taV3.LIZIZ(new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}), true);
            }
        }
        if (iIntValue2 != -16777216 && (c1675280taV = this.a) != null) {
            c1675280taV.LIZIZ(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{iIntValue2, iIntValue2, ColorUtil.getColorWithAlpha(0.0f, iIntValue2)}), false);
        }
        InterfaceC1680610tj6 interfaceC1680610tj62 = this.b;
        if (interfaceC1680610tj62 == null) {
            return;
        }
        interfaceC1680610tj62.setMaskBackground(new Pair<>(Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), Integer.valueOf(ViewCompat.MEASURED_STATE_MASK)));
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("unsubscribe_direct_dissimilation_card").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.h = RxUtilKt.LJII(observableObserveOn, new ALambdaS917S0100000_33(this, 2));
    }

    public final void onJsBroadCastEvent(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("group_id");
        String strOptString2 = jSONObject.optString("aweme_id");
        if (!Intrinsics.areEqual(T(), strOptString2) && !Intrinsics.areEqual(T(), strOptString)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("groupId = ");
            sb.append(strOptString);
            sb.append(", awemeId = ");
            sb.append(strOptString2);
            sb.append(", js event not meet");
            C1EWE.LIZIZ(6, "DirectPlayCGCardPresenter", StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual(str, "unsubscribe_direct_dissimilation_card")) {
            C1EWE.LIZIZ(4, "DirectPlayCGCardPresenter", "onReceiveSubscribeDismissEvent ->>> ");
            InterfaceC1680580tj3 interfaceC1680580tj3LIZJ = C1680550tj0.LIZJ(T());
            if (interfaceC1680580tj3LIZJ != null) {
                interfaceC1680580tj3LIZJ.unsubscribe();
            }
        }
    }
}
