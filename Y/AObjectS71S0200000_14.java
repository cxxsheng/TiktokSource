package Y;

import X.C0DTW;
import X.C0DU9;
import X.C0NJF;
import X.C0NLN;
import X.C0NLX;
import X.C0NMA;
import X.C0NMB;
import X.C0NMG;
import X.C0NMH;
import X.C0NMI;
import X.C0NMO;
import X.C0NMQ;
import X.C0NNY;
import X.C0NNZ;
import X.C0NP7;
import X.C0NT8;
import X.C0NU4;
import X.C0NX9;
import X.C0NXQ;
import X.C0NY8;
import X.C0O0W;
import X.C0OM5;
import X.C0OR0;
import X.C0ORO;
import X.C0ORT;
import X.C0OV6;
import X.C1886380z4z;
import X.C1G3B;
import X.C2214481Bf1;
import X.C2344151Gig;
import X.C2346411GmK;
import X.C333070Cus;
import X.C337470D4s;
import X.C337620D5h;
import X.C357840Dtj;
import X.C596120NJn;
import X.C598380NSf;
import X.C598700NTl;
import X.C598750NTq;
import X.C598970NUm;
import X.C602640Ndb;
import X.C606560Njv;
import X.C606570Njw;
import X.C609480Nod;
import X.C609660Nov;
import X.C612510NtW;
import X.C612650Ntk;
import X.C623620ORh;
import X.InterfaceC1162704Zy;
import X.InterfaceC602670Nde;
import X.InterfaceC610060NpZ;
import X.ViewOnClickListenerC609690Noy;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.MotionEventCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module.ExplainCardUIModule;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AboveCardPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.ExplainCardPresenter;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.store.home.entity.ECShopBrandHeaderStyleDto;
import com.bytedance.android.shopping.store.home.presenter.ECShopBackgroundPresenterBrand;
import com.bytedance.android.shopping.store.mall.follows.FollowStoreResponse;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStorePresenter;
import com.bytedance.android.shopping.store.moments.dto.HybridListDTO;
import com.bytedance.android.shopping.store.tabkit.mixframe.ECTabKitMixFrameResponse;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixEnginePresenter;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixFrameStatusPresenter;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.android.window.shop.WindowLaunchTask;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyleRootPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyledBackgroundPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowFloatLayerPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.vo.ShopComponentResponseVO;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class AObjectS71S0200000_14 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onChanged$1(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        final AboveCardPresenter aboveCardPresenter = (AboveCardPresenter) aObjectS71S0200000_14.l0;
        final ExplainCardViewModel explainCardViewModel = (ExplainCardViewModel) aObjectS71S0200000_14.l1;
        UtilityKotlinExtentionsKt.LIZIZ.postDelayed(new Runnable() { // from class: X.0ORQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aboveCardPresenter.c = true;
                ECUIPromotion value = explainCardViewModel.j.getValue();
                if (value != null) {
                    aboveCardPresenter.V(value);
                }
            }
        }, 160L);
    }

    public static final void onChanged$20(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        io.reactivex.Observer observer = (io.reactivex.Observer) aObjectS71S0200000_14.l0;
        Intrinsics.checkNotNull(obj);
        observer.onNext(obj);
        ((io.reactivex.Observer) aObjectS71S0200000_14.l0).onComplete();
        ((C612650Ntk) aObjectS71S0200000_14.l1).LIZLLL(aObjectS71S0200000_14);
    }

    public static final void onChanged$29(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            C602640Ndb c602640Ndb = (C602640Ndb) aObjectS71S0200000_14.l0;
            InterfaceC602670Nde interfaceC602670Nde = (InterfaceC602670Nde) aObjectS71S0200000_14.l1;
            boolean zBooleanValue = bool.booleanValue();
            if (zBooleanValue) {
                c602640Ndb.LJIIL();
            }
            interfaceC602670Nde.LIZLLL(zBooleanValue);
        }
    }

    public static final void onChanged$30(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            C609480Nod c609480Nod = (C609480Nod) aObjectS71S0200000_14.l0;
            InterfaceC610060NpZ interfaceC610060NpZ = (InterfaceC610060NpZ) aObjectS71S0200000_14.l1;
            boolean zBooleanValue = bool.booleanValue();
            if (zBooleanValue) {
                IECLivePlayerClient iECLivePlayerClient = c609480Nod.LIZLLL;
                if (iECLivePlayerClient != null) {
                    iECLivePlayerClient.release();
                }
                c609480Nod.LIZLLL = null;
            }
            interfaceC610060NpZ.LIZLLL(zBooleanValue);
        }
    }

    public static final void onChanged$4(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        final C0ORO c0oro = (C0ORO) aObjectS71S0200000_14.l0;
        final ExplainCardViewModel explainCardViewModel = (ExplainCardViewModel) aObjectS71S0200000_14.l1;
        UtilityKotlinExtentionsKt.LIZIZ.postDelayed(new Runnable() { // from class: X.0ORR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c0oro.c = true;
                ECUIPromotion value = explainCardViewModel.j.getValue();
                if (value != null) {
                    c0oro.V(value);
                }
            }
        }, 160L);
    }

    public static final void onChanged$7(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        if (!Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((Function0) aObjectS71S0200000_14.l0).invoke();
            ((ECMallFeed) aObjectS71S0200000_14.l1).LJLIIL.removeObserver(aObjectS71S0200000_14);
        }
    }

    public static final void onChanged$14(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        FollowStoreResponse followStoreResponse = (FollowStoreResponse) obj;
        if (followStoreResponse.isFirstFrame() || followStoreResponse.getRequestAfterCache()) {
            View view = (View) aObjectS71S0200000_14.l0;
            final C596120NJn c596120NJn = (C596120NJn) aObjectS71S0200000_14.l1;
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0NJm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c596120NJn.LLJLLL(false, true, true);
                }
            }, 1000L);
        }
    }

    public static final void onChanged$2(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        Object obj2;
        C0ORT c0ort = (C0ORT) obj;
        ECUIPromotion value = ((ExplainCardViewModel) aObjectS71S0200000_14.l0).j.getValue();
        if (c0ort != null) {
            obj2 = c0ort.LIZ;
        } else {
            obj2 = null;
        }
        UtilityKotlinExtentionsKt.LIZLLL(value, obj2, new ALambdaS951S0100000_14((AboveCardPresenter) aObjectS71S0200000_14.l1, 22));
    }

    public static final void onChanged$22(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        WindowLoadStatus windowLoadStatus = (WindowLoadStatus) obj;
        if (windowLoadStatus != null) {
            int i = C0NNY.LIZ[windowLoadStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((WindowLazyStatusView) aObjectS71S0200000_14.l0).LIZIZ(C606560Njv.LIZ);
                        return;
                    }
                    return;
                } else {
                    ((WindowLazyStatusView) aObjectS71S0200000_14.l0).LIZ();
                    ((View) aObjectS71S0200000_14.l1).setVisibility(8);
                    return;
                }
            }
            ((WindowLazyStatusView) aObjectS71S0200000_14.l0).LIZIZ(C606570Njw.LIZ);
        }
    }

    public static final void onChanged$23(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        View view = ((ECWindowDialogStyleRootPresenter) aObjectS71S0200000_14.l0).l;
        if (view != null) {
            view.setVisibility(8);
        }
        ((ECWindowDialogStyleRootPresenter) aObjectS71S0200000_14.l0).a0().g.LJ.LIZJ((LifecycleOwner) aObjectS71S0200000_14.l1);
    }

    public static final void onChanged$24(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        WindowLoadStatus windowLoadStatus = (WindowLoadStatus) obj;
        if (windowLoadStatus != null) {
            int i = C0NNZ.LIZ[windowLoadStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((WindowLazyStatusView) aObjectS71S0200000_14.l0).LIZIZ(C606560Njv.LIZ);
                        return;
                    }
                    return;
                } else {
                    ((WindowLazyStatusView) aObjectS71S0200000_14.l0).LIZ();
                    ((View) aObjectS71S0200000_14.l1).setVisibility(8);
                    return;
                }
            }
            ((WindowLazyStatusView) aObjectS71S0200000_14.l0).LIZIZ(C606570Njw.LIZ);
        }
    }

    public static final void onChanged$25(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        View view = ((ECWindowRootPresenter) aObjectS71S0200000_14.l0).k;
        if (view != null) {
            view.setVisibility(8);
        }
        ((ECWindowRootPresenter) aObjectS71S0200000_14.l0).a0().g.LJ.LIZJ((LifecycleOwner) aObjectS71S0200000_14.l1);
    }

    public static final void onChanged$5(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        Object obj2;
        C0ORT c0ort = (C0ORT) obj;
        ECUIPromotion value = ((ExplainCardViewModel) aObjectS71S0200000_14.l0).j.getValue();
        if (c0ort != null) {
            obj2 = c0ort.LIZ;
        } else {
            obj2 = null;
        }
        UtilityKotlinExtentionsKt.LIZLLL(value, obj2, new ALambdaS951S0100000_14((C0ORO) aObjectS71S0200000_14.l1, 23));
    }

    public static final void onChanged$9(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        C0NX9 c0nx9;
        Integer num;
        C0NXQ value = ((C598970NUm) aObjectS71S0200000_14.l0).d0().f7288m.getValue();
        if (value != null && (c0nx9 = value.LJI) != null && (num = c0nx9.LIZJ) != null && num.intValue() == 1) {
            ((ViewGroup) aObjectS71S0200000_14.l1).setVisibility(8);
        }
    }

    public static final void onChanged$0(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        String strRoomId;
        String strRoomId2;
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            int roomNoFilterNoticeShowCount = EComABUtils.getRoomNoFilterNoticeShowCount();
            ExplainCardWidgetController explainCardWidgetController = (ExplainCardWidgetController) aObjectS71S0200000_14.l0;
            if (explainCardWidgetController.LJIJ < roomNoFilterNoticeShowCount) {
                C0OV6 c0ov6 = explainCardWidgetController.LJII;
                ILiveRoomInfo iLiveRoomInfo = explainCardWidgetController.LIZIZ;
                final Map<String, ? extends Map<String, String>> mapInvoke = null;
                if (iLiveRoomInfo != null) {
                    strRoomId = iLiveRoomInfo.roomId();
                } else {
                    strRoomId = null;
                }
                C2344151Gig.LIZJ(c0ov6, strRoomId).LJJIIJ().LJJIIZ().LJJJJJ(str, true);
                ILiveRoomInfo iLiveRoomInfo2 = ((ExplainCardWidgetController) aObjectS71S0200000_14.l0).LIZIZ;
                if (iLiveRoomInfo2 != null) {
                    strRoomId2 = iLiveRoomInfo2.roomId();
                } else {
                    strRoomId2 = null;
                }
                Function0<? extends Map<String, ? extends Map<String, String>>> function0 = ((ExplainCardViewModel) aObjectS71S0200000_14.l1).i;
                if (function0 != null) {
                    mapInvoke = function0.invoke();
                }
                C0OV6 roomContextController = ((ExplainCardViewModel) aObjectS71S0200000_14.l1).g;
                Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
                final C0OV6 c0ov6LIZJ = C2344151Gig.LIZJ(roomContextController, strRoomId2);
                C0OM5.LIZ("ECNoFilterLiveNoticeShowEvent", new Runnable() { // from class: X.0OMK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(c0ov6LIZJ) { // from class: X.0OMJ
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(controller, "livesdk_nofilter_comment_show");
                                Intrinsics.checkNotNullParameter(controller, "controller");
                                LIZLLL("room_id", C622130OLo.LJIIJ(controller, "room_id"));
                                LIZLLL("anchor_id", C622130OLo.LJIIJ(controller, "anchor_id"));
                                LIZLLL("enter_from_merge", C622130OLo.LJIIJ(controller, "enter_from_merge"));
                                LIZLLL("enter_method", C622130OLo.LJIIJ(controller, "enter_method"));
                                LIZLLL("action_type", C622130OLo.LJIIJ(controller, "action_type"));
                            }
                        };
                        abstractC621950OKw.LJIIIZ(mapInvoke);
                        abstractC621950OKw.LJII();
                    }
                });
                ((ExplainCardWidgetController) aObjectS71S0200000_14.l0).LJIJ++;
            }
        }
    }

    public static final void onChanged$10(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        LoadStatus loadStatus = (LoadStatus) obj;
        if (loadStatus != null) {
            int i = C0NMA.LIZ[loadStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMH.LIZ);
                        ((View) aObjectS71S0200000_14.l0).setVisibility(0);
                        return;
                    }
                    return;
                }
                ((LazyStatusView) aObjectS71S0200000_14.l1).setVisibility(8);
                ((View) aObjectS71S0200000_14.l0).setVisibility(8);
                return;
            }
            ((View) aObjectS71S0200000_14.l0).setVisibility(0);
            ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMI.LIZ);
        }
    }

    public static final void onChanged$11(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        int i;
        LoadStatus loadStatus = (LoadStatus) obj;
        ((ViewGroup) aObjectS71S0200000_14.l0).setVisibility(0);
        if (loadStatus == null) {
            i = -1;
        } else {
            i = C0NMB.LIZ[loadStatus.ordinal()];
            if (i == 1) {
                ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMI.LIZ);
                return;
            }
        }
        if (i != 2) {
            if (i != 3) {
                ((ViewGroup) aObjectS71S0200000_14.l0).setVisibility(8);
                return;
            } else {
                ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMH.LIZ);
                return;
            }
        }
        ((ViewGroup) aObjectS71S0200000_14.l0).setVisibility(8);
    }

    public static final void onChanged$13(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        boolean z;
        String str;
        FollowStoreResponse followStoreResponse = (FollowStoreResponse) obj;
        if (followStoreResponse.isFirstFrame()) {
            C337470D4s.LJ(((ECHybridListEngine) aObjectS71S0200000_14.l0).getRecyclerView());
            HybridListDTO hybridList = followStoreResponse.getHybridList();
            if (hybridList != null) {
                ECHybridListEngine eCHybridListEngine = (ECHybridListEngine) aObjectS71S0200000_14.l0;
                HybridListDTO.Companion.getClass();
                ECHybridListVO eCHybridListVOLIZ = C0NJF.LIZ(hybridList);
                if (!followStoreResponse.getInitFetch() && !followStoreResponse.getRequestAfterCache()) {
                    z = false;
                } else {
                    z = true;
                }
                if (followStoreResponse.isCache()) {
                    str = "cache";
                } else {
                    str = "default";
                }
                eCHybridListEngine.setData(eCHybridListVOLIZ, z, str);
            }
            String noFollowFeedToast = followStoreResponse.getNoFollowFeedToast();
            if (!followStoreResponse.isCache() && C337620D5h.LIZJ(noFollowFeedToast)) {
                ECToast.INSTANCE.showToast(((BaseFollowStorePresenter) aObjectS71S0200000_14.l1).getQContext().context(), noFollowFeedToast, null);
                return;
            }
            return;
        }
        HybridListDTO hybridList2 = followStoreResponse.getHybridList();
        if (hybridList2 == null) {
            return;
        }
        ECHybridListEngine eCHybridListEngine2 = (ECHybridListEngine) aObjectS71S0200000_14.l0;
        HybridListDTO.Companion.getClass();
        eCHybridListEngine2.appendData(C0NJF.LIZ(hybridList2));
    }

    public static final void onChanged$15(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        int i;
        LoadStatus loadStatus = (LoadStatus) obj;
        ((ViewGroup) aObjectS71S0200000_14.l0).setVisibility(0);
        if (loadStatus == null) {
            i = -1;
        } else {
            i = C0NLX.LIZ[loadStatus.ordinal()];
            if (i == 1) {
                ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMI.LIZ);
                return;
            }
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    ((ViewGroup) aObjectS71S0200000_14.l0).setVisibility(8);
                    return;
                } else {
                    ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMG.LIZ);
                    return;
                }
            }
            ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMH.LIZ);
            return;
        }
        ((ViewGroup) aObjectS71S0200000_14.l0).setVisibility(8);
    }

    public static final void onChanged$16(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        LoadStatus loadStatus = LoadStatus.InitializeSuccess;
        if (obj == loadStatus) {
            RecyclerView recyclerView = (RecyclerView) aObjectS71S0200000_14.l0;
            final C598700NTl c598700NTl = (C598700NTl) aObjectS71S0200000_14.l1;
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0NTm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C598380NSf c598380NSf = c598700NTl.a;
                    if (c598380NSf == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c598380NSf = null;
                    }
                    if (!c598380NSf.i) {
                        c598700NTl.LLJJL();
                    }
                }
            }, 1000L);
        }
        if (obj == loadStatus || obj == LoadStatus.InitializeEmpty) {
            C598700NTl c598700NTl2 = (C598700NTl) aObjectS71S0200000_14.l1;
            if (!c598700NTl2.c) {
                C598380NSf c598380NSf = c598700NTl2.a;
                C598380NSf c598380NSf2 = null;
                if (c598380NSf == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c598380NSf = null;
                }
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(c598380NSf.Zk1().getEntranceInfo());
                C598380NSf c598380NSf3 = ((C598700NTl) aObjectS71S0200000_14.l1).a;
                if (c598380NSf3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    c598380NSf2 = c598380NSf3;
                }
                C0NU4.LJ("othershow", "shop", "search_ad", c598380NSf2.Yk1(), jSONObjectOrNull);
                ((C598700NTl) aObjectS71S0200000_14.l1).c = true;
            }
        }
    }

    public static final void onChanged$17(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        if ((obj == LoadStatus.InitializeEmpty || obj == LoadStatus.InitializeError) && !((MixFrameViewModel) ((ECTabKitMixFrameStatusPresenter) aObjectS71S0200000_14.l0).a.getValue()).q) {
            StatusView statusView = ((ECTabKitMixFrameStatusPresenter) aObjectS71S0200000_14.l0).b;
            if (statusView != null) {
                ExtensionsKt.visible(statusView);
            }
            StatusView statusView2 = ((ECTabKitMixFrameStatusPresenter) aObjectS71S0200000_14.l0).b;
            if (statusView2 != null) {
                statusView2.showError();
            }
            ExtensionsKt.gone((ECHybridListContainer) aObjectS71S0200000_14.l1);
            return;
        }
        if (obj != LoadStatus.InitializeSuccess) {
            return;
        }
        StatusView statusView3 = ((ECTabKitMixFrameStatusPresenter) aObjectS71S0200000_14.l0).b;
        if (statusView3 != null) {
            ExtensionsKt.gone(statusView3);
        }
        ExtensionsKt.visible((ECHybridListContainer) aObjectS71S0200000_14.l1);
    }

    public static final void onChanged$18(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        ECTabKitMixFrameResponse eCTabKitMixFrameResponse = (ECTabKitMixFrameResponse) obj;
        if (((ECTabKitMixEnginePresenter) aObjectS71S0200000_14.l0).LLJLIL().g) {
            HybridListDTO hybridList = eCTabKitMixFrameResponse.getHybridList();
            if (hybridList != null) {
                ECHybridListEngine eCHybridListEngine = (ECHybridListEngine) aObjectS71S0200000_14.l1;
                HybridListDTO.Companion.getClass();
                eCHybridListEngine.updateData(C0NJF.LIZ(hybridList));
            }
        } else {
            HybridListDTO hybridList2 = eCTabKitMixFrameResponse.getHybridList();
            if (hybridList2 != null) {
                ECHybridListEngine eCHybridListEngine2 = (ECHybridListEngine) aObjectS71S0200000_14.l1;
                HybridListDTO.Companion.getClass();
                eCHybridListEngine2.appendData(C0NJF.LIZ(hybridList2));
            }
        }
        ((ECTabKitMixEnginePresenter) aObjectS71S0200000_14.l0).LLJLIL().g = false;
    }

    public static final void onChanged$19(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        int i;
        String str;
        Boolean bool = (Boolean) obj;
        ImageView imageView = (ImageView) aObjectS71S0200000_14.l0;
        if (bool.booleanValue()) {
            i = R.drawable.__res_0x7f081b54;
        } else {
            i = R.drawable.__res_0x7f081b55;
        }
        imageView.setImageResource(i);
        ViewOnClickListenerC609690Noy viewOnClickListenerC609690Noy = (ViewOnClickListenerC609690Noy) aObjectS71S0200000_14.l1;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        ECWindowViewModel eCWindowViewModelLLJJL = viewOnClickListenerC609690Noy.LLJJL();
        Pair<String, String>[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from_merge", "store_page");
        pairArr[1] = TuplesKt.to("enter_method", "live_cell");
        if (zBooleanValue) {
            str = "off";
        } else {
            str = "on";
        }
        pairArr[2] = TuplesKt.to("status_to", str);
        eCWindowViewModelLLJJL.doEventAction("livesdk_open_audio", pairArr);
    }

    public static final void onChanged$26(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        C609660Nov c609660Nov = ((C0NP7) obj).LIZJ;
        if (c609660Nov != null && c609660Nov.LJI != null) {
            ECWindowDialogStyledBackgroundPresenter eCWindowDialogStyledBackgroundPresenter = (ECWindowDialogStyledBackgroundPresenter) aObjectS71S0200000_14.l0;
            Integer num = c609660Nov.LJII;
            if (num != null) {
                eCWindowDialogStyledBackgroundPresenter.getQuery().find(R.id.g3e).view().setBackgroundColor(ColorUtils.setAlphaComponent(num.intValue(), RangesKt___RangesKt.coerceIn((int) (RangesKt___RangesKt.coerceAtMost((eCWindowDialogStyledBackgroundPresenter.Z() + eCWindowDialogStyledBackgroundPresenter.o0().getHeight()) / RangesKt___RangesKt.coerceAtLeast(C612510NtW.LIZ * 0.5612789f, 0.1f), 1.0f) * 255), 0, 255)));
                return;
            }
            return;
        }
        C612510NtW.LIZLLL(((ECWindowDialogStyledBackgroundPresenter) aObjectS71S0200000_14.l0).getQuery().find(R.id.g3e).view(), new BitmapDrawable((Bitmap) aObjectS71S0200000_14.l1));
    }

    public static final void onChanged$27(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        int iIntValue;
        Integer numLastOrNull;
        C609660Nov c609660Nov = ((C0NP7) obj).LIZJ;
        if (c609660Nov != null && c609660Nov.LJI != null) {
            ECWindowDialogStyledBackgroundPresenter eCWindowDialogStyledBackgroundPresenter = (ECWindowDialogStyledBackgroundPresenter) aObjectS71S0200000_14.l0;
            Integer num = c609660Nov.LJII;
            if (num != null) {
                eCWindowDialogStyledBackgroundPresenter.getQuery().find(R.id.g3e).view().setBackgroundColor(num.intValue());
                return;
            }
            return;
        }
        ECWindowDialogStyledBackgroundPresenter eCWindowDialogStyledBackgroundPresenter2 = (ECWindowDialogStyledBackgroundPresenter) aObjectS71S0200000_14.l0;
        int[][] iArr = (int[][]) aObjectS71S0200000_14.l1;
        View view = eCWindowDialogStyledBackgroundPresenter2.getQuery().find(R.id.g3e).view();
        int[] iArr2 = (int[]) ArraysKt___ArraysKt.lastOrNull(iArr);
        if (iArr2 != null && (numLastOrNull = ArraysKt___ArraysKt.lastOrNull(iArr2)) != null) {
            iIntValue = numLastOrNull.intValue();
        } else {
            iIntValue = -1;
        }
        view.setBackgroundColor(iIntValue);
    }

    public static final void onChanged$12(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        int i;
        LoadStatus loadStatus = (LoadStatus) obj;
        ViewGroup viewGroup = ((C0NMQ) aObjectS71S0200000_14.l0).k;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusViewContainer");
            viewGroup = null;
        }
        viewGroup.setVisibility(0);
        if (loadStatus == null) {
            i = -1;
        } else {
            i = C0NLN.LIZ[loadStatus.ordinal()];
            if (i == 1) {
                Float f = ((C0NMQ) aObjectS71S0200000_14.l0).p;
                if (f != null) {
                    ((LazyStatusView) aObjectS71S0200000_14.l1).setY(f.floatValue());
                }
                ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMI.LIZ);
                return;
            }
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    ViewGroup viewGroup3 = ((C0NMQ) aObjectS71S0200000_14.l0).k;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusViewContainer");
                    } else {
                        viewGroup2 = viewGroup3;
                    }
                    viewGroup2.setVisibility(8);
                    return;
                }
                ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMG.LIZ);
                return;
            }
            ((LazyStatusView) aObjectS71S0200000_14.l1).LIZIZ(C0NMH.LIZ);
            return;
        }
        ViewGroup viewGroup4 = ((C0NMQ) aObjectS71S0200000_14.l0).k;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusViewContainer");
        } else {
            viewGroup2 = viewGroup4;
        }
        viewGroup2.setVisibility(8);
    }

    public static final void onChanged$21(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        ShopComponentResponseVO shopComponentResponseVO = (ShopComponentResponseVO) obj;
        C1G3B<?> c1g3bFl1 = ((ECWindowFloatLayerPresenter) aObjectS71S0200000_14.l0).a0().fl1();
        if (c1g3bFl1 != null) {
            c1g3bFl1.LIZJ(WindowLaunchTask.LJIIIIZZ);
        }
        List<C0NY8> components = shopComponentResponseVO.getComponents();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : components) {
            if (((C0NY8) obj2).LIZ() == 1) {
                arrayList.add(obj2);
            }
        }
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS71S0200000_14.l1;
        ECWindowFloatLayerPresenter eCWindowFloatLayerPresenter = (ECWindowFloatLayerPresenter) aObjectS71S0200000_14.l0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0NY8 c0ny8 = (C0NY8) it.next();
            booleanRef.element = true;
            eCWindowFloatLayerPresenter.k0(c0ny8, eCWindowFloatLayerPresenter.a0().cl1());
        }
        C1G3B<?> c1g3bFl12 = ((ECWindowFloatLayerPresenter) aObjectS71S0200000_14.l0).a0().fl1();
        if (c1g3bFl12 != null) {
            c1g3bFl12.LIZIZ(WindowLaunchTask.LJIIIIZZ, Unit.INSTANCE);
        }
        C0O0W.LIZ(((ECWindowFloatLayerPresenter) aObjectS71S0200000_14.l0).getQContext().context(), !((Ref.BooleanRef) aObjectS71S0200000_14.l1).element, ((ECWindowFloatLayerPresenter) aObjectS71S0200000_14.l0).X());
        List<C0NY8> components2 = shopComponentResponseVO.getComponents();
        if (!(components2 instanceof Collection) || !components2.isEmpty()) {
            Iterator<T> it2 = components2.iterator();
            while (it2.hasNext()) {
                if (((C0NY8) it2.next()).LIZ() == 1) {
                    return;
                }
            }
        }
        ((ECWindowFloatLayerPresenter) aObjectS71S0200000_14.l0).a0().c.setValue(Boolean.TRUE);
    }

    public static final void onChanged$28(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        WindowLoadStatus windowLoadStatus = WindowLoadStatus.InitializeSuccess;
        if (obj == windowLoadStatus) {
            RecyclerView recyclerView = (RecyclerView) aObjectS71S0200000_14.l0;
            final C598750NTq c598750NTq = (C598750NTq) aObjectS71S0200000_14.l1;
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0NTr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0NT8 c0nt8 = c598750NTq.a;
                    if (c0nt8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c0nt8 = null;
                    }
                    if (!c0nt8.i) {
                        c598750NTq.LLJJL();
                    }
                }
            }, 1000L);
        }
        if (obj == windowLoadStatus || obj == WindowLoadStatus.InitializeEmpty) {
            C598750NTq c598750NTq2 = (C598750NTq) aObjectS71S0200000_14.l1;
            if (!c598750NTq2.c) {
                C0NT8 c0nt8 = c598750NTq2.a;
                C0NT8 c0nt82 = null;
                if (c0nt8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c0nt8 = null;
                }
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(c0nt8.Yk1().getEntranceInfo());
                C0NT8 c0nt83 = ((C598750NTq) aObjectS71S0200000_14.l1).a;
                if (c0nt83 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    c0nt82 = c0nt83;
                }
                Pair[] pairArr = new Pair[6];
                String shopId = c0nt82.Yk1().getShopId();
                String str = "";
                if (shopId == null) {
                    shopId = "";
                }
                pairArr[0] = TuplesKt.to("shop_id", shopId);
                pairArr[1] = TuplesKt.to("category", "umeng");
                pairArr[2] = TuplesKt.to("room_id", c0nt82.Yk1().getRoomId());
                pairArr[3] = TuplesKt.to("anchor_id", c0nt82.Yk1().getAnchorId());
                String searchId = c0nt82.b.getSearchId();
                if (searchId != null) {
                    str = searchId;
                }
                pairArr[4] = TuplesKt.to("search_id", str);
                pairArr[5] = TuplesKt.to("search_keyword", c0nt82.Yk1().getSearchKeyword());
                C0DTW.LJ("othershow", "shop", "search_ad", MapsKt__MapsKt.mutableMapOf(pairArr), jSONObjectOrNull);
                ((C598750NTq) aObjectS71S0200000_14.l1).c = true;
            }
        }
    }

    public static final void onChanged$3(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        ECUIPromotion value;
        ILiveRoomInfo iLiveRoomInfo;
        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl1;
        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl12;
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion eCUIPromotion = (ECUIPromotion) obj;
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            eCLocalService.injectUIInfo(((ExplainCardPresenter) aObjectS71S0200000_14.l0).getQuery().view(), eCUIPromotion);
        }
        if (eCUIPromotion == null) {
            ExplainCardPresenter explainCardPresenter = (ExplainCardPresenter) aObjectS71S0200000_14.l0;
            UtilityKotlinExtentionsKt.LIZLLL(explainCardPresenter.c, explainCardPresenter.d, new ALambdaS951S0100000_14(explainCardPresenter, 25));
            explainCardPresenter.c = null;
            C2214481Bf1.LIZ.getClass();
            C2214481Bf1.LIZ("Live").LJIIIIZZ("explain_card", "explain_card");
            explainCardPresenter.getQContext().getUiManager().setVisibility(ExplainCardUIModule.class, 8);
            ((ExplainCardPresenter) aObjectS71S0200000_14.l0).d = null;
            return;
        }
        ExplainCardPresenter explainCardPresenter2 = (ExplainCardPresenter) aObjectS71S0200000_14.l0;
        ExplainCardViewModel explainCardViewModel = explainCardPresenter2.b;
        if (explainCardViewModel != null && (qLiveData = explainCardViewModel.j) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        ExplainCardViewModel explainCardViewModel2 = explainCardPresenter2.b;
        if (explainCardViewModel2 != null) {
            iLiveRoomInfo = explainCardViewModel2.d;
        } else {
            iLiveRoomInfo = null;
        }
        UtilityKotlinExtentionsKt.LJ(explainCardViewModel, value, iLiveRoomInfo, new ALambdaS1001S0100000_14(explainCardPresenter2, 0));
        eCUIPromotion.setPopCard(true);
        eCUIPromotion.setExplainType(2);
        if (((ExplainCardViewModel) aObjectS71S0200000_14.l1).gl1()) {
            if (((ExplainCardViewModel) aObjectS71S0200000_14.l1).g.LJIL()) {
                C2346411GmK c2346411GmKLJIILLIIL = ((ExplainCardViewModel) aObjectS71S0200000_14.l1).g.LJIILLIIL();
                if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyHl12 = c2346411GmKLJIILLIIL.hl1()) != null) {
                    interfaceC1162704ZyHl12.setValue(eCUIPromotion);
                }
            } else {
                C2346411GmK c2346411GmKLJIILLIIL2 = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                if (c2346411GmKLJIILLIIL2 != null && (interfaceC1162704ZyHl1 = c2346411GmKLJIILLIIL2.hl1()) != null) {
                    interfaceC1162704ZyHl1.setValue(eCUIPromotion);
                }
            }
        }
        ((ExplainCardPresenter) aObjectS71S0200000_14.l0).d = eCUIPromotion;
    }

    public static final void onChanged$6(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        if (((C623620ORh) obj).LIZIZ == 2) {
            View view = ((C0OR0) aObjectS71S0200000_14.l0).getQuery().find(R.id.gpm).view();
            ExplainCardViewModel explainCardViewModel = (ExplainCardViewModel) aObjectS71S0200000_14.l1;
            C0OR0 c0or0 = (C0OR0) aObjectS71S0200000_14.l0;
            GenericDraweeView genericDraweeView = (GenericDraweeView) view;
            ECUIPromotion value = explainCardViewModel.j.getValue();
            if (value != null) {
                ImageHelper.LJ(genericDraweeView, value.getImageUrl(), new C1886380z4z("ec_live", "goods_card_view"), null, null, 120);
                if (value.getStatus() != 1 && value.getStatus() != 7000 && value.getStatus() != 8000 && value.getStatus() != 9000) {
                    c0or0.getQuery().find(R.id._3_y_res_0x7f0ac42d).visible();
                } else {
                    c0or0.getQuery().find(R.id._3_y_res_0x7f0ac42d).gone();
                }
            }
            View view2 = ((C0OR0) aObjectS71S0200000_14.l0).getView();
            final C0OR0 c0or02 = (C0OR0) aObjectS71S0200000_14.l0;
            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0OQz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    getQuery().visible();
                    View view3 = getQuery().find(R.id.i7i).view();
                    final C0OR0 c0or03 = c0or02;
                    view3.setAlpha(0.0f);
                    view3.animate().alpha(1.0f).setDuration(300L).setInterpolator(new FastOutSlowInInterpolator()).withEndAction(new Runnable() { // from class: X.0OR1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            getQuery().view().setBackgroundColor(-1);
                        }
                    }).start();
                    View view4 = getQuery().find(R.id.oho).view();
                    view4.setAlpha(0.0f);
                    view4.animate().alpha(1.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(300L).start();
                }
            }, 300L);
            return;
        }
        ((C0OR0) aObjectS71S0200000_14.l0).getQuery().view().setBackgroundColor(0);
        ((C0OR0) aObjectS71S0200000_14.l0).getQuery().invisible();
    }

    public static final void onChanged$8(AObjectS71S0200000_14 aObjectS71S0200000_14, Object obj) {
        ECUrlModel headerBackgroundImg;
        ECUrlModel headerBackgroundImg2;
        C0NXQ c0nxq = (C0NXQ) obj;
        if (c0nxq != null) {
            if (c0nxq.LIZIZ()) {
                View viewLIZ = C0NMO.LIZ(((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).getQuery().find(R.id.g8p));
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(0);
                }
                final SimpleDraweeView simpleDraweeView = (SimpleDraweeView) ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).r.getValue();
                View view = null;
                if (simpleDraweeView != null) {
                    ECShopBackgroundPresenterBrand eCShopBackgroundPresenterBrand = (ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0;
                    ECShopBrandHeaderStyleDto eCShopBrandHeaderStyleDto = c0nxq.LJIIJ;
                    if (eCShopBrandHeaderStyleDto != null) {
                        headerBackgroundImg2 = eCShopBrandHeaderStyleDto.getHeaderBackgroundImg();
                    } else {
                        headerBackgroundImg2 = null;
                    }
                    ImageHelper.LIZIZ(simpleDraweeView, headerBackgroundImg2, eCShopBackgroundPresenterBrand.d0().nl1(), null, null, null, new BaseControllerListener<ImageInfo>() { // from class: X.0Dc0
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj2, Animatable animatable) {
                            if (((ImageInfo) obj2) != null) {
                                SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                                simpleDraweeView2.setAspectRatio(r5.getWidth() / r5.getHeight());
                                simpleDraweeView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_START);
                            }
                        }
                    });
                    simpleDraweeView.setVisibility(0);
                }
                ECShopBackgroundPresenterBrand.M0(0.0f, (View) ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).s.getValue());
                ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).d0().y1.LIZIZ(((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).i0(), new AObjectS152S0100000_14((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0, 112), false);
                if (((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).d0().i) {
                    View viewLIZ2 = C0NMO.LIZ(((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).getQuery().find(R.id.g8p));
                    if (viewLIZ2 != null) {
                        viewLIZ2.setBackgroundColor(0);
                    }
                    ECShopBackgroundPresenterBrand eCShopBackgroundPresenterBrand2 = (ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS71S0200000_14.l1, R.id.g_b_res_0x7f0a3300);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    eCShopBackgroundPresenterBrand2.u = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    ECShopBackgroundPresenterBrand eCShopBackgroundPresenterBrand3 = (ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS71S0200000_14.l1, R.id.g_d_res_0x7f0a3302);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    eCShopBackgroundPresenterBrand3.v = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    ECShopBackgroundPresenterBrand eCShopBackgroundPresenterBrand4 = (ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS71S0200000_14.l1, R.id.g_c_res_0x7f0a3301);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    eCShopBackgroundPresenterBrand4.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS71S0200000_14.l1, R.id.g83).setPadding(0, 0, 0, 0);
                    SimpleDraweeView simpleDraweeView2 = ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).u;
                    if (simpleDraweeView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topBarBackgroundView");
                        simpleDraweeView2 = null;
                    }
                    ECShopBrandHeaderStyleDto eCShopBrandHeaderStyleDto2 = c0nxq.LJIIJ;
                    if (eCShopBrandHeaderStyleDto2 != null) {
                        headerBackgroundImg = eCShopBrandHeaderStyleDto2.getHeaderBackgroundImg();
                    } else {
                        headerBackgroundImg = null;
                    }
                    C1886380z4z c1886380z4zNl1 = ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).d0().nl1();
                    final ECShopBackgroundPresenterBrand eCShopBackgroundPresenterBrand5 = (ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0;
                    ImageHelper.LIZIZ(simpleDraweeView2, headerBackgroundImg, c1886380z4zNl1, null, null, null, new BaseControllerListener<ImageInfo>() { // from class: X.0NdI
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj2, Animatable animatable) {
                            if (((ImageInfo) obj2) != null) {
                                ECShopBackgroundPresenterBrand eCShopBackgroundPresenterBrand6 = eCShopBackgroundPresenterBrand5;
                                SimpleDraweeView simpleDraweeView3 = eCShopBackgroundPresenterBrand6.u;
                                SimpleDraweeView simpleDraweeView4 = null;
                                if (simpleDraweeView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("topBarBackgroundView");
                                    simpleDraweeView3 = null;
                                }
                                simpleDraweeView3.setAspectRatio(r8.getWidth() / r8.getHeight());
                                SimpleDraweeView simpleDraweeView5 = eCShopBackgroundPresenterBrand6.u;
                                if (simpleDraweeView5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("topBarBackgroundView");
                                } else {
                                    simpleDraweeView4 = simpleDraweeView5;
                                }
                                simpleDraweeView4.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_START);
                            }
                        }
                    });
                    ViewGroup viewGroup = ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).v;
                    if (viewGroup == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topBarBackgroundViewWrapper");
                        viewGroup = null;
                    }
                    ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).getClass();
                    C0DU9.LIZLLL(viewGroup, ScreenUtils.getStatusBarHeight() + C357840Dtj.LIZIZ(44));
                    viewGroup.setVisibility(0);
                    View view2 = (View) ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).r.getValue();
                    if (view2 != null) {
                        ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).getClass();
                        C333070Cus.LIZLLL(view2, 0, -(ScreenUtils.getStatusBarHeight() + C357840Dtj.LIZIZ(44)), 0, 0);
                    }
                    View view3 = (View) ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).s.getValue();
                    if (view3 != null) {
                        ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).getClass();
                        C333070Cus.LIZLLL(view3, 0, -(ScreenUtils.getStatusBarHeight() + C357840Dtj.LIZIZ(44)), 0, 0);
                    }
                    View view4 = (View) ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).f7225t.getValue();
                    if (view4 != null) {
                        C337470D4s.LJI(view4, true, 20.0f, 20.0f, 0.0f, 0.0f);
                    }
                    SharedUtils.Companion companion = SharedUtils.Companion;
                    float screen_height = companion.getSCREEN_HEIGHT() - companion.getPREFERRED_DIALOG_HEIGHT();
                    View view5 = (View) ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).f7225t.getValue();
                    if (view5 != null) {
                        view5.setY(screen_height);
                    }
                    ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).d0().x1.LIZIZ(((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).i0(), new AObjectS14S0100001_14((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0, screen_height, 3), false);
                    View view6 = ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).w;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topbarBackgroundMask");
                    } else {
                        view = view6;
                    }
                    ECShopBackgroundPresenterBrand.M0(0.0f, view);
                    ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).d0().C1.LIZIZ(((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).i0(), new AObjectS152S0100000_14((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0, 137), false);
                    ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).d0().y1.LIZIZ(((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).i0(), new AObjectS152S0100000_14((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0, 139), false);
                    return;
                }
                return;
            }
            View viewLIZ3 = C0NMO.LIZ(((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).getQuery().find(R.id.g8p));
            if (viewLIZ3 != null) {
                viewLIZ3.setVisibility(8);
            }
            ImageView imageView = (ImageView) ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).r.getValue();
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            View view7 = (View) ((ECShopBackgroundPresenterBrand) aObjectS71S0200000_14.l0).s.getValue();
            if (view7 == null) {
                return;
            }
            view7.setVisibility(8);
        }
    }

    public AObjectS71S0200000_14(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS71S0200000_14(com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r2, X.C0ORO r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 4 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS71S0200000_14.<init>(com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel, X.0ORO, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS71S0200000_14(com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r2, com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AboveCardPresenter r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 1 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS71S0200000_14.<init>(com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel, com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AboveCardPresenter, int):void");
    }
}
