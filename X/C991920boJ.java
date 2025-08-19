package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.NearbyC2CardMobUtilsOpt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.basic.utils.NearbyFeedCardReporter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0boJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991920boJ extends AbstractC992160boh {
    public final AbstractC988070bi6 n;
    public final InterfaceC997190bwo o;
    public NearbyC2BridgeViewModel p;
    public C988110biA q;
    public C985950beg r;
    public boolean s;

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final NearbyPageType LJIJJ() {
        return this.n.h.LIZ.getPageType();
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988140biD
    public final void onViewAttachedToWindow() {
        final Aweme aweme;
        int positionInModule;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            TimonTransmit.android_view_View_post(this.n.itemView, new Runnable() { // from class: X.0boY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.n.k2() == 0) {
                        aweme.nearbyIsRight = false;
                    } else {
                        if (this.a.n.k2() != 1) {
                            return;
                        }
                        aweme.nearbyIsRight = true;
                    }
                }
            });
            if (C1009520cGh.LIZ(aweme.getAid())) {
                aweme.nearbyOuterCardId = aweme.getAid();
            }
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null) {
                positionInModule = nearbyC2CardData2.getPositionInModule(LJIJJ());
            } else {
                positionInModule = 0;
            }
            aweme.nearbyOuterCardOrder = positionInModule + 1;
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIJ() {
        Integer numValueOf;
        Aweme aweme;
        super.LJIJ();
        if (this.s) {
            this.s = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invisible aweme(");
            NearbyC2CardData nearbyC2CardData = this.f;
            String aid = null;
            if ((nearbyC2CardData instanceof NearbyC2CardData) && nearbyC2CardData != null) {
                numValueOf = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null));
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(") in unbind  in presenter ");
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (aweme = nearbyC2CardData2.getAweme()) != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            sb.append(" is hiden");
            StringBuilderCache.release(sb);
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIILIIL(final long j) {
        Lazy lazy = NearbyC2FeedPreRenderExp.LIZ;
        if (NearbyC2FeedPreRenderExp.LJIIIZ) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bob
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJI(j);
                }
            });
        } else {
            LJJI(j);
        }
    }

    public final void LJJI(long j) {
        Aweme aweme;
        int positionInModule$default;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            Map mapLJIIIIZZ = NearbyC2CardMobUtils.LJIIIIZZ(this.f, this.j, aweme, LJIJJ());
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null) {
                positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData2, null, 1, null);
            } else {
                positionInModule$default = 0;
            }
            mapLJIIIIZZ.put("show_order", String.valueOf(positionInModule$default + 1));
            mapLJIIIIZZ.put("stay_time", String.valueOf(j));
            C1002310c54.LIZJ("fresh_card_stay_time", mapLJIIIIZZ);
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void LIZ(NearbyC2CardState contextState) {
        Aweme aweme;
        Map<String, String> mapJe;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData == null || (aweme = nearbyC2CardData.getAweme()) == null || C984760bcl.LIZJ(this.f)) {
            return;
        }
        NearbyC2CardData nearbyC2CardData2 = this.f;
        if (nearbyC2CardData2 != null && nearbyC2CardData2.isCache()) {
            C972830bJW<NearbyC2FeedPreloadManager> c972830bJW = NearbyC2FeedPreloadManager.f8721O;
            NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(LJIJJ());
            if (nearbyC2FeedPreloadManagerLIZ != null && nearbyC2FeedPreloadManagerLIZ.LJ().LIZLLL) {
                return;
            }
            C972830bJW<NearbyC2FeedCacheManager> c972830bJW2 = NearbyC2FeedCacheManager.LJIJ;
            NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(LJIJJ());
            if (nearbyC2FeedCacheManagerLIZ != null && nearbyC2FeedCacheManagerLIZ.LJFF()) {
                return;
            }
        }
        if (!aweme.isNearbyPartialClientShow) {
            aweme.isNearbyPartialClientShow = true;
            Map mapLIZIZ = NearbyC2CardMobUtilsOpt.LIZIZ(aweme, LJIJJ(), this.j, this.f, false);
            InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.o.q0().LIZ);
            if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
                mapLIZIZ.putAll(mapJe);
            }
            C1002310c54.LIZJ("fresh_client_partial_show", mapLIZIZ);
        }
    }

    public final void LJJ(NearbyC2CardData nearbyC2CardData) {
        Aweme aweme;
        AbstractC988070bi6 abstractC988070bi6;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        String string;
        String string2;
        Map<String, String> map;
        NearbyPageType pageType;
        String strLIZ;
        Map<String, String> mapJe;
        String str;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        NearbyPageType pageType2;
        String strLIZ2;
        String strLIZIZ;
        MutableLiveData<String> mutableLiveData3;
        String cardId;
        NearbyC2DynamicCard nearbyC2DynamicCard3;
        Boolean value = null;
        string = null;
        String string3 = null;
        String strLIZIZ2 = null;
        value = null;
        if (nearbyC2CardData != null) {
            aweme = nearbyC2CardData.getAweme();
        } else {
            aweme = null;
        }
        InterfaceC985880beZ interfaceC985880beZ = this.n.h.LIZIZ;
        if (interfaceC985880beZ != null) {
            interfaceC985880beZ.LIZ(nearbyC2CardData);
        }
        C988110biA c988110biA = this.q;
        if (c988110biA != null && (mutableLiveData2 = c988110biA.a) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
            if (aweme == null) {
                return;
            }
            if (LJIJJ() == NearbyPageType.TAB_NEARBY && aweme.isOfflineCacheFromDisk()) {
                return;
            }
            C972830bJW<NearbyFeedCardReporter> c972830bJW = NearbyFeedCardReporter.LIZJ;
            NearbyFeedCardReporter nearbyFeedCardReporterLIZ = C992080boZ.LIZ(LJIJJ());
            if (nearbyFeedCardReporterLIZ != null) {
                nearbyFeedCardReporterLIZ.LIZ(aweme, this.o.q0().LJI);
            }
            if (C984760bcl.LIZJ(this.f)) {
                if (!aweme.isNearbyClientShow) {
                    aweme.isNearbyClientShow = true;
                    NearbyC2BridgeViewModel nearbyC2BridgeViewModel = this.p;
                    if (nearbyC2BridgeViewModel != null && (mutableLiveData3 = nearbyC2BridgeViewModel.o) != null) {
                        NearbyC2CardData nearbyC2CardData2 = this.f;
                        if (nearbyC2CardData2 != null && (nearbyC2DynamicCard3 = nearbyC2CardData2.getNearbyC2DynamicCard()) != null) {
                            cardId = nearbyC2DynamicCard3.getCardId();
                        } else {
                            cardId = null;
                        }
                        mutableLiveData3.setValue(cardId);
                    }
                    C979530bUK c979530bUK = new C979530bUK(0);
                    InterfaceC997190bwo interfaceC997190bwo = this.o;
                    if (interfaceC997190bwo != null && (pageType2 = interfaceC997190bwo.getPageType()) != null) {
                        boolean z = NearbyEnterStatusHelper.LIZLLL;
                        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(pageType2);
                        if (nearbyEnterStatusHelperLIZ != null) {
                            strLIZ2 = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
                        } else {
                            strLIZ2 = null;
                        }
                        if (strLIZ2 == null) {
                            strLIZ2 = "";
                        }
                        c979530bUK.LIZIZ("enter_from", strLIZ2, NearbyMonitorParameterType.METRIC);
                        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(pageType2);
                        if (nearbyEnterStatusHelperLIZ2 != null) {
                            strLIZIZ = nearbyEnterStatusHelperLIZ2.LIZ().LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        c979530bUK.LIZIZ("enter_method", strLIZIZ, NearbyMonitorParameterType.METRIC);
                        c979530bUK.LIZIZ("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType2), NearbyMonitorParameterType.METRIC);
                    }
                    c979530bUK.LIZIZ("type", "feed_expose", NearbyMonitorParameterType.METRIC);
                    NearbyC2CardData nearbyC2CardData3 = this.f;
                    if (nearbyC2CardData3 != null && (nearbyC2DynamicCard2 = nearbyC2CardData3.getNearbyC2DynamicCard()) != null) {
                        int cardType = nearbyC2DynamicCard2.getCardType();
                        if (cardType != 3) {
                            if (cardType != 4) {
                                if (cardType != 6) {
                                    str = "";
                                } else {
                                    str = "discountchannel";
                                }
                            } else {
                                str = "product";
                            }
                        } else {
                            str = "poi";
                        }
                    } else {
                        str = null;
                    }
                    c979530bUK.LIZIZ("feed_type", str, NearbyMonitorParameterType.METRIC);
                    NearbyC2CardData nearbyC2CardData4 = this.f;
                    if (nearbyC2CardData4 != null && (nearbyC2DynamicCard = nearbyC2CardData4.getNearbyC2DynamicCard()) != null) {
                        string3 = Integer.valueOf(nearbyC2DynamicCard.getCardType()).toString();
                    }
                    c979530bUK.LIZIZ("card_type", string3, NearbyMonitorParameterType.METRIC);
                    c979530bUK.report();
                    return;
                }
                return;
            }
            if (aweme.isNearbyClientShow) {
                return;
            }
            aweme.isNearbyClientShow = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mob(");
            NearbyC2CardData nearbyC2CardData5 = this.f;
            if (nearbyC2CardData5 != null) {
                string = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData5, null, 1, null)).toString();
            } else {
                string = null;
            }
            sb.append(string);
            sb.append(") card(");
            sb.append(aweme.getAid());
            sb.append(") show show_order(");
            NearbyC2CardData nearbyC2CardData6 = this.f;
            if (nearbyC2CardData6 != null) {
                string2 = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData6, null, 1, null)).toString();
            } else {
                string2 = null;
            }
            sb.append(string2);
            sb.append(") des");
            sb.append(aweme.previewTitle);
            StringBuilderCache.release(sb);
            Map mapLIZIZ = NearbyC2CardMobUtilsOpt.LIZIZ(aweme, LJIJJ(), this.j, this.f, false);
            InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.o.q0().LIZ);
            if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
                mapLIZIZ.putAll(mapJe);
            }
            C972830bJW<NearbyMobCommonManager> c972830bJW2 = NearbyMobCommonManager.LJI;
            NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(LJIJJ());
            if (nearbyMobCommonManagerLIZ != null) {
                map = nearbyMobCommonManagerLIZ.LIZIZ(aweme);
            } else {
                map = new HashMap<>();
            }
            mapLIZIZ.putAll(map);
            C1002310c54.LIZJ("fresh_client_show", mapLIZIZ);
            C979530bUK c979530bUK2 = new C979530bUK(0);
            InterfaceC997190bwo interfaceC997190bwo2 = this.o;
            if (interfaceC997190bwo2 != null && (pageType = interfaceC997190bwo2.getPageType()) != null) {
                boolean z2 = NearbyEnterStatusHelper.LIZLLL;
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ3 = C975750bOE.LIZ(pageType);
                if (nearbyEnterStatusHelperLIZ3 != null) {
                    strLIZ = nearbyEnterStatusHelperLIZ3.LIZ().LIZ();
                } else {
                    strLIZ = null;
                }
                if (strLIZ == null) {
                    strLIZ = "";
                }
                c979530bUK2.LIZIZ("enter_from", strLIZ, NearbyMonitorParameterType.METRIC);
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ4 = C975750bOE.LIZ(pageType);
                if (nearbyEnterStatusHelperLIZ4 != null) {
                    strLIZIZ2 = nearbyEnterStatusHelperLIZ4.LIZ().LIZIZ();
                }
                if (strLIZIZ2 == null) {
                    strLIZIZ2 = "";
                }
                c979530bUK2.LIZIZ("enter_method", strLIZIZ2, NearbyMonitorParameterType.METRIC);
                c979530bUK2.LIZIZ("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType), NearbyMonitorParameterType.METRIC);
            }
            c979530bUK2.LIZIZ("type", "feed_expose", NearbyMonitorParameterType.METRIC);
            c979530bUK2.LIZIZ("feed_type", NearbyC2CardMobUtils.LIZLLL(aweme), NearbyMonitorParameterType.METRIC);
            c979530bUK2.report();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not mob show because of nearby not show");
        C988110biA c988110biA2 = this.q;
        if (c988110biA2 != null && (mutableLiveData = c988110biA2.a) != null) {
            value = mutableLiveData.getValue();
        }
        sb2.append(value);
        StringBuilderCache.release(sb2);
        C985950beg c985950beg = this.r;
        if (c985950beg != null && (abstractC988070bi6 = this.n) != null) {
            synchronized (c985950beg) {
                ((ArrayList) c985950beg.a).add(abstractC988070bi6);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C991920boJ(AbstractC988070bi6 viewHolder, InterfaceC997190bwo nearbyC2Context) {
        super(nearbyC2Context);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        this.n = viewHolder;
        this.o = nearbyC2Context;
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        this.p = C982680bZP.LIZ(fragment, this.o.getPageType());
        this.q = C988100bi9.LIZ(fragment);
        this.r = this.n.h.LJIIJJI;
        ViewModelProviders.of(fragment).get(C987930bhs.class);
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void LIZJ(long j, NearbyC2CardState contextState) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && !C984760bcl.LIZJ(this.f) && !aweme.isNearbyPartialTimeMob) {
            aweme.isNearbyPartialTimeMob = true;
            Map mapLIZIZ = NearbyC2CardMobUtilsOpt.LIZIZ(aweme, LJIJJ(), this.j, this.f, false);
            mapLIZIZ.put("duration", String.valueOf(j));
            mapLIZIZ.put("leave_method", MobUtil.LIZJ(contextState));
            C1002310c54.LIZJ("fresh_client_partial_showtime", mapLIZIZ);
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Integer numValueOf;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardInvisiblePercent(contextState, f);
        if (this.s && f <= 0.0f) {
            this.s = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invisible aweme(");
            NearbyC2CardData nearbyC2CardData = this.f;
            String aid = null;
            if ((nearbyC2CardData instanceof NearbyC2CardData) && nearbyC2CardData != null) {
                numValueOf = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null));
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(") in presenter ");
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (aweme = nearbyC2CardData2.getAweme()) != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            sb.append(" is hiden");
            StringBuilderCache.release(sb);
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        NearbyC2CardData nearbyC2CardData;
        Aweme aweme;
        boolean z;
        Integer numValueOf;
        Aweme aweme2;
        NearbyC2CardData nearbyC2CardData2;
        Aweme aweme3;
        Aweme aweme4;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardVisiblePercent(contextState, f);
        if (!this.s && f > 0.0f) {
            this.s = true;
            NearbyC2CardData nearbyC2CardData3 = this.f;
            int positionInModule$default = 0;
            if (nearbyC2CardData3 != null && nearbyC2CardData3.isCache()) {
                C972830bJW<NearbyC2FeedPreloadManager> c972830bJW = NearbyC2FeedPreloadManager.f8721O;
                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(LJIJJ());
                if (nearbyC2FeedPreloadManagerLIZ != null && nearbyC2FeedPreloadManagerLIZ.LJ().LIZLLL) {
                    return;
                }
                C972830bJW<NearbyC2FeedCacheManager> c972830bJW2 = NearbyC2FeedCacheManager.LJIJ;
                NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(LJIJJ());
                if (nearbyC2FeedCacheManagerLIZ != null && nearbyC2FeedCacheManagerLIZ.LJFF()) {
                    return;
                }
            }
            if (this.n.k2() == 0) {
                NearbyC2CardData nearbyC2CardData4 = this.f;
                if (nearbyC2CardData4 != null && (aweme4 = nearbyC2CardData4.getAweme()) != null) {
                    aweme4.nearbyIsRight = false;
                }
            } else if (this.n.k2() == 1 && (nearbyC2CardData = this.f) != null && (aweme = nearbyC2CardData.getAweme()) != null) {
                aweme.nearbyIsRight = true;
            }
            NearbyC2CardData nearbyC2CardData5 = this.f;
            if (nearbyC2CardData5 != null && (aweme3 = nearbyC2CardData5.getAweme()) != null && aweme3.isNearbyClientShow) {
                z = true;
            } else {
                z = false;
            }
            String aid = null;
            if (!z && ((nearbyC2CardData2 = this.f) == null || !nearbyC2CardData2.isCache())) {
                NearbyC2CardData nearbyC2CardData6 = this.f;
                if (nearbyC2CardData6 != null) {
                    positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData6, null, 1, null);
                }
                C979490bUG.LIZ(new C962090b2C(String.valueOf(positionInModule$default + 1)), LJIJJ());
            }
            LJJ(this.f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("visible aweme(");
            NearbyC2CardData nearbyC2CardData7 = this.f;
            if ((nearbyC2CardData7 instanceof NearbyC2CardData) && nearbyC2CardData7 != null) {
                numValueOf = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData7, null, 1, null));
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(") in presenter ");
            NearbyC2CardData nearbyC2CardData8 = this.f;
            if (nearbyC2CardData8 != null && (aweme2 = nearbyC2CardData8.getAweme()) != null) {
                aid = aweme2.getAid();
            }
            sb.append(aid);
            sb.append(" is shown");
            StringBuilderCache.release(sb);
        }
    }
}
