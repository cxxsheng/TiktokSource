package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.component;

import X.AbstractC1676830td0;
import X.AbstractC1680730tjI;
import X.AbstractC1680750tjK;
import X.C03EE;
import X.C1023090cca;
import X.C1675320taZ;
import X.C1680550tj0;
import X.C1680630tj8;
import X.C1680640tj9;
import X.C1680690tjE;
import X.C1680700tjF;
import X.C1680710tjG;
import X.C1680720tjH;
import X.C1680760tjL;
import X.C1680780tjN;
import X.C1680790tjO;
import X.C1680890tjY;
import X.C1680930tjc;
import X.C1680990tji;
import X.C1681000tjj;
import X.C1EWE;
import X.InterfaceC1659530tB6;
import X.InterfaceC1680580tj3;
import Y.AConsumerS120S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardDeleteSource;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.viewmodel.DirectPlayCGCardViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class DirectPlayCGCardComponent extends AbstractC1676830td0 {
    public final InterfaceC1659530tB6 b;
    public DirectPlayCGCardViewModel c;
    public Aweme d;
    public final CompositeDisposable e;
    public boolean f;

    public final InterfaceC1659530tB6 getContext() {
        return this.b;
    }

    @Override // X.AbstractC1676830td0
    public void onDestroy() {
        super.onDestroy();
        this.e.dispose();
        this.f = false;
    }

    public DirectPlayCGCardComponent(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.e = new CompositeDisposable();
    }

    public static boolean LIZ(Aweme aweme) {
        String str;
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo != null) {
            str = feedEventCardInfo.businessId;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, BusinessIdModel.CLOUD_GAME_INSTANT_PLAY.getBusinessId());
    }

    @Override // X.AbstractC1676830td0
    public void onCardControl(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardControl(cardInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardControl ->>> ");
        sb.append(cardInfo.LIZ);
        C1EWE.LIZIZ(4, "DirectPlayCGCardComponent", StringBuilderCache.release(sb));
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme != null && LIZ(aweme)) {
            C1680700tjF.LIZJ(cardInfo.LIZIZ, "feed_intercept");
            C1680710tjG.LIZ(cardInfo.LIZIZ, "feed_intercept");
        }
    }

    @Override // X.AbstractC1676830td0
    public void onCardDelete(C1675320taZ cardInfo) {
        InterfaceC1680580tj3 interfaceC1680580tj3LIZJ;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardDelete(cardInfo);
        if (!Intrinsics.areEqual(cardInfo.LIZ, BusinessIdModel.CLOUD_GAME_INSTANT_PLAY.getBusinessId())) {
            return;
        }
        C1EWE.LIZIZ(4, "DirectPlayCGCardComponent", "onCardDelete ->>>>>");
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme != null && (interfaceC1680580tj3LIZJ = C1680550tj0.LIZJ(aweme.getAid())) != null) {
            interfaceC1680580tj3LIZJ.release();
        }
    }

    @Override // X.AbstractC1676830td0
    public void onRecommendRefreshResult(C1023090cca refreshInfo) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        super.onRecommendRefreshResult(refreshInfo);
        Integer num = refreshInfo.LIZIZ;
        if (num != null) {
            if (num.intValue() == 1) {
                C1680550tj0.LJII(DirectCardDeleteSource.REFRESH_ALL, this.d, this.b);
            } else {
                if (num.intValue() != 8) {
                    return;
                }
                C1680550tj0.LJII(DirectCardDeleteSource.REFRESH_REAR, this.d, this.b);
            }
        }
    }

    @Override // X.AbstractC1676830td0
    public boolean filterCardOnRecommendRefresh(Aweme aweme) {
        String str;
        FeedEventCardInfo feedEventCardInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardControl ->>> ");
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
            str = feedEventCardInfo.businessId;
        } else {
            str = null;
        }
        sb.append(str);
        C1EWE.LIZIZ(4, "DirectPlayCGCardComponent", StringBuilderCache.release(sb));
        if (aweme == null || !LIZ(aweme)) {
            return false;
        }
        boolean zLIZJ = C1680930tjc.LIZ.getValue().LIZJ();
        if (!zLIZJ) {
            C1680700tjF.LIZJ(aweme, "setting_intercept");
            C1680710tjG.LIZ(aweme, "setting_intercept");
        }
        return !zLIZJ;
    }

    @Override // X.AbstractC1676830td0
    public void onCardAccept(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardAccept(cardInfo);
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme != null && LIZ(aweme)) {
            C1EWE.LIZIZ(4, "DirectPlayCGCardComponent", "onCardAccept ->>>");
            Aweme aweme2 = cardInfo.LIZIZ;
            Map mapLIZ = C1680700tjF.LIZ(aweme2);
            mapLIZ.put("user_id", HostProxy.getHostService().getUserService().user().getCurrentUserId());
            GameInfo gameInfoLIZIZ = C1680700tjF.LIZIZ(aweme2);
            if (gameInfoLIZIZ != null) {
                mapLIZ.put("game_name", gameInfoLIZIZ.getGameName());
                mapLIZ.put("card_name", gameInfoLIZIZ.getSceneName());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_cg_client_feed_tap_accept", (Map<String, String>) mapLIZ, "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker$Companion", "trackOnCardAccept", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
    }

    @Override // X.AbstractC1676830td0
    public void onCardInsert(C1675320taZ cardInfo) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        DirectPlayCloudGameInfo directPlayCloudGameInfo;
        AbstractC1680750tjK abstractC1680750tjK;
        GameInfo gameInfo;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardInsert(cardInfo);
        if (!Intrinsics.areEqual(cardInfo.LIZ, BusinessIdModel.CLOUD_GAME_INSTANT_PLAY.getBusinessId())) {
            return;
        }
        C1EWE.LIZIZ(4, "DirectPlayCGCardComponent", "onPlayCardInsert ->>> ");
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
            GameInfo gameInfo2 = null;
            try {
                GsonUtil.LIZ.getClass();
                directPlayCloudGameInfo = (DirectPlayCloudGameInfo) GsonUtil.LIZ(str, DirectPlayCloudGameInfo.class);
                try {
                    InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
                    C1680550tj0.LJ(new C1680720tjH(interfaceC1659530tB6, cardInfo.LIZIZ, directPlayCloudGameInfo, interfaceC1659530tB6.getFeedParamP().getEventType()));
                    if (!this.f) {
                        this.f = true;
                        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1681000tjj.class);
                        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
                        this.e.add(RxUtilKt.LJ(observableLIZIZ).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(7), 0)));
                    }
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.com3.dir3", "ocarins", "java/lang/Throwable", ProfileManager.VERSION);
                    if (th instanceof JSONException) {
                        abstractC1680750tjK = new AbstractC1680750tjK() { // from class: X.0tjM
                        };
                    } else {
                        final String message = th.getMessage();
                        abstractC1680750tjK = new AbstractC1680750tjK(message) { // from class: X.0tjP
                            {
                                super(-10099, message == null ? "throwable error" : message);
                            }
                        };
                    }
                    int i = abstractC1680750tjK.LIZ;
                    String str2 = abstractC1680750tjK.LIZIZ;
                    if (directPlayCloudGameInfo != null) {
                        gameInfo = directPlayCloudGameInfo.getGameInfo();
                    } else {
                        gameInfo = null;
                    }
                    C1680890tjY.LIZJ(i, str2, gameInfo);
                    Aweme aweme2 = cardInfo.LIZIZ;
                    if (directPlayCloudGameInfo != null) {
                        gameInfo2 = directPlayCloudGameInfo.getGameInfo();
                    }
                    C1680710tjG.LIZIZ(aweme2, gameInfo2, abstractC1680750tjK);
                }
            } catch (Throwable th2) {
                th = th2;
                directPlayCloudGameInfo = null;
            }
        }
    }

    @Override // X.AbstractC1676830td0
    public void onPageSelected(int i) {
        FeedEventCardInfo feedEventCardInfo;
        AbstractC1680730tjI abstractC1680730tjILIZ;
        AbstractC1680750tjK abstractC1680750tjK;
        C1680690tjE c1680690tjELIZIZ;
        C1680990tji<String, AbstractC1680730tjI> c1680990tji;
        FeedEventCardInfo feedEventCardInfo2;
        AbstractC1680730tjI abstractC1680730tjILIZ2;
        AbstractC1680750tjK abstractC1680750tjK2;
        GameInfo gameInfo;
        C1680690tjE c1680690tjELIZIZ2;
        C1680990tji<String, AbstractC1680730tjI> c1680990tji2;
        final Aweme item = this.b.feedDataContext().getItem(i + 1);
        GameInfo gameInfo2 = null;
        if (item != null && (feedEventCardInfo2 = item.feedEventCardInfo) != null && Intrinsics.areEqual(feedEventCardInfo2.businessId, BusinessIdModel.CLOUD_GAME_INSTANT_PLAY.getBusinessId())) {
            DirectPlayCGCardViewModel directPlayCGCardViewModel = this.c;
            if (directPlayCGCardViewModel == null || (c1680990tji2 = directPlayCGCardViewModel.d) == null || (abstractC1680730tjILIZ2 = c1680990tji2.LIZ(item.getAid())) == null) {
                abstractC1680730tjILIZ2 = C1680760tjL.LIZ;
            }
            if (!(abstractC1680730tjILIZ2 instanceof C1680630tj8)) {
                InterfaceC1680580tj3 interfaceC1680580tj3LIZJ = C1680550tj0.LIZJ(item.getAid());
                if (interfaceC1680580tj3LIZJ == null || !interfaceC1680580tj3LIZJ.LJ()) {
                    if (abstractC1680730tjILIZ2 instanceof C1680640tj9) {
                        abstractC1680750tjK2 = C1680790tjO.LIZJ;
                    } else {
                        abstractC1680750tjK2 = C1680780tjN.LIZJ;
                    }
                    if (interfaceC1680580tj3LIZJ != null && (c1680690tjELIZIZ2 = interfaceC1680580tj3LIZJ.LIZIZ()) != null) {
                        c1680690tjELIZIZ2.LIZLLL(abstractC1680750tjK2);
                    }
                    DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(item.getAid());
                    if (directPlayCloudGameInfoLIZIZ != null) {
                        gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo();
                    } else {
                        gameInfo = null;
                    }
                    C1680710tjG.LIZIZ(item, gameInfo, abstractC1680750tjK2);
                }
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tjJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1680550tj0.LJII(DirectCardDeleteSource.SILENT, item, this.getContext());
                    }
                });
            }
        }
        final Aweme item2 = this.b.feedDataContext().getItem(i);
        if (item2 != null && (feedEventCardInfo = item2.feedEventCardInfo) != null && Intrinsics.areEqual(feedEventCardInfo.businessId, BusinessIdModel.CLOUD_GAME_INSTANT_PLAY.getBusinessId())) {
            DirectPlayCGCardViewModel directPlayCGCardViewModel2 = this.c;
            if (directPlayCGCardViewModel2 == null || (c1680990tji = directPlayCGCardViewModel2.d) == null || (abstractC1680730tjILIZ = c1680990tji.LIZ(item2.getAid())) == null) {
                abstractC1680730tjILIZ = C1680760tjL.LIZ;
            }
            if (!(abstractC1680730tjILIZ instanceof C1680630tj8)) {
                InterfaceC1680580tj3 interfaceC1680580tj3LIZJ2 = C1680550tj0.LIZJ(item2.getAid());
                if (interfaceC1680580tj3LIZJ2 == null || !interfaceC1680580tj3LIZJ2.LJ()) {
                    if (abstractC1680730tjILIZ instanceof C1680640tj9) {
                        abstractC1680750tjK = C1680790tjO.LIZJ;
                    } else {
                        abstractC1680750tjK = C1680780tjN.LIZJ;
                    }
                    if (interfaceC1680580tj3LIZJ2 != null && (c1680690tjELIZIZ = interfaceC1680580tj3LIZJ2.LIZIZ()) != null) {
                        c1680690tjELIZIZ.LIZLLL(abstractC1680750tjK);
                    }
                    DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ2 = C1680550tj0.LIZIZ(item2.getAid());
                    if (directPlayCloudGameInfoLIZIZ2 != null) {
                        gameInfo2 = directPlayCloudGameInfoLIZIZ2.getGameInfo();
                    }
                    C1680710tjG.LIZIZ(item2, gameInfo2, abstractC1680750tjK);
                }
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tjJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1680550tj0.LJII(DirectCardDeleteSource.SILENT, item2, this.getContext());
                    }
                });
                return;
            }
            InterfaceC1680580tj3 interfaceC1680580tj3LIZJ3 = C1680550tj0.LIZJ(item2.getAid());
            if (interfaceC1680580tj3LIZJ3 == null) {
                return;
            }
            interfaceC1680580tj3LIZJ3.LIZ();
        }
    }

    @Override // X.AbstractC1676830td0
    public void onViewCreated(View view, Bundle bundle) {
        DirectPlayCGCardViewModel directPlayCGCardViewModel;
        super.onViewCreated(view, bundle);
        Fragment fragmentP = this.b.getFragmentP();
        if (fragmentP != null) {
            try {
                directPlayCGCardViewModel = (DirectPlayCGCardViewModel) ViewModelProviders.of(fragmentP, new ViewModelProvider.Factory() { // from class: X.0jpm
                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final <T extends ViewModel> T create(Class<T> modelClass) {
                        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                        return new DirectPlayCGCardViewModel();
                    }
                }).get(DirectPlayCGCardViewModel.class);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.com3.dir3", "ovcr", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                directPlayCGCardViewModel = null;
            }
            this.c = directPlayCGCardViewModel;
            if (directPlayCGCardViewModel != null) {
                ((LiveData) directPlayCGCardViewModel.a.getValue()).setValue(this.b);
                ((LiveData) directPlayCGCardViewModel.b.getValue()).observe(fragmentP, new C03EE(new ALambdaS917S0100000_33(this, 0)));
            }
        }
    }
}
