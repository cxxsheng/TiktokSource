package Y;

import X.C010K;
import X.C0D23;
import X.C0D25;
import X.C0E4G;
import X.C1002310c54;
import X.C1015280cPz;
import X.C1511300pK1;
import X.C20300514Oq;
import X.C2238841CdD;
import X.C2330211G3c;
import X.C2344691GjY;
import X.C2344741Gjd;
import X.C2344761Gjf;
import X.C2352821Gwf;
import X.C3289019g;
import X.C329010CoK;
import X.C329020CoL;
import X.C334150Cwc;
import X.C5825028u;
import X.C5829028y;
import X.C622230OLy;
import X.C624620OVd;
import X.C800110VKc;
import X.C857530Xdk;
import X.C952350amU;
import X.InterfaceC2342691GgK;
import X.InterfaceC2342701GgL;
import X.InterfaceC2344971Gk0;
import X.RunnableC2340121GcB;
import X.RunnableC2340131GcC;
import X.RunnableC2342601GgB;
import X.RunnableC2342611GgC;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionLinearLayoutManager;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListListingPresenter;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesListFragment;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.davinci.views.AdvancedVideoRangeView;
import com.ss.android.ugc.aweme.davinci.views.AdvancedVideoRangeViewV2;
import com.ss.android.ugc.aweme.social.gif.QuickGifWidget;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes48.dex */
public class ASListenerS37S0100000_51 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    public static final void onScrollStateChanged$0(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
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
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS37S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$4(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                ((AdvancedVideoRangeView) aSListenerS37S0100000_51.l0).j = false;
            }
        } else {
            AdvancedVideoRangeView advancedVideoRangeView = (AdvancedVideoRangeView) aSListenerS37S0100000_51.l0;
            advancedVideoRangeView.j = true;
            advancedVideoRangeView.getOnScrollTouchUp().LJI(Long.valueOf(MathKt__MathJVMKt.roundToLong(r2.h / ((AdvancedVideoRangeView) aSListenerS37S0100000_51.l0).d)));
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                ((AdvancedVideoRangeViewV2) aSListenerS37S0100000_51.l0).k = false;
            }
        } else {
            AdvancedVideoRangeViewV2 advancedVideoRangeViewV2 = (AdvancedVideoRangeViewV2) aSListenerS37S0100000_51.l0;
            advancedVideoRangeViewV2.k = true;
            advancedVideoRangeViewV2.getOnScrollTouchUp().LJI(Long.valueOf(MathKt__MathJVMKt.roundToLong(r2.i / ((AdvancedVideoRangeViewV2) aSListenerS37S0100000_51.l0).e)));
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                QuickGifWidget quickGifWidget = (QuickGifWidget) aSListenerS37S0100000_51.l0;
                QmiHandler.removeCallbacks2(quickGifWidget.p, quickGifWidget.q);
                return;
            }
            return;
        }
        QuickGifWidget quickGifWidget2 = (QuickGifWidget) aSListenerS37S0100000_51.l0;
        QmiHandler.removeCallbacks2(quickGifWidget2.p, quickGifWidget2.q);
        quickGifWidget2.p.postDelayed(quickGifWidget2.q, 8000L);
    }

    public static final void onScrollStateChanged$3(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i) {
        MutableLiveData<Map<String, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InterfaceC2342691GgK interfaceC2342691GgK = ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).g;
        if (interfaceC2342691GgK != null) {
            interfaceC2342691GgK.onScrollStateChanged(i);
        }
        if (i == 0) {
            if (recyclerView.computeVerticalScrollOffset() == 0) {
                ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).GV().put("action", 2);
                ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).GV().put("offset", 0);
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV = ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV();
                if (liveGoodsShelvesViewModelFV != null && (mutableLiveData = liveGoodsShelvesViewModelFV.f8012m) != null) {
                    mutableLiveData.setValue(((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).GV());
                }
            }
        } else {
            if (i == 1) {
                HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_shelf_start_scroll");
            } else if (i == 0) {
            }
            super.onScrollStateChanged(recyclerView, i);
        }
        GoodsShelvesPagingFragment goodsShelvesPagingFragment = (GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0;
        goodsShelvesPagingFragment.getClass();
        C952350amU.LIZJ(new RunnableC2340131GcC(false, goodsShelvesPagingFragment), 300L);
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$7(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i) {
        MutableLiveData<Map<String, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InterfaceC2342701GgL interfaceC2342701GgL = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).g;
        if (interfaceC2342701GgL != null) {
            interfaceC2342701GgL.onScrollStateChanged(i);
        }
        if (i == 0) {
            if (recyclerView.computeVerticalScrollOffset() == 0) {
                ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV().put("action", 2);
                ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV().put("offset", 0);
                com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModelEV = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).EV();
                if (liveGoodsShelvesViewModelEV != null && (mutableLiveData = liveGoodsShelvesViewModelEV.f11051m) != null) {
                    mutableLiveData.setValue(((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV());
                }
            }
        } else {
            if (i == 1) {
                C2238841CdD.LIZ(new C20300514Oq("live_life_shelf_start_scroll"));
            } else if (i == 0) {
            }
            super.onScrollStateChanged(recyclerView, i);
        }
        com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment goodsShelvesPagingFragment = (com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0;
        goodsShelvesPagingFragment.getClass();
        ThreadUtils.LIZJ(300L, new RunnableC2342611GgC(false, goodsShelvesPagingFragment));
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$1(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i) {
        boolean z;
        IShoppingPerfOptService iShoppingPerfOptService;
        IShoppingPerfOptService iShoppingPerfOptService2;
        InterfaceC2344971Gk0 interfaceC2344971Gk0LJJLIIIJJIZ;
        IShoppingPerfOptService iShoppingPerfOptService3;
        InterfaceC2344971Gk0 interfaceC2344971Gk0LJJLIIIJJIZ2;
        IShoppingPerfOptService iShoppingPerfOptService4;
        IShoppingPerfOptService iShoppingPerfOptService5;
        IShoppingPerfOptService iShoppingPerfOptService6;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C2344741Gjd c2344741Gjd = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).k;
        if (i != 0) {
            if (i == 1) {
                c2344741Gjd.LIZLLL = true;
            }
        } else {
            if (c2344741Gjd.LIZJ != 0 && c2344741Gjd.LJ != 1) {
                c2344741Gjd.LIZIZ.invoke();
                c2344741Gjd.LJ = 1;
            }
            c2344741Gjd.LIZLLL = false;
        }
        c2344741Gjd.LIZJ = i;
        LivePromotionListListingPresenter livePromotionListListingPresenter = (LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0;
        livePromotionListListingPresenter.getClass();
        if (i != 1 && i != 2) {
            C0D25.LIZ.getClass();
            C0D23 c0d23 = C0D23.LIZ;
            c0d23.getClass();
            if (C0D23.LIZ().LJFF() && (iShoppingPerfOptService6 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class)) != null) {
                iShoppingPerfOptService6.stopBlockGc("dy_shopping_promotion_list_swipe");
            }
            C329020CoL.LIZ.getClass();
            if (C334150Cwc.LIZ().LJFF()) {
                C329020CoL.LIZ(false);
            }
            c0d23.getClass();
            if (C0D23.LIZ().LJIIL() && (iShoppingPerfOptService5 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class)) != null) {
                iShoppingPerfOptService5.requestBlockJitGc(false);
            }
            z = true;
        } else {
            if (livePromotionListListingPresenter.o) {
                C0D25.LIZ.getClass();
                C0D23 c0d232 = C0D23.LIZ;
                c0d232.getClass();
                if (C0D23.LIZ().LJFF() && (iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class)) != null) {
                    iShoppingPerfOptService2.startBlockGc("dy_shopping_promotion_list_swipe");
                }
                C329020CoL.LIZ.getClass();
                if (C334150Cwc.LIZ().LJFF()) {
                    C329020CoL.LIZ(true);
                }
                c0d232.getClass();
                if (C0D23.LIZ().LJIIL() && (iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class)) != null) {
                    iShoppingPerfOptService.requestBlockJitGc(true);
                }
            }
            z = false;
        }
        livePromotionListListingPresenter.o = z;
        LivePromotionListListingPresenter livePromotionListListingPresenter2 = (LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0;
        PromotionLinearLayoutManager promotionLinearLayoutManager = null;
        if (!livePromotionListListingPresenter2.i) {
            livePromotionListListingPresenter2.i = true;
            new C622230OLy("livesdk_live_list_swipe", livePromotionListListingPresenter2.LLJJL().hl1()).LJII(null);
        }
        if (i == 0) {
            C329010CoK.LIZ.getClass();
            if (BusinessSample.LIZJ() == 1 && (iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class)) != null) {
                iShoppingPerfOptService4.closeAnimDelay();
            }
            if (EComABUtils.getPreloadListHeadImage() == 1) {
                if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
                    PromotionLinearLayoutManager promotionLinearLayoutManager2 = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).g;
                    if (promotionLinearLayoutManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                        promotionLinearLayoutManager2 = null;
                    }
                    final int iFindFirstVisibleItemPosition = promotionLinearLayoutManager2.findFirstVisibleItemPosition();
                    PromotionLinearLayoutManager promotionLinearLayoutManager3 = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).g;
                    if (promotionLinearLayoutManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                    } else {
                        promotionLinearLayoutManager = promotionLinearLayoutManager3;
                    }
                    final int iFindLastVisibleItemPosition = promotionLinearLayoutManager.findLastVisibleItemPosition();
                    final LivePromotionListListingPresenter livePromotionListListingPresenter3 = (LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0;
                    Single.fromCallable(new Callable() { // from class: X.1GjI
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            C624620OVd c624620OVd = livePromotionListListingPresenter3.e;
                            if (c624620OVd == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("listingViewModel");
                                c624620OVd = null;
                            }
                            c624620OVd.LJIIIZ(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
                            return Unit.INSTANCE;
                        }
                    }).subscribeOn(Schedulers.io()).subscribe();
                } else {
                    C624620OVd c624620OVd = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).e;
                    if (c624620OVd == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listingViewModel");
                        c624620OVd = null;
                    }
                    PromotionLinearLayoutManager promotionLinearLayoutManager4 = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).g;
                    if (promotionLinearLayoutManager4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                        promotionLinearLayoutManager4 = null;
                    }
                    int iFindFirstVisibleItemPosition2 = promotionLinearLayoutManager4.findFirstVisibleItemPosition();
                    PromotionLinearLayoutManager promotionLinearLayoutManager5 = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).g;
                    if (promotionLinearLayoutManager5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                    } else {
                        promotionLinearLayoutManager = promotionLinearLayoutManager5;
                    }
                    c624620OVd.LJIIIZ(iFindFirstVisibleItemPosition2, promotionLinearLayoutManager.findLastVisibleItemPosition());
                }
            }
            if (((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).LLJJL().G && (interfaceC2344971Gk0LJJLIIIJJIZ2 = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).LLJLLL().LJJLIIIJJIZ()) != null) {
                interfaceC2344971Gk0LJJLIIIJJIZ2.LJII();
                return;
            }
            return;
        }
        C329010CoK.LIZ.getClass();
        if (BusinessSample.LIZJ() == 1 && (iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class)) != null) {
            iShoppingPerfOptService3.openAnimDelay();
        }
        if (!((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).LLJJL().G || (interfaceC2344971Gk0LJJLIIIJJIZ = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).LLJLLL().LJJLIIIJJIZ()) == null) {
            return;
        }
        interfaceC2344971Gk0LJJLIIIJJIZ.LJI();
    }

    public static final void onScrollStateChanged$2(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i) {
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelGV;
        String roomId;
        String anchorId;
        String enterMethod;
        String enterFromMerge;
        String actionType;
        MutableLiveData<Map<String, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InterfaceC2342691GgK interfaceC2342691GgK = ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).s;
        if (interfaceC2342691GgK != null) {
            interfaceC2342691GgK.onScrollStateChanged(i);
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1 = null;
        if (i == 0) {
            RecyclerView recyclerView2 = ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).e;
            if (recyclerView2 == null || recyclerView2.computeVerticalScrollOffset() == 0) {
                ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).HV().put("action", 2);
                ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).HV().put("offset", 0);
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelGV2 = ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).GV();
                if (liveGoodsShelvesViewModelGV2 != null && (mutableLiveData = liveGoodsShelvesViewModelGV2.f8012m) != null) {
                    mutableLiveData.setValue(((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).HV());
                }
            }
        } else {
            if (i == 1) {
                HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_shelf_start_scroll");
                if (C5825028u.LIZ() && (liveGoodsShelvesViewModelGV = ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).GV()) != null) {
                    GoodsShelvesListFragment goodsShelvesListFragment = (GoodsShelvesListFragment) aSListenerS37S0100000_51.l0;
                    boolean z = liveGoodsShelvesViewModelGV.R;
                    if (z || liveGoodsShelvesViewModelGV.Q || liveGoodsShelvesViewModelGV.S > 0) {
                        String uniqueKey = goodsShelvesListFragment.d;
                        Map customMap = MapsKt__MapsKt.mapOf(TuplesKt.to("blocking_request_on_new_activity", C800110VKc.LIZIZ(z)), TuplesKt.to("blocking_request_on_new_fragment", C800110VKc.LIZIZ(liveGoodsShelvesViewModelGV.Q)), TuplesKt.to("blocking_request_on_goods_detail", String.valueOf(liveGoodsShelvesViewModelGV.S)));
                        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                        Intrinsics.checkNotNullParameter(customMap, "customMap");
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
                        if (liveLocalLifeViewModelLIZ != null) {
                            liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str = "";
                        if (liveLocalLifeRoomInfoIl1 == null || (roomId = liveLocalLifeRoomInfoIl1.getRoomId()) == null) {
                            roomId = "";
                        }
                        linkedHashMap.put("room_id", roomId);
                        if (liveLocalLifeRoomInfoIl1 == null || (anchorId = liveLocalLifeRoomInfoIl1.getAnchorId()) == null) {
                            anchorId = "";
                        }
                        linkedHashMap.put("anchor_id", anchorId);
                        if (liveLocalLifeRoomInfoIl1 == null || (enterMethod = liveLocalLifeRoomInfoIl1.getEnterMethod()) == null) {
                            enterMethod = "";
                        }
                        linkedHashMap.put("enter_method", enterMethod);
                        if (liveLocalLifeRoomInfoIl1 == null || (enterFromMerge = liveLocalLifeRoomInfoIl1.getEnterFromMerge()) == null) {
                            enterFromMerge = "";
                        }
                        linkedHashMap.put("enter_from_merge", enterFromMerge);
                        if (liveLocalLifeRoomInfoIl1 != null && (actionType = liveLocalLifeRoomInfoIl1.getActionType()) != null) {
                            str = actionType;
                        }
                        linkedHashMap.put("action_type", str);
                        linkedHashMap.putAll(customMap);
                        C1015280cPz.LIZJ("live_life_shelf_reset_blocking_request_info", linkedHashMap);
                        liveGoodsShelvesViewModelGV.R = false;
                        liveGoodsShelvesViewModelGV.Q = false;
                        liveGoodsShelvesViewModelGV.S = 0;
                    }
                }
            } else if (i == 0) {
            }
            super.onScrollStateChanged(recyclerView, i);
        }
        GoodsShelvesListFragment goodsShelvesListFragment2 = (GoodsShelvesListFragment) aSListenerS37S0100000_51.l0;
        goodsShelvesListFragment2.getClass();
        C952350amU.LIZJ(new RunnableC2340121GcB(false, goodsShelvesListFragment2), 300L);
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$6(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i) {
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV;
        com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1;
        String roomId;
        String anchorId;
        String enterMethod;
        String enterFromMerge;
        String actionType;
        MutableLiveData<Map<String, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InterfaceC2342701GgL interfaceC2342701GgL = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).s;
        if (interfaceC2342701GgL != null) {
            interfaceC2342701GgL.onScrollStateChanged(i);
        }
        if (i == 0) {
            RecyclerView recyclerView2 = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).e;
            if (recyclerView2 == null || recyclerView2.computeVerticalScrollOffset() == 0) {
                ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).GV().put("action", 2);
                ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).GV().put("offset", 0);
                com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV2 = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).FV();
                if (liveGoodsShelvesViewModelFV2 != null && (mutableLiveData = liveGoodsShelvesViewModelFV2.f11051m) != null) {
                    mutableLiveData.setValue(((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).GV());
                }
            }
        } else {
            if (i == 1) {
                C2238841CdD.LIZ(new C20300514Oq("live_life_shelf_start_scroll"));
                if (C010K.LIZ() && (liveGoodsShelvesViewModelFV = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).FV()) != null) {
                    com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment goodsShelvesListFragment = (com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0;
                    boolean z = liveGoodsShelvesViewModelFV.R;
                    if (z || liveGoodsShelvesViewModelFV.Q || liveGoodsShelvesViewModelFV.S > 0) {
                        String uniqueKey = goodsShelvesListFragment.d;
                        Map customMap = MapsKt__MapsKt.mapOf(TuplesKt.to("blocking_request_on_new_activity", C800110VKc.LIZIZ(z)), TuplesKt.to("blocking_request_on_new_fragment", C800110VKc.LIZIZ(liveGoodsShelvesViewModelFV.Q)), TuplesKt.to("blocking_request_on_goods_detail", String.valueOf(liveGoodsShelvesViewModelFV.S)));
                        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                        Intrinsics.checkNotNullParameter(customMap, "customMap");
                        com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
                        if (liveLocalLifeViewModelLIZ != null) {
                            liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
                        } else {
                            liveLocalLifeRoomInfoIl1 = null;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str = "";
                        if (liveLocalLifeRoomInfoIl1 == null || (roomId = liveLocalLifeRoomInfoIl1.getRoomId()) == null) {
                            roomId = "";
                        }
                        linkedHashMap.put("room_id", roomId);
                        if (liveLocalLifeRoomInfoIl1 == null || (anchorId = liveLocalLifeRoomInfoIl1.getAnchorId()) == null) {
                            anchorId = "";
                        }
                        linkedHashMap.put("anchor_id", anchorId);
                        if (liveLocalLifeRoomInfoIl1 == null || (enterMethod = liveLocalLifeRoomInfoIl1.getEnterMethod()) == null) {
                            enterMethod = "";
                        }
                        linkedHashMap.put("enter_method", enterMethod);
                        if (liveLocalLifeRoomInfoIl1 == null || (enterFromMerge = liveLocalLifeRoomInfoIl1.getEnterFromMerge()) == null) {
                            enterFromMerge = "";
                        }
                        linkedHashMap.put("enter_from_merge", enterFromMerge);
                        if (liveLocalLifeRoomInfoIl1 != null && (actionType = liveLocalLifeRoomInfoIl1.getActionType()) != null) {
                            str = actionType;
                        }
                        linkedHashMap.put("action_type", str);
                        linkedHashMap.putAll(customMap);
                        C1002310c54.LIZJ("live_life_shelf_reset_blocking_request_info", linkedHashMap);
                        liveGoodsShelvesViewModelFV.R = false;
                        liveGoodsShelvesViewModelFV.Q = false;
                        liveGoodsShelvesViewModelFV.S = 0;
                    }
                }
            } else if (i == 0) {
            }
            super.onScrollStateChanged(recyclerView, i);
        }
        com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment goodsShelvesListFragment2 = (com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0;
        goodsShelvesListFragment2.getClass();
        ThreadUtils.LIZJ(300L, new RunnableC2342601GgB(false, goodsShelvesListFragment2));
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrolled$0(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i, int i2) {
        if (((C2352821Gwf) aSListenerS37S0100000_51.l0).f4937m.getCount() > 1 && ((C2352821Gwf) aSListenerS37S0100000_51.l0).f4937m.getCount() <= ((C2352821Gwf) aSListenerS37S0100000_51.l0).f4937m.getFirstVisiblePosition() + ((C2352821Gwf) aSListenerS37S0100000_51.l0).f4937m.getChildCount() + 5) {
            ((C2352821Gwf) aSListenerS37S0100000_51.l0).CV();
        }
    }

    public static final void onScrolled$2(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i, int i2) {
        int iComputeVerticalScrollOffset;
        MutableLiveData<Map<String, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        InterfaceC2342691GgK interfaceC2342691GgK = ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).s;
        if (interfaceC2342691GgK != null) {
            interfaceC2342691GgK.onScrolled(i2);
        }
        int i3 = 1;
        if (C5829028y.LIZ() != 1) {
            ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).EV();
        }
        Map<String, Integer> mapHV = ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).HV();
        if (i2 <= 0) {
            i3 = 2;
        }
        mapHV.put("action", Integer.valueOf(i3));
        Map<String, Integer> mapHV2 = ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).HV();
        RecyclerView recyclerView2 = ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).e;
        if (recyclerView2 != null) {
            iComputeVerticalScrollOffset = recyclerView2.computeVerticalScrollOffset();
        } else {
            iComputeVerticalScrollOffset = 0;
        }
        mapHV2.put("offset", Integer.valueOf(iComputeVerticalScrollOffset));
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelGV = ((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).GV();
        if (liveGoodsShelvesViewModelGV != null && (mutableLiveData = liveGoodsShelvesViewModelGV.f8012m) != null) {
            mutableLiveData.setValue(((GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).HV());
        }
    }

    public static final void onScrolled$4(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableScrollCallback = ");
        sb.append(((AdvancedVideoRangeView) aSListenerS37S0100000_51.l0).i);
        StringBuilderCache.release(sb);
        AdvancedVideoRangeView advancedVideoRangeView = (AdvancedVideoRangeView) aSListenerS37S0100000_51.l0;
        if (advancedVideoRangeView.i) {
            advancedVideoRangeView.h += i;
            if (advancedVideoRangeView.g != null && advancedVideoRangeView.d != 0.0f) {
                advancedVideoRangeView.getCurStartTimeEvent().LJI(Long.valueOf(MathKt__MathJVMKt.roundToLong(advancedVideoRangeView.h / advancedVideoRangeView.d)));
                advancedVideoRangeView.getRangeSeekEvent().LJI(Long.valueOf(MathKt__MathJVMKt.roundToLong((advancedVideoRangeView.getCursorOffsetX() + advancedVideoRangeView.h) / advancedVideoRangeView.d)));
            }
        }
    }

    public static final void onScrolled$5(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableScrollCallback = ");
        sb.append(((AdvancedVideoRangeViewV2) aSListenerS37S0100000_51.l0).j);
        StringBuilderCache.release(sb);
        AdvancedVideoRangeViewV2 advancedVideoRangeViewV2 = (AdvancedVideoRangeViewV2) aSListenerS37S0100000_51.l0;
        if (advancedVideoRangeViewV2.j) {
            advancedVideoRangeViewV2.i += i;
            if (advancedVideoRangeViewV2.h != null && advancedVideoRangeViewV2.e != 0.0f) {
                advancedVideoRangeViewV2.getCurStartTimeEvent().LJI(Long.valueOf(MathKt__MathJVMKt.roundToLong(advancedVideoRangeViewV2.i / advancedVideoRangeViewV2.e)));
                advancedVideoRangeViewV2.getRangeSeekEvent().LJI(Long.valueOf(MathKt__MathJVMKt.roundToLong((advancedVideoRangeViewV2.getCursorOffsetX() + advancedVideoRangeViewV2.i) / advancedVideoRangeViewV2.e)));
            }
        }
    }

    public static final void onScrolled$6(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i, int i2) {
        int iComputeVerticalScrollOffset;
        MutableLiveData<Map<String, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        InterfaceC2342701GgL interfaceC2342701GgL = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).s;
        if (interfaceC2342701GgL != null) {
            interfaceC2342701GgL.onScrolled(i2);
        }
        int i3 = 1;
        if (C3289019g.LIZ() != 1) {
            ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).CV();
        }
        Map<String, Integer> mapGV = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).GV();
        if (i2 <= 0) {
            i3 = 2;
        }
        mapGV.put("action", Integer.valueOf(i3));
        Map<String, Integer> mapGV2 = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).GV();
        RecyclerView recyclerView2 = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).e;
        if (recyclerView2 != null) {
            iComputeVerticalScrollOffset = recyclerView2.computeVerticalScrollOffset();
        } else {
            iComputeVerticalScrollOffset = 0;
        }
        mapGV2.put("offset", Integer.valueOf(iComputeVerticalScrollOffset));
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).FV();
        if (liveGoodsShelvesViewModelFV != null && (mutableLiveData = liveGoodsShelvesViewModelFV.f11051m) != null) {
            mutableLiveData.setValue(((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment) aSListenerS37S0100000_51.l0).GV());
        }
    }

    public static final void onScrolled$1(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i, int i2) {
        InterfaceC2344971Gk0 interfaceC2344971Gk0LJJLIIIJJIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C2344741Gjd c2344741Gjd = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).k;
        if (c2344741Gjd.LIZLLL && i2 != 0) {
            c2344741Gjd.LIZ.invoke();
            c2344741Gjd.LJ = 0;
            c2344741Gjd.LIZLLL = false;
        }
        if (recyclerView.computeVerticalScrollExtent() + recyclerView.computeVerticalScrollOffset() >= recyclerView.computeVerticalScrollRange() && ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).LLJJL().G && (interfaceC2344971Gk0LJJLIIIJJIZ = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).LLJLLL().LJJLIIIJJIZ()) != null) {
            interfaceC2344971Gk0LJJLIIIJJIZ.LIZ();
        }
        C0E4G<C2344691GjY> c0e4g = null;
        if (i2 > 0) {
            if (recyclerView.computeVerticalScrollExtent() + recyclerView.computeVerticalScrollOffset() >= recyclerView.computeVerticalScrollRange()) {
                C0E4G<C2344691GjY> c0e4g2 = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).LLJJL().f6851t;
                if (c0e4g2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listing");
                } else {
                    c0e4g = c0e4g2;
                }
                c0e4g.LIZJ.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i2 >= 0 || recyclerView.computeVerticalScrollOffset() > 0) {
            return;
        }
        C0E4G<C2344691GjY> c0e4g3 = ((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).LLJJL().f6851t;
        if (c0e4g3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listing");
        } else {
            c0e4g = c0e4g3;
        }
        c0e4g.LIZJ.invoke(Boolean.FALSE);
        C2330211G3c.LIZLLL(((LivePromotionListListingPresenter) aSListenerS37S0100000_51.l0).LLJJL(), C2344761Gjf.LIZ);
    }

    public static final void onScrolled$3(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i, int i2) {
        int i3;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV2;
        MutableLiveData<Map<String, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        InterfaceC2342691GgK interfaceC2342691GgK = ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).g;
        if (interfaceC2342691GgK != null) {
            interfaceC2342691GgK.onScrolled(i2);
        }
        if (C5829028y.LIZ() != 1) {
            ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).EV();
        }
        Map<String, Integer> mapGV = ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).GV();
        if (i2 > 0) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        mapGV.put("action", Integer.valueOf(i3));
        ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).GV().put("offset", Integer.valueOf(recyclerView.computeVerticalScrollOffset()));
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV3 = ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV();
        if (liveGoodsShelvesViewModelFV3 != null && (mutableLiveData = liveGoodsShelvesViewModelFV3.f8012m) != null) {
            mutableLiveData.setValue(((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).GV());
        }
        if (i2 > 0) {
            if (recyclerView.computeVerticalScrollExtent() + recyclerView.computeVerticalScrollOffset() >= recyclerView.computeVerticalScrollRange() && (liveGoodsShelvesViewModelFV2 = ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV()) != null) {
                liveGoodsShelvesViewModelFV2.G.LJI(true);
                return;
            }
            return;
        }
        if (i2 >= 0 || recyclerView.computeVerticalScrollOffset() > 0 || (liveGoodsShelvesViewModelFV = ((GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV()) == null) {
            return;
        }
        liveGoodsShelvesViewModelFV.G.LJI(false);
    }

    public static final void onScrolled$7(ASListenerS37S0100000_51 aSListenerS37S0100000_51, RecyclerView recyclerView, int i, int i2) {
        int i3;
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModelEV;
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModelEV2;
        MutableLiveData<Map<String, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        InterfaceC2342701GgL interfaceC2342701GgL = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).g;
        if (interfaceC2342701GgL != null) {
            interfaceC2342701GgL.onScrolled(i2);
        }
        if (C3289019g.LIZ() != 1) {
            ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).CV();
        }
        Map<String, Integer> mapFV = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV();
        if (i2 > 0) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        mapFV.put("action", Integer.valueOf(i3));
        ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV().put("offset", Integer.valueOf(recyclerView.computeVerticalScrollOffset()));
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModelEV3 = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).EV();
        if (liveGoodsShelvesViewModelEV3 != null && (mutableLiveData = liveGoodsShelvesViewModelEV3.f11051m) != null) {
            mutableLiveData.setValue(((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).FV());
        }
        if (i2 > 0) {
            if (recyclerView.computeVerticalScrollExtent() + recyclerView.computeVerticalScrollOffset() >= recyclerView.computeVerticalScrollRange() && (liveGoodsShelvesViewModelEV2 = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).EV()) != null) {
                liveGoodsShelvesViewModelEV2.G.LJII(true);
                return;
            }
            return;
        }
        if (i2 >= 0 || recyclerView.computeVerticalScrollOffset() > 0 || (liveGoodsShelvesViewModelEV = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aSListenerS37S0100000_51.l0).EV()) == null) {
            return;
        }
        liveGoodsShelvesViewModelEV.G.LJII(false);
    }
}
