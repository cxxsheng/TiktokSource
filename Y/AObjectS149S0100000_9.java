package Y;

import X.AbstractActivityC706820RhF;
import X.AbstractC1306010jyu;
import X.C05M4;
import X.C0G12;
import X.C0G13;
import X.C0G5P;
import X.C0G6S;
import X.C0G6T;
import X.C0G7B;
import X.C0GRS;
import X.C0GRT;
import X.C0GRV;
import X.C0GRW;
import X.C0GRX;
import X.C0WQY;
import X.C1403605Up;
import X.C1827010xXE;
import X.C2248501Csn;
import X.C408290Fsu;
import X.C408300Fsv;
import X.C408350Ft0;
import X.C408760Ftf;
import X.C414340G6j;
import X.C414380G6n;
import X.C414390G6o;
import X.C414410G6q;
import X.C414760G7z;
import X.C419720GRb;
import X.C419730GRc;
import X.C429210GlY;
import X.C679090Qdc;
import X.C722000SDr;
import X.C739940StZ;
import X.C768660Tyn;
import X.InterfaceC741680SwN;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.bytedance.dux.indicator.DuxBaseIndicator;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchPhotoAlbumProgressBarPresenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBar;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PrivateUrlModel;
import com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper;
import com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper$launchCountDown$1;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationMultiLoraChooseActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.multilora.MultiLoraBannerViewHolder;
import com.ss.android.ugc.aweme.shortvideo.api.PublishPermissionApi;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.exclude.ExcludeListViewModel;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeActivity;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeListFragment;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeSearchFragment;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.SearchHeadListView;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.generic.search.SearchGenericEffectViewModel;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailItemFragment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAILivePhotoConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricEffectViewModel;
import com.ss.android.ugc.tools.view.widget.CircularProgressView;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.effectplatform.model.net.EffectNameModel;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsModel;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public class AObjectS149S0100000_9 implements Observer {
    public final int $t;
    public Object l0;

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
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
        }
    }

    public static final void onChanged$3(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ((Observer) aObjectS149S0100000_9.l0).onChanged(obj);
    }

    public static final void onChanged$39(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ((C0G7B) aObjectS149S0100000_9.l0).LIZ();
    }

    public static final void onChanged$4(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ((Function0) aObjectS149S0100000_9.l0).invoke();
    }

    public AObjectS149S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        if (obj != null) {
            ((Function1) aObjectS149S0100000_9.l0).invoke(obj);
        }
    }

    public static final void onChanged$9(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        C0GRS c0grs = (C0GRS) obj;
        AICreationMultiLoraChooseActivity aICreationMultiLoraChooseActivity = (AICreationMultiLoraChooseActivity) aObjectS149S0100000_9.l0;
        Intrinsics.checkNotNull(c0grs);
        aICreationMultiLoraChooseActivity.X3(c0grs);
    }

    public static final void onChanged$15(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ((SearchHeadListView) ((ExcludeActivity) aObjectS149S0100000_9.l0)._$_findCachedViewById(R.id.w98)).LIZ();
    }

    public static final void onChanged$25(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        NewMvItem newMvItem = ((MvDetailItemFragment) aObjectS149S0100000_9.l0).c;
        if (newMvItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            newMvItem = null;
        }
        if (Intrinsics.areEqual(newMvItem, obj)) {
            MvDetailItemFragment mvDetailItemFragment = (MvDetailItemFragment) aObjectS149S0100000_9.l0;
            mvDetailItemFragment.D = false;
            mvDetailItemFragment.wV();
        }
    }

    public static final void onChanged$31(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        Float f = (Float) obj;
        CircularProgressView circularProgressView = ((InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0).f13554t;
        if (circularProgressView != null) {
            Intrinsics.checkNotNull(f);
            circularProgressView.setProgress(f.floatValue());
        }
    }

    public static final void onChanged$32(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ((C768660Tyn) aObjectS149S0100000_9.l0).LIZJ(!((Boolean) obj).booleanValue() ? 1 : 0, true);
    }

    public static final void onChanged$33(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        Boolean bool = (Boolean) obj;
        C768660Tyn c768660Tyn = (C768660Tyn) aObjectS149S0100000_9.l0;
        Intrinsics.checkNotNull(bool);
        bool.booleanValue();
        c768660Tyn.getClass();
        ((C768660Tyn) aObjectS149S0100000_9.l0).LJIILLIIL(true);
    }

    public static final void onChanged$36(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ((C722000SDr) aObjectS149S0100000_9.l0).LIZJ(!((Boolean) obj).booleanValue() ? 1 : 0, true);
    }

    public static final void onChanged$6(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null && liveDataWrapper.LIZIZ == LiveDataWrapper.STATUS.SUCCESS) {
            ((Function1) aObjectS149S0100000_9.l0).invoke(liveDataWrapper.LIZ);
        }
    }

    public static final void onChanged$1(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        C408290Fsu c408290Fsu = (C408290Fsu) obj;
        Integer numLIZ = c408290Fsu.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0 && !Intrinsics.areEqual(c408290Fsu.LIZJ(), Boolean.TRUE)) {
            final GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (GoodsDetailBizContainerFragment) aObjectS149S0100000_9.l0;
            goodsDetailBizContainerFragment.G2.postDelayed(new Runnable() { // from class: X.0pKX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZ;
                    InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
                    Context context = goodsDetailBizContainerFragment.getContext();
                    List<String> list = C028M.LIZ;
                    C16PI c16pi = C16PK.LIZ;
                    if (c16pi == null || (strLIZ = c16pi.LIZ()) == null) {
                        strLIZ = C16PK.LJFF;
                    }
                    String str = goodsDetailBizContainerFragment.eW().z.get("dito_trace_session_id");
                    if (str == null) {
                        str = "";
                    }
                    interfaceC1507250pDULJJJJI.openSchema(context, C028M.LIZ(strLIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", str))));
                }
            }, 500L);
        }
    }

    public static final void onChanged$12(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ((ExcludeActivity) aObjectS149S0100000_9.l0).W3();
        ((SearchHeadListView) ((ExcludeActivity) aObjectS149S0100000_9.l0)._$_findCachedViewById(R.id.w98)).j.setText("");
        ((SearchHeadListView) ((ExcludeActivity) aObjectS149S0100000_9.l0)._$_findCachedViewById(R.id.w98)).LIZ();
    }

    public static final void onChanged$2(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        boolean z;
        C408760Ftf c408760Ftf = (C408760Ftf) obj;
        int i = c408760Ftf.LIZ;
        float f = c408760Ftf.LIZJ;
        long j = c408760Ftf.LIZLLL;
        boolean z2 = c408760Ftf.LJ;
        SearchPhotoAlbumProgressBarPresenter searchPhotoAlbumProgressBarPresenter = (SearchPhotoAlbumProgressBarPresenter) aObjectS149S0100000_9.l0;
        SearchProgressBar searchProgressBar = searchPhotoAlbumProgressBarPresenter.k;
        if (searchProgressBar != null) {
            float f2 = f / 100;
            if (!z2 && !searchPhotoAlbumProgressBarPresenter.c0()) {
                z = true;
            } else {
                z = false;
            }
            searchProgressBar.LIZIZ(i, f2, j, z);
        }
    }

    public static final void onChanged$23(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        List list = (List) obj;
        ((AbstractC1306010jyu) aObjectS149S0100000_9.l0).getClass();
        if (list != null) {
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((Aweme) obj2).appendMobParam("inner_rank", String.valueOf(i2));
                i = i2;
            }
        }
    }

    public static final void onChanged$29(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        InfiniAILivePhotoConfig infiniAILivePhotoConfig = (InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0;
        View view = infiniAILivePhotoConfig.s;
        if (view != null) {
            infiniAILivePhotoConfig.LJJJJJL(view);
        }
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(((InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0).LJJJJIZL());
        if (aigcLivePhotoInfoLJJIIJ != null && aigcLivePhotoInfoLJJIIJ.getMode() == -1) {
            InfiniAILivePhotoConfig infiniAILivePhotoConfig2 = (InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0;
            infiniAILivePhotoConfig2.u = false;
            CircularProgressView circularProgressView = infiniAILivePhotoConfig2.f13554t;
            if (circularProgressView != null) {
                circularProgressView.setVisibility(8);
            }
        }
        ((InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0).LJIILLIIL(false);
    }

    public static final void onChanged$34(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        C408300Fsv c408300Fsv = (C408300Fsv) obj;
        Integer numLIZ = c408300Fsv.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0 && !Intrinsics.areEqual(c408300Fsv.LIZJ(), Boolean.TRUE)) {
            final com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment) aObjectS149S0100000_9.l0;
            goodsDetailBizContainerFragment.C2.postDelayed(new Runnable() { // from class: X.0oko
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZ;
                    Context context = goodsDetailBizContainerFragment.getContext();
                    List<String> list = C028L.LIZ;
                    String[] strArr = C16PJ.LIZ;
                    C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                    if (c16pi == null || (strLIZ = c16pi.LIZ()) == null) {
                        strLIZ = C16PJ.LJFF;
                    }
                    String str = goodsDetailBizContainerFragment.cW().y.get("dito_trace_session_id");
                    if (str == null) {
                        str = "";
                    }
                    SmartRouter.buildRoute(context, C028L.LIZ(strLIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", str)), null, 12)).open();
                }
            }, 500L);
        }
    }

    public static final void onChanged$35(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        List list;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        if (status != null && C414340G6j.LIZ[status.ordinal()] == 1 && (list = (List) liveDataWrapper.LIZ) != null) {
            LyricEffectViewModel lyricEffectViewModel = null;
            if (!list.isEmpty()) {
                LyricEffectViewModel lyricEffectViewModel2 = ((C739940StZ) aObjectS149S0100000_9.l0).l;
                if (lyricEffectViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                } else {
                    lyricEffectViewModel = lyricEffectViewModel2;
                }
                lyricEffectViewModel.bl1().start(CollectionsKt__CollectionsKt.emptyList());
            }
        }
    }

    public static final void onChanged$37(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            View viewRequireViewById = ((EditRootScene) aObjectS149S0100000_9.l0).requireViewById(R.id.ojy);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
            ViewGroup.LayoutParams layoutParams = viewRequireViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewRequireViewById, marginLayoutParams);
        }
    }

    public static final void onChanged$5(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        if (((TabInfo) obj).LIZ == 0) {
            SearchAdPopHelper searchAdPopHelper = (SearchAdPopHelper) aObjectS149S0100000_9.l0;
            if (searchAdPopHelper.j > 0) {
                searchAdPopHelper.i = false;
                BuildersKt__Builders_commonKt.launch$default(searchAdPopHelper, null, null, new SearchAdPopHelper$launchCountDown$1(searchAdPopHelper, null), 3, null);
                return;
            }
        }
        SearchAdPopHelper searchAdPopHelper2 = (SearchAdPopHelper) aObjectS149S0100000_9.l0;
        searchAdPopHelper2.i = true;
        JobKt__JobKt.cancelChildren$default((Job) searchAdPopHelper2.h, (CancellationException) null, 1, (Object) null);
    }

    public static final void onChanged$7(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ArrayList<C0GRV> newData = (ArrayList) obj;
        AICreationMultiLoraChooseActivity aICreationMultiLoraChooseActivity = (AICreationMultiLoraChooseActivity) aObjectS149S0100000_9.l0;
        Intrinsics.checkNotNull(newData);
        C419720GRb c419720GRb = aICreationMultiLoraChooseActivity.c;
        if (c419720GRb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myModelAdapter");
            c419720GRb = null;
        }
        c419720GRb.getClass();
        Intrinsics.checkNotNullParameter(newData, "newData");
        c419720GRb.b = newData;
        c419720GRb.notifyDataSetChanged();
    }

    public static final void onChanged$11(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        C0GRT c0grt = (C0GRT) obj;
        AICreationMultiLoraChooseActivity aICreationMultiLoraChooseActivity = (AICreationMultiLoraChooseActivity) aObjectS149S0100000_9.l0;
        Intrinsics.checkNotNull(c0grt);
        C419720GRb c419720GRb = aICreationMultiLoraChooseActivity.c;
        C419720GRb c419720GRb2 = null;
        if (c419720GRb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myModelAdapter");
            c419720GRb = null;
        }
        if (c419720GRb.c && c0grt.LIZ && c0grt.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aICreationMultiLoraChooseActivity.getString(R.string.__res_0x7f115e9a));
            sb.append(c0grt.LIZIZ);
            sb.append(aICreationMultiLoraChooseActivity.getString(R.string.__res_0x7f115e99));
            CreativeStyleToastFactory.LIZLLL(aICreationMultiLoraChooseActivity, StringBuilderCache.release(sb), CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
        boolean z = c0grt.LIZ;
        C419720GRb c419720GRb3 = aICreationMultiLoraChooseActivity.c;
        if (c419720GRb3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myModelAdapter");
            c419720GRb3 = null;
        }
        if (z != c419720GRb3.c) {
            C419720GRb c419720GRb4 = aICreationMultiLoraChooseActivity.c;
            if (c419720GRb4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("myModelAdapter");
                c419720GRb4 = null;
            }
            c419720GRb4.c = c0grt.LIZ;
            C419720GRb c419720GRb5 = aICreationMultiLoraChooseActivity.c;
            if (c419720GRb5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("myModelAdapter");
                c419720GRb5 = null;
            }
            C419720GRb c419720GRb6 = aICreationMultiLoraChooseActivity.c;
            if (c419720GRb6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("myModelAdapter");
            } else {
                c419720GRb2 = c419720GRb6;
            }
            c419720GRb5.notifyItemRangeChanged(0, c419720GRb2.getItemCount());
        }
    }

    public static final void onChanged$13(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        final List listReversed;
        List list = (List) obj;
        final SearchHeadListView searchHeadListView = (SearchHeadListView) ((ExcludeActivity) aObjectS149S0100000_9.l0)._$_findCachedViewById(R.id.w98);
        if (list != null) {
            listReversed = CollectionsKt___CollectionsKt.reversed(list);
        } else {
            listReversed = null;
        }
        searchHeadListView.getClass();
        if (listReversed != null && !listReversed.isEmpty()) {
            searchHeadListView.i.setVisibility(8);
        } else {
            searchHeadListView.i.setVisibility(0);
            searchHeadListView.LIZ();
        }
        final List<User> list2 = searchHeadListView.f;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list2, listReversed) { // from class: X.08j2
            public final List<User> a;
            public final List<User> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                List<User> list3 = this.b;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                List<User> list3 = this.a;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = list2;
                this.b = listReversed;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                User user;
                List<User> list3 = this.a;
                User user2 = null;
                if (list3 != null) {
                    user = list3.get(i);
                } else {
                    user = null;
                }
                List<User> list4 = this.b;
                if (list4 != null) {
                    user2 = list4.get(i2);
                }
                return Intrinsics.areEqual(user, user2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                String uid;
                User user;
                User user2;
                List<User> list3 = this.a;
                String uid2 = null;
                if (list3 != null && (user2 = list3.get(i)) != null) {
                    uid = user2.getUid();
                } else {
                    uid = null;
                }
                List<User> list4 = this.b;
                if (list4 != null && (user = list4.get(i2)) != null) {
                    uid2 = user.getUid();
                }
                return Intrinsics.areEqual(uid, uid2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(new ListUpdateCallback() { // from class: X.0Gec
            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                searchHeadListView.l.notifyItemMoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                searchHeadListView.l.notifyItemRangeInserted(i, i2);
                final SearchHeadListView searchHeadListView2 = searchHeadListView;
                TimonTransmit.android_view_View_post(searchHeadListView2.j, new Runnable() { // from class: X.0Gee
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        searchHeadListView2.j.requestFocus();
                    }
                });
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                searchHeadListView.l.notifyItemRangeRemoved(i, i2);
                if (i == searchHeadListView.l.getItemCount() - 1 && searchHeadListView.l.getItemCount() >= 2) {
                    C13383055m c13383055m = searchHeadListView.l;
                    c13383055m.notifyItemChanged(c13383055m.getItemCount() - 2);
                }
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj2) {
                searchHeadListView.l.notifyItemRangeChanged(i, i2, obj2);
            }
        });
        searchHeadListView.h.scrollToPosition(0);
        ((ArrayList) searchHeadListView.f).clear();
        List<User> list3 = searchHeadListView.f;
        if (listReversed != null) {
            ((ArrayList) list3).addAll(listReversed);
        }
    }

    public static final void onChanged$18(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ExcludeSearchFragment excludeSearchFragment = (ExcludeSearchFragment) aObjectS149S0100000_9.l0;
        excludeSearchFragment.g = (String) obj;
        excludeSearchFragment.uV().resetLoadMoreState();
        ((RecyclerView) ((ExcludeSearchFragment) aObjectS149S0100000_9.l0)._$_findCachedViewById(R.id.wp4)).scrollToPosition(0);
        if (QmiHandler.hasMessages2(((ExcludeSearchFragment) aObjectS149S0100000_9.l0).f, 0)) {
            QmiHandler.removeMessages2(((ExcludeSearchFragment) aObjectS149S0100000_9.l0).f, 0);
        }
        ((ExcludeSearchFragment) aObjectS149S0100000_9.l0).f.sendEmptyMessageDelayed(0, 300L);
    }

    public static final void onChanged$24(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ProviderEffectModel providerEffectModel;
        if ((obj instanceof ProviderEffectModel) && (providerEffectModel = (ProviderEffectModel) obj) != null) {
            EditStickerPanelScene editStickerPanelScene = (EditStickerPanelScene) aObjectS149S0100000_9.l0;
            String strOptString = new JSONObject(providerEffectModel.getExtra()).optString("log_pb");
            if (strOptString == null) {
                strOptString = "";
            }
            editStickerPanelScene.i = strOptString;
            Iterator<T> it = providerEffectModel.getStickerList().iterator();
            while (it.hasNext()) {
                editStickerPanelScene.j.put(((ProviderEffect) it.next()).getId(), editStickerPanelScene.i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$27(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        String str;
        HashMap<String, CKGenericTemplateRecommendList> data_map;
        CKGenericTemplateRecommendList cKGenericTemplateRecommendList;
        List<CKGenericTemplateModel> template;
        Pair pair = (Pair) obj;
        GenericTemplateFetcherRequest genericTemplateFetcherRequest = (GenericTemplateFetcherRequest) pair.getFirst();
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) pair.getSecond();
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        int size = 0;
        if (status == LiveDataWrapper.STATUS.SUCCESS) {
            if (genericTemplateFetcherRequest.getFetchDefaultEffect()) {
                str = "effect";
            } else {
                str = ((InfiniSlideSlipBottomStickerComponent) aObjectS149S0100000_9.l0).y4;
            }
            InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aObjectS149S0100000_9.l0;
            CKGenericTemplateRecommendData cKGenericTemplateRecommendData = (CKGenericTemplateRecommendData) liveDataWrapper.LIZ;
            if (cKGenericTemplateRecommendData != null && (data_map = cKGenericTemplateRecommendData.getData_map()) != null && (cKGenericTemplateRecommendList = data_map.get(str)) != null && (template = cKGenericTemplateRecommendList.getTemplate()) != null) {
                size = template.size();
            }
            InfiniSlideSlipBottomStickerComponent.N0(infiniSlideSlipBottomStickerComponent, genericTemplateFetcherRequest, true, size, (CKGenericTemplateRecommendData) liveDataWrapper.LIZ);
            return;
        }
        if (status != LiveDataWrapper.STATUS.ERROR) {
            return;
        }
        InfiniSlideSlipBottomStickerComponent.N0((InfiniSlideSlipBottomStickerComponent) aObjectS149S0100000_9.l0, genericTemplateFetcherRequest, false, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$28(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        Object value;
        HashMap<String, CKGenericTemplateRecommendList> data_map;
        CKGenericTemplateRecommendList cKGenericTemplateRecommendList;
        List<CKGenericTemplateModel> template;
        Pair pair = (Pair) obj;
        GenericTemplateFetcherRequest genericTemplateFetcherRequest = (GenericTemplateFetcherRequest) pair.getFirst();
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) pair.getSecond();
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        int size = 0;
        if (status == LiveDataWrapper.STATUS.SUCCESS) {
            if (genericTemplateFetcherRequest.getFetchDefaultEffect()) {
                value = "effect";
            } else {
                value = genericTemplateFetcherRequest.LJIIJ;
                if (value == null) {
                    value = ((InfiniSlideGenericTemplateComponent) aObjectS149S0100000_9.l0).p2.getValue();
                }
            }
            InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent = (InfiniSlideGenericTemplateComponent) aObjectS149S0100000_9.l0;
            CKGenericTemplateRecommendData cKGenericTemplateRecommendData = (CKGenericTemplateRecommendData) liveDataWrapper.LIZ;
            if (cKGenericTemplateRecommendData != null && (data_map = cKGenericTemplateRecommendData.getData_map()) != null && (cKGenericTemplateRecommendList = data_map.get(value)) != null && (template = cKGenericTemplateRecommendList.getTemplate()) != null) {
                size = template.size();
            }
            InfiniSlideGenericTemplateComponent.c1(infiniSlideGenericTemplateComponent, genericTemplateFetcherRequest, true, size, (CKGenericTemplateRecommendData) liveDataWrapper.LIZ);
            return;
        }
        if (status != LiveDataWrapper.STATUS.ERROR) {
            return;
        }
        InfiniSlideGenericTemplateComponent.c1((InfiniSlideGenericTemplateComponent) aObjectS149S0100000_9.l0, genericTemplateFetcherRequest, false, 0, null);
    }

    public static final void onChanged$30(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        C429210GlY c429210GlY = (C429210GlY) obj;
        if (!StudioCreateCameraSpecificationsRecord.LIZ() && ((InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0).LJJJJIZL().getEditorData().getPackData().size() > 1) {
            InterfaceC741680SwN interfaceC741680SwN = c429210GlY.LIZ;
            if (InfiniPackDataReviewerExtKt.LJJJJLL(interfaceC741680SwN.getData())) {
                ((InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0).LJIILLIIL(true);
                return;
            }
            if (interfaceC741680SwN.getData().getMode() == InfiniPackMode.SINGLE_IMAGE) {
                if (CreationReviewerExtKt.LLIFFJFJJ(((InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0).LJJJJIZL())) {
                    ((InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0).LIZJ(0, true);
                    return;
                } else {
                    ((InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0).LJIILLIIL(true);
                    return;
                }
            }
            ((InfiniAILivePhotoConfig) aObjectS149S0100000_9.l0).LJIILLIIL(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$40(Y.AObjectS149S0100000_9 r4, java.lang.Object r5) {
        /*
            if (r5 == 0) goto L13
            java.util.LinkedList r3 = com.ss.android.ugc.aweme.sticker.utils.ToolsStickerLocalCache.LIZIZ()
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L14
            java.lang.Object r0 = r4.l0
            X.0G7B r0 = (X.C0G7B) r0
            r0.LIZ()
        L13:
            return
        L14:
            java.lang.Object r0 = r4.l0
            X.0G7B r0 = (X.C0G7B) r0
            X.0G7D r0 = r0.LIZIZ
            r2 = 0
            if (r0 == 0) goto L37
            androidx.lifecycle.LiveData r1 = r0.WM()
            if (r1 == 0) goto L37
            java.lang.Object r0 = r1.getValue()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r1.getValue()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r2 = r0.LIZIZ
        L33:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r2 != r0) goto L42
        L37:
            java.lang.Object r0 = r4.l0
            X.0G7B r0 = (X.C0G7B) r0
            X.0G7D r0 = r0.LIZIZ
            if (r0 == 0) goto L42
            r0.vN(r3)
        L42:
            java.lang.Object r0 = r4.l0
            X.0G7B r0 = (X.C0G7B) r0
            r0.LIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS149S0100000_9.onChanged$40(Y.AObjectS149S0100000_9, java.lang.Object):void");
    }

    public static final void onChanged$10(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        C408350Ft0 c408350Ft0 = (C408350Ft0) obj;
        final AICreationMultiLoraChooseActivity aICreationMultiLoraChooseActivity = (AICreationMultiLoraChooseActivity) aObjectS149S0100000_9.l0;
        Intrinsics.checkNotNull(c408350Ft0);
        View viewFindViewById = aICreationMultiLoraChooseActivity.findViewById(R.id.aq2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final DuxBanner duxBanner = (DuxBanner) viewFindViewById;
        View viewFindViewById2 = aICreationMultiLoraChooseActivity.findViewById(R.id.bn8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        DuxBaseIndicator duxBaseIndicator = (DuxBaseIndicator) viewFindViewById2;
        duxBanner.registerViewHolder(new IBannerViewHolderFactory() { // from class: X.0GRj
            @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
            public final String getKey() {
                return "_multi_lora_item";
            }

            @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
            public final BannerViewHolder newInstance(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dbc, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new MultiLoraBannerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(duxBanner.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0GYe
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(duxBanner.getViewTreeObserver(), this);
                DuxBanner duxBanner2 = duxBanner;
                float height = duxBanner2.getHeight();
                AICreationMultiLoraChooseActivity aICreationMultiLoraChooseActivity2 = aICreationMultiLoraChooseActivity;
                C421580GYf.LIZIZ(duxBanner2, Math.min((int) (height / aICreationMultiLoraChooseActivity2.l), UIUtils.getScreenWidth(aICreationMultiLoraChooseActivity2.getBaseContext()) - (aICreationMultiLoraChooseActivity.k * 2)));
                duxBanner.LJIIL();
            }
        });
        ArrayList arrayList = new ArrayList();
        Iterator<ImageUrlStruct> it = c408350Ft0.LIZJ.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0GRX(it.next()));
        }
        duxBanner.setData(arrayList);
        duxBanner.initViewPager2();
        duxBaseIndicator.setViewPager2(duxBanner.getViewPager2(), arrayList.size());
        int i = c408350Ft0.LIZ;
        int i2 = c408350Ft0.LIZIZ;
        if (i > 0 && i2 > 0) {
            View viewFindViewById3 = aICreationMultiLoraChooseActivity.findViewById(R.id.ziu);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById3;
            StringBuilder sb = new StringBuilder();
            sb.append(aICreationMultiLoraChooseActivity.getString(R.string.__res_0x7f115ea2));
            sb.append(" ");
            if (i2 > i) {
                sb.append(c408350Ft0.LIZ);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            sb.append(c408350Ft0.LIZIZ);
            sb.append(" ");
            sb.append(aICreationMultiLoraChooseActivity.getString(R.string.__res_0x7f115ea1));
            textView.setText(sb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$19(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        int i;
        int i2;
        LiveDataWrapper.STATUS status;
        ArrayList arrayList;
        long jLongValue;
        String message;
        int size;
        List<C0G12> list;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        SearchGenericEffectViewModel searchGenericEffectViewModel = (SearchGenericEffectViewModel) aObjectS149S0100000_9.l0;
        searchGenericEffectViewModel.getClass();
        if (liveDataWrapper != null) {
            LiveDataWrapper.STATUS status2 = liveDataWrapper.LIZIZ;
            if (status2 == null) {
                i = -1;
            } else {
                i = C0G6S.LIZ[status2.ordinal()];
            }
            if (i != 2) {
                if (i == 3) {
                    i2 = 0;
                }
                status = liveDataWrapper.LIZIZ;
                if (status == null && C0G6S.LIZ[status.ordinal()] == 3) {
                    C0G13 c0g13 = (C0G13) liveDataWrapper.LIZ;
                    String str = null;
                    if (c0g13 != null) {
                        String str2 = c0g13.LIZIZ;
                        List<C0G12> list2 = c0g13.LIZ;
                        if (list2 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list2) {
                                String str3 = ((C0G12) obj2).LIZ;
                                if (str3 != null && str3.length() != 0) {
                                    arrayList2.add(obj2);
                                }
                            }
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                C0G12 c0g12 = (C0G12) it.next();
                                String str4 = c0g12.LIZ;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                Long l = c0g12.LIZIZ;
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                arrayList.add(TuplesKt.to(str4, Long.valueOf(jLongValue)));
                            }
                        } else {
                            arrayList = null;
                        }
                        if (str2 != null && str2.length() != 0 && arrayList != null && !arrayList.isEmpty()) {
                            MutableLiveData<Triple<String, String, List<Pair<String, Long>>>> mutableLiveData = searchGenericEffectViewModel.f12765m;
                            C0G13 c0g132 = (C0G13) liveDataWrapper.LIZ;
                            if (c0g132 != null) {
                                str = c0g132.LIZJ;
                            }
                            mutableLiveData.setValue(new Triple<>(str2, str, arrayList));
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            i2 = 1;
            MutableLiveData<SearchPropMobEvent> mutableLiveData2 = searchGenericEffectViewModel.n;
            Throwable th = liveDataWrapper.LIZLLL;
            if (th == null || (message = th.getMessage()) == null) {
                message = "";
            }
            String strValueOf = String.valueOf(System.currentTimeMillis() - searchGenericEffectViewModel.q);
            C0G13 c0g133 = (C0G13) liveDataWrapper.LIZ;
            if (c0g133 != null && (list = c0g133.LIZ) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            mutableLiveData2.setValue(new C1827010xXE(i2, GeckoXAdapter.INVALID_BUCKET_ID, message, strValueOf, size));
            status = liveDataWrapper.LIZIZ;
            if (status == null) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$20(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        int i;
        LiveDataWrapper.STATUS status;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null && (status = liveDataWrapper.LIZIZ) != null) {
            i = C414380G6n.LIZ[status.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i == 2) {
                FetchFavoriteListResponse fetchFavoriteListResponse = (FetchFavoriteListResponse) liveDataWrapper.LIZ;
                if (fetchFavoriteListResponse != null) {
                    BehaviorSubject<CategoryEffectModel> behaviorSubject = ((FavoriteStickerFetcher) aObjectS149S0100000_9.l0).LIZJ;
                    CategoryEffectModel categoryEffectModel = new CategoryEffectModel("", "", false, 0, 0, new ArrayList(), new ArrayList(), new ArrayList());
                    categoryEffectModel.setCategoryKey("sticker_category:favorite");
                    categoryEffectModel.setEffects(fetchFavoriteListResponse.getEffects());
                    categoryEffectModel.setCollectEffects(fetchFavoriteListResponse.getCollectEffects());
                    categoryEffectModel.setBindEffects(fetchFavoriteListResponse.getBindEffects());
                    behaviorSubject.onNext(categoryEffectModel);
                    return;
                }
                FavoriteStickerFetcher favoriteStickerFetcher = (FavoriteStickerFetcher) aObjectS149S0100000_9.l0;
                favoriteStickerFetcher.LIZJ.onError(new IllegalStateException("data invalid"));
                BehaviorSubject<CategoryEffectModel> behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                favoriteStickerFetcher.LIZJ = behaviorSubjectCreate;
                return;
            }
            return;
        }
        ((FavoriteStickerFetcher) aObjectS149S0100000_9.l0).LIZJ.onError(liveDataWrapper.LIZLLL);
        FavoriteStickerFetcher favoriteStickerFetcher2 = (FavoriteStickerFetcher) aObjectS149S0100000_9.l0;
        BehaviorSubject<CategoryEffectModel> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        favoriteStickerFetcher2.getClass();
        favoriteStickerFetcher2.LIZJ = behaviorSubjectCreate2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$21(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        int i;
        LiveDataWrapper.STATUS status;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null && (status = liveDataWrapper.LIZIZ) != null) {
            i = C414390G6o.LIZ[status.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i == 2) {
                EffectListResponse effectListResponse = (EffectListResponse) liveDataWrapper.LIZ;
                if (effectListResponse != null) {
                    BehaviorSubject<CategoryEffectModel> behaviorSubject = ((SlidePanelRecentlyUsedFetcher) aObjectS149S0100000_9.l0).LIZLLL;
                    CategoryEffectModel categoryEffectModel = new CategoryEffectModel("", "", false, 0, 0, new ArrayList(), new ArrayList(), new ArrayList());
                    categoryEffectModel.setCategory_key("sticker_category:recent_used");
                    categoryEffectModel.setEffects(effectListResponse.getData());
                    categoryEffectModel.setCollectEffects(effectListResponse.getCollection());
                    categoryEffectModel.setBindEffects(effectListResponse.getBindEffects());
                    behaviorSubject.onNext(categoryEffectModel);
                    return;
                }
                SlidePanelRecentlyUsedFetcher slidePanelRecentlyUsedFetcher = (SlidePanelRecentlyUsedFetcher) aObjectS149S0100000_9.l0;
                slidePanelRecentlyUsedFetcher.LIZLLL.onError(new IllegalStateException("data invalid"));
                BehaviorSubject<CategoryEffectModel> behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                slidePanelRecentlyUsedFetcher.LIZLLL = behaviorSubjectCreate;
                return;
            }
            return;
        }
        ((SlidePanelRecentlyUsedFetcher) aObjectS149S0100000_9.l0).LIZLLL.onError(liveDataWrapper.LIZLLL);
        SlidePanelRecentlyUsedFetcher slidePanelRecentlyUsedFetcher2 = (SlidePanelRecentlyUsedFetcher) aObjectS149S0100000_9.l0;
        BehaviorSubject<CategoryEffectModel> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        slidePanelRecentlyUsedFetcher2.getClass();
        slidePanelRecentlyUsedFetcher2.LIZLLL = behaviorSubjectCreate2;
    }

    public static final void onChanged$26(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        ((MvDetailItemFragment) aObjectS149S0100000_9.l0).getClass();
        if (C2248501Csn.LIZ()) {
            ViewGroup viewGroup = ((MvDetailItemFragment) aObjectS149S0100000_9.l0).x;
            View view = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectLayout");
                viewGroup = null;
            }
            if (bool.booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
            if (bool.booleanValue()) {
                MvDetailItemFragment mvDetailItemFragment = (MvDetailItemFragment) aObjectS149S0100000_9.l0;
                if (!mvDetailItemFragment.f13086J) {
                    mvDetailItemFragment.f13086J = true;
                }
            }
            if (!(((MvDetailItemFragment) aObjectS149S0100000_9.l0).getActivity() instanceof AbstractActivityC706820RhF)) {
                ViewGroup viewGroup2 = ((MvDetailItemFragment) aObjectS149S0100000_9.l0).x;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectLayout");
                    viewGroup2 = null;
                }
                C679090Qdc.LIZJ(viewGroup2, 0, 0, 0, 0);
                int iLIZ = C0WQY.LIZ(12.0f);
                View view2 = ((MvDetailItemFragment) aObjectS149S0100000_9.l0).y;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unCollectIv");
                    view2 = null;
                }
                C679090Qdc.LIZJ(view2, Integer.valueOf(iLIZ), Integer.valueOf(iLIZ), Integer.valueOf(iLIZ), Integer.valueOf(iLIZ));
                View view3 = ((MvDetailItemFragment) aObjectS149S0100000_9.l0).z;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectedIv");
                } else {
                    view = view3;
                }
                C679090Qdc.LIZJ(view, Integer.valueOf(iLIZ), Integer.valueOf(iLIZ), Integer.valueOf(iLIZ), Integer.valueOf(iLIZ));
            }
        }
    }

    public static final void onChanged$14(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        String string;
        Intent intent = new Intent();
        ArrayList arrayList = new ArrayList();
        C1403605Up c1403605Up = ((ExcludeActivity) aObjectS149S0100000_9.l0).b;
        C1403605Up c1403605Up2 = null;
        if (c1403605Up == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
            c1403605Up = null;
        }
        Iterator it = ((ArrayList) c1403605Up.a).iterator();
        while (it.hasNext()) {
            User user = (User) it.next();
            if (user != null) {
                arrayList.add(user.getSecUid());
            }
        }
        if (((Boolean) ((ExcludeActivity) aObjectS149S0100000_9.l0).g.getValue()).booleanValue()) {
            C1403605Up c1403605Up3 = ((ExcludeActivity) aObjectS149S0100000_9.l0).b;
            if (c1403605Up3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
            } else {
                c1403605Up2 = c1403605Up3;
            }
            String str = (String) ((ExcludeActivity) aObjectS149S0100000_9.l0).f.getValue();
            int iIntValue = ((Number) ((ExcludeActivity) aObjectS149S0100000_9.l0).h.getValue()).intValue();
            c1403605Up2.getClass();
            if (CollectionUtils.isEmpty(arrayList)) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder();
                Iterator it2 = arrayList.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    sb.append((String) next);
                    if (i != arrayList.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    i = i2;
                }
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            PublishPermissionApi.LIZ.getClass();
            Observable<PrivateUrlModel> observableObserveOn = C0G5P.LIZ().feedStats(str, 1, Integer.valueOf(iIntValue), 1, string, "", 0, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            ((ExcludeActivity) aObjectS149S0100000_9.l0).i.add(observableObserveOn.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9((ExcludeActivity) aObjectS149S0100000_9.l0, 528), 55), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9((ExcludeActivity) aObjectS149S0100000_9.l0, 529), 55)));
            return;
        }
        C1403605Up c1403605Up4 = ((ExcludeActivity) aObjectS149S0100000_9.l0).b;
        if (c1403605Up4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
        } else {
            c1403605Up2 = c1403605Up4;
        }
        C414760G7z.LIZ = c1403605Up2.a;
        ((ExcludeActivity) aObjectS149S0100000_9.l0).setResult(-1, intent);
        ((ExcludeActivity) aObjectS149S0100000_9.l0).finish();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        r0 = ((com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeListFragment) r8.l0).d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if (r0 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        ((java.util.ArrayList) r0.j).add(0, r9);
        r0 = ((com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeListFragment) r8.l0).d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r0 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        ((java.util.ArrayList) r0.i).add(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$17(Y.AObjectS149S0100000_9 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS149S0100000_9.onChanged$17(Y.AObjectS149S0100000_9, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$22(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        int i;
        int i2;
        LiveDataWrapper.STATUS status;
        String search_tips;
        ArrayList arrayList;
        String impr_id;
        RecommendSearchWordsModel data;
        RecommendSearchWordsModel data2;
        List<EffectNameModel> effects;
        RecommendSearchWordsModel data3;
        Integer numValueOf;
        String message;
        int size;
        RecommendSearchWordsModel data4;
        List<EffectNameModel> effects2;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        SearchStickerViewModel searchStickerViewModel = (SearchStickerViewModel) aObjectS149S0100000_9.l0;
        searchStickerViewModel.getClass();
        if (liveDataWrapper != null) {
            LiveDataWrapper.STATUS status2 = liveDataWrapper.LIZIZ;
            if (status2 == null) {
                i = -1;
            } else {
                i = C0G6T.LIZ[status2.ordinal()];
            }
            if (i != 2) {
                if (i == 3) {
                    i2 = 0;
                }
                status = liveDataWrapper.LIZIZ;
                if (status == null && C0G6T.LIZ[status.ordinal()] == 3) {
                    RecommendSearchWordsResponse recommendSearchWordsResponse = (RecommendSearchWordsResponse) liveDataWrapper.LIZ;
                    if (recommendSearchWordsResponse != null && (data3 = recommendSearchWordsResponse.getData()) != null) {
                        search_tips = data3.getSearch_tips();
                    } else {
                        search_tips = null;
                    }
                    RecommendSearchWordsResponse recommendSearchWordsResponse2 = (RecommendSearchWordsResponse) liveDataWrapper.LIZ;
                    if (recommendSearchWordsResponse2 != null && (data2 = recommendSearchWordsResponse2.getData()) != null && (effects = data2.getEffects()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : effects) {
                            String name = ((EffectNameModel) obj2).getName();
                            if (name != null && name.length() != 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            EffectNameModel effectNameModel = (EffectNameModel) it.next();
                            String name2 = effectNameModel.getName();
                            if (name2 == null) {
                                name2 = "";
                            }
                            arrayList.add(TuplesKt.to(name2, Long.valueOf(effectNameModel.getGroup_id())));
                        }
                    } else {
                        arrayList = null;
                    }
                    if (search_tips != null && search_tips.length() != 0 && arrayList != null && !arrayList.isEmpty()) {
                        MutableLiveData<Triple<String, String, List<Pair<String, Long>>>> mutableLiveData = searchStickerViewModel.r;
                        RecommendSearchWordsResponse recommendSearchWordsResponse3 = (RecommendSearchWordsResponse) liveDataWrapper.LIZ;
                        if (recommendSearchWordsResponse3 != null && (data = recommendSearchWordsResponse3.getData()) != null) {
                            impr_id = data.getImpr_id();
                        } else {
                            impr_id = null;
                        }
                        mutableLiveData.setValue(new Triple<>(search_tips, impr_id, arrayList));
                        return;
                    }
                    return;
                }
            }
            i2 = 1;
            MutableLiveData<SearchPropMobEvent> mutableLiveData2 = searchStickerViewModel.f12867t;
            RecommendSearchWordsResponse recommendSearchWordsResponse4 = (RecommendSearchWordsResponse) liveDataWrapper.LIZ;
            if (recommendSearchWordsResponse4 != null) {
                numValueOf = Integer.valueOf(recommendSearchWordsResponse4.getStatus_code());
            } else {
                numValueOf = null;
            }
            String strValueOf = String.valueOf(numValueOf);
            RecommendSearchWordsResponse recommendSearchWordsResponse5 = (RecommendSearchWordsResponse) liveDataWrapper.LIZ;
            if (recommendSearchWordsResponse5 == null || (message = recommendSearchWordsResponse5.getMessage()) == null) {
                message = "";
            }
            String strValueOf2 = String.valueOf(System.currentTimeMillis() - searchStickerViewModel.x);
            RecommendSearchWordsResponse recommendSearchWordsResponse6 = (RecommendSearchWordsResponse) liveDataWrapper.LIZ;
            if (recommendSearchWordsResponse6 != null && (data4 = recommendSearchWordsResponse6.getData()) != null && (effects2 = data4.getEffects()) != null) {
                size = effects2.size();
            } else {
                size = 0;
            }
            mutableLiveData2.setValue(new C1827010xXE(i2, strValueOf, message, strValueOf2, size));
            status = liveDataWrapper.LIZIZ;
            if (status == null) {
            }
        }
    }

    public static final void onChanged$38(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        String category_key;
        boolean has_more;
        int cursor;
        int sorting_position;
        List<Effect> listEmptyList;
        List<Effect> listEmptyList2;
        List<Effect> listEmptyList3;
        CategoryEffectModel categoryEffectModel;
        List<Effect> effects;
        CategoryEffectModel categoryEffectModel2;
        List<Effect> effects2;
        String version;
        LiveDataWrapper<CategoryEffectModel> liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null) {
            C414410G6q c414410G6q = (C414410G6q) aObjectS149S0100000_9.l0;
            c414410G6q.getClass();
            LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
            if (status != LiveDataWrapper.STATUS.ERROR && liveDataWrapper.LIZ != null && status != LiveDataWrapper.STATUS.LOADING) {
                CategoryEffectModel categoryEffectModel3 = new CategoryEffectModel("", "", false, 0, 0, new ArrayList(), new ArrayList(), new ArrayList());
                CategoryEffectModel categoryEffectModel4 = liveDataWrapper.LIZ;
                String str = "";
                if (categoryEffectModel4 == null || (category_key = categoryEffectModel4.getCategory_key()) == null) {
                    category_key = "";
                }
                categoryEffectModel3.setCategory_key(category_key);
                CategoryEffectModel categoryEffectModel5 = liveDataWrapper.LIZ;
                if (categoryEffectModel5 != null && (version = categoryEffectModel5.getVersion()) != null) {
                    str = version;
                }
                categoryEffectModel3.setVersion(str);
                CategoryEffectModel categoryEffectModel6 = liveDataWrapper.LIZ;
                if (categoryEffectModel6 != null) {
                    has_more = categoryEffectModel6.getHas_more();
                } else {
                    has_more = false;
                }
                categoryEffectModel3.setHas_more(has_more);
                CategoryEffectModel categoryEffectModel7 = liveDataWrapper.LIZ;
                if (categoryEffectModel7 != null) {
                    cursor = categoryEffectModel7.getCursor();
                } else {
                    cursor = 0;
                }
                categoryEffectModel3.setCursor(cursor);
                CategoryEffectModel categoryEffectModel8 = liveDataWrapper.LIZ;
                if (categoryEffectModel8 != null) {
                    sorting_position = categoryEffectModel8.getSorting_position();
                } else {
                    sorting_position = 0;
                }
                categoryEffectModel3.setSorting_position(sorting_position);
                CategoryEffectModel categoryEffectModel9 = liveDataWrapper.LIZ;
                if (categoryEffectModel9 == null || (listEmptyList = categoryEffectModel9.getCollection()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                categoryEffectModel3.setCollection(listEmptyList);
                CategoryEffectModel categoryEffectModel10 = liveDataWrapper.LIZ;
                if (categoryEffectModel10 == null || (listEmptyList2 = categoryEffectModel10.getEffects()) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                categoryEffectModel3.setCategory_effects(listEmptyList2);
                CategoryEffectModel categoryEffectModel11 = liveDataWrapper.LIZ;
                if (categoryEffectModel11 == null || (listEmptyList3 = categoryEffectModel11.getBind_effects()) == null) {
                    listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                }
                categoryEffectModel3.setBind_effects(listEmptyList3);
                String str2 = c414410G6q.LIZJ;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryKey");
                    str2 = null;
                }
                categoryEffectModel3.setCategoryKey(str2);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                CategoryEffectModel categoryEffectModel12 = liveDataWrapper.LIZ;
                if (categoryEffectModel12 != null) {
                    ALambdaS130S0400000_9 aLambdaS130S0400000_9 = new ALambdaS130S0400000_9((List) arrayList, (List<Effect>) categoryEffectModel12, (CategoryEffectModel) arrayList2, (List<Effect>) arrayList3, (List<Effect>) 15);
                    CategoryEffectModel categoryEffectModel13 = liveDataWrapper.LIZ;
                    if (categoryEffectModel13 != null && (categoryEffectModel = categoryEffectModel13) != null && (effects = categoryEffectModel.getEffects()) != null && !effects.isEmpty() && liveDataWrapper.LIZIZ == LiveDataWrapper.STATUS.SUCCESS && (categoryEffectModel2 = liveDataWrapper.LIZ) != null && (effects2 = categoryEffectModel2.getEffects()) != null && !effects2.isEmpty()) {
                        aLambdaS130S0400000_9.invoke();
                    }
                }
                if (!arrayList.isEmpty()) {
                    categoryEffectModel3.setEffects(arrayList);
                    categoryEffectModel3.setCollectEffects(arrayList2);
                    categoryEffectModel3.setBindEffects(arrayList3);
                }
                c414410G6q.LIZLLL.setValue(LiveDataWrapper.LJ(categoryEffectModel3));
                return;
            }
            c414410G6q.LIZLLL.setValue(liveDataWrapper);
        }
    }

    public static final void onChanged$8(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        int i;
        C0GRW selectAction = (C0GRW) obj;
        final AICreationMultiLoraChooseActivity aICreationMultiLoraChooseActivity = (AICreationMultiLoraChooseActivity) aObjectS149S0100000_9.l0;
        Intrinsics.checkNotNull(selectAction);
        C419730GRc c419730GRc = aICreationMultiLoraChooseActivity.d;
        C419730GRc c419730GRc2 = null;
        if (c419730GRc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedModelAdapter");
            c419730GRc = null;
        }
        c419730GRc.getClass();
        Intrinsics.checkNotNullParameter(selectAction, "selectAction");
        c419730GRc.c = selectAction.LIZJ;
        c419730GRc.d = selectAction.LJ;
        c419730GRc.notifyDataSetChanged();
        View viewFindViewById = aICreationMultiLoraChooseActivity.findViewById(R.id.xqe);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        C419730GRc c419730GRc3 = aICreationMultiLoraChooseActivity.d;
        if (c419730GRc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedModelAdapter");
        } else {
            c419730GRc2 = c419730GRc3;
        }
        if (c419730GRc2.getItemCount() > 0) {
            if (selectAction.LIZJ.size() < 3) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                ((GridLayoutManager) layoutManager).setSpanCount(selectAction.LIZJ.size());
            } else {
                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                ((GridLayoutManager) layoutManager2).setSpanCount(3);
            }
        }
        View viewFindViewById2 = aICreationMultiLoraChooseActivity.findViewById(R.id.jxg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = aICreationMultiLoraChooseActivity.findViewById(R.id.jxh);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        View viewFindViewById4 = aICreationMultiLoraChooseActivity.findViewById(R.id.jxi);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        if (selectAction.LIZLLL) {
            viewFindViewById2.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f061417)));
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f061419), PorterDuff.Mode.MULTIPLY);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f061419));
        } else {
            viewFindViewById2.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f061418)));
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f06141a), PorterDuff.Mode.MULTIPLY);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f06141a));
        }
        List<C0GRV> list = selectAction.LIZJ;
        Intrinsics.checkNotNull(recyclerView.getLayoutManager(), "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        int iMin = Math.min((int) Math.ceil(list.size() / ((GridLayoutManager) r0).getSpanCount()), 3);
        int i2 = aICreationMultiLoraChooseActivity.g;
        if (i2 != 0 && i2 != iMin) {
            int height = recyclerView.getHeight();
            if (iMin <= 2) {
                int i3 = aICreationMultiLoraChooseActivity.i * iMin;
                int i4 = aICreationMultiLoraChooseActivity.j;
                i = i3 + (i4 * iMin) + i4;
            } else {
                i = aICreationMultiLoraChooseActivity.h;
            }
            View viewFindViewById5 = aICreationMultiLoraChooseActivity.findViewById(R.id.aq2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            final DuxBanner duxBanner = (DuxBanner) viewFindViewById5;
            duxBanner.getHeight();
            duxBanner.getWidth();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, i);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0GYd
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    IMExtKt.setHeight(recyclerView, ((Integer) animatedValue).intValue());
                    DuxBanner duxBanner2 = duxBanner;
                    float height2 = duxBanner2.getHeight();
                    AICreationMultiLoraChooseActivity aICreationMultiLoraChooseActivity2 = aICreationMultiLoraChooseActivity;
                    C421580GYf.LIZIZ(duxBanner2, Math.min((int) (height2 / aICreationMultiLoraChooseActivity2.l), UIUtils.getScreenWidth(aICreationMultiLoraChooseActivity2.getBaseContext()) - (aICreationMultiLoraChooseActivity.k * 2)));
                    duxBanner.LJIIL();
                }
            });
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
        }
        aICreationMultiLoraChooseActivity.g = iMin;
    }

    public static final void onChanged$16(AObjectS149S0100000_9 aObjectS149S0100000_9, Object obj) {
        ArrayList arrayList;
        User user = (User) obj;
        if (user != null) {
            ExcludeListFragment excludeListFragment = (ExcludeListFragment) aObjectS149S0100000_9.l0;
            int i = excludeListFragment.f;
            int i2 = -1;
            ExcludeListViewModel excludeListViewModel = null;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ExcludeListViewModel excludeListViewModel2 = excludeListFragment.d;
                        if (excludeListViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
                            excludeListViewModel2 = null;
                        }
                        List<Object> list = excludeListViewModel2.j;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it = ((ArrayList) list).iterator();
                        int i3 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (!(next instanceof User) || !Intrinsics.areEqual(((User) next).getUid(), user.getUid())) {
                                i3 = -1;
                            }
                            arrayList2.add(Integer.valueOf(i3));
                            i3 = i4;
                        }
                        arrayList = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (((Number) next2).intValue() != -1) {
                                arrayList.add(next2);
                            }
                        }
                    } else {
                        ExcludeListViewModel excludeListViewModel3 = excludeListFragment.d;
                        if (excludeListViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
                            excludeListViewModel3 = null;
                        }
                        List<User> list2 = excludeListViewModel3.h;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator it3 = ((ArrayList) list2).iterator();
                        int i5 = 0;
                        while (it3.hasNext()) {
                            Object next3 = it3.next();
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            User user2 = (User) next3;
                            if (user2 == null || !Intrinsics.areEqual(user2.getUid(), user.getUid())) {
                                i5 = -1;
                            }
                            arrayList3.add(Integer.valueOf(i5));
                            i5 = i6;
                        }
                        arrayList = new ArrayList();
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            Object next4 = it4.next();
                            if (((Number) next4).intValue() != -1) {
                                arrayList.add(next4);
                            }
                        }
                    }
                } else {
                    ExcludeListViewModel excludeListViewModel4 = excludeListFragment.d;
                    if (excludeListViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
                        excludeListViewModel4 = null;
                    }
                    List<User> list3 = excludeListViewModel4.g;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator it5 = ((ArrayList) list3).iterator();
                    int i7 = 0;
                    while (it5.hasNext()) {
                        Object next5 = it5.next();
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        User user3 = (User) next5;
                        if (user3 == null || !Intrinsics.areEqual(user3.getUid(), user.getUid())) {
                            i7 = -1;
                        }
                        arrayList4.add(Integer.valueOf(i7));
                        i7 = i8;
                    }
                    arrayList = new ArrayList();
                    Iterator it6 = arrayList4.iterator();
                    while (it6.hasNext()) {
                        Object next6 = it6.next();
                        if (((Number) next6).intValue() != -1) {
                            arrayList.add(next6);
                        }
                    }
                }
            } else {
                ExcludeListViewModel excludeListViewModel5 = excludeListFragment.d;
                if (excludeListViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
                    excludeListViewModel5 = null;
                }
                List<User> list4 = excludeListViewModel5.f;
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                Iterator it7 = ((ArrayList) list4).iterator();
                int i9 = 0;
                while (it7.hasNext()) {
                    Object next7 = it7.next();
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    User user4 = (User) next7;
                    if (user4 == null || !Intrinsics.areEqual(user4.getUid(), user.getUid())) {
                        i9 = -1;
                    }
                    arrayList5.add(Integer.valueOf(i9));
                    i9 = i10;
                }
                arrayList = new ArrayList();
                Iterator it8 = arrayList5.iterator();
                while (it8.hasNext()) {
                    Object next8 = it8.next();
                    if (((Number) next8).intValue() != -1) {
                        arrayList.add(next8);
                    }
                }
            }
            Iterator it9 = arrayList.iterator();
            while (it9.hasNext()) {
                excludeListFragment.uV().notifyItemChanged(((Number) it9.next()).intValue());
            }
            if (excludeListFragment.f == 0) {
                ExcludeAdapter excludeAdapterUV = excludeListFragment.uV();
                ExcludeListViewModel excludeListViewModel6 = excludeListFragment.d;
                if (excludeListViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
                } else {
                    excludeListViewModel = excludeListViewModel6;
                }
                Iterator it10 = ((ArrayList) excludeListViewModel.j).iterator();
                int i11 = 0;
                while (true) {
                    if (!it10.hasNext()) {
                        break;
                    }
                    Object next9 = it10.next();
                    if ((next9 instanceof C05M4) && ((C05M4) next9).LIZIZ == 0) {
                        i2 = i11;
                        break;
                    }
                    i11++;
                }
                excludeAdapterUV.notifyItemChanged(i2);
            }
        }
    }
}
