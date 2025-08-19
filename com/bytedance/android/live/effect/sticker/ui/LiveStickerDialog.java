package com.bytedance.android.live.effect.sticker.ui;

import X.C06W0;
import X.C07IB;
import X.C0BVD;
import X.C0X3O;
import X.C1303204wd;
import X.C1355870lHK;
import X.C1360670lP4;
import X.C1427970n9c;
import X.C1428190n9y;
import X.C1428340nAD;
import X.C1431470nFG;
import X.C1431610nFU;
import X.C1431860nFt;
import X.C1432000nG7;
import X.C1432010nG8;
import X.C1432020nG9;
import X.C1432250nGW;
import X.C1432260nGX;
import X.C1432280nGZ;
import X.C1432400nGl;
import X.C1432410nGm;
import X.C1432770nHM;
import X.C1432840nHT;
import X.C1432950nHe;
import X.C1435400nLb;
import X.C1436560nNT;
import X.C1484260ocP;
import X.C1484910odS;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C289910BHu;
import X.C297850BfA;
import X.C542880LAt;
import X.C638600OuV;
import X.InterfaceC1360980lPZ;
import X.InterfaceC1423370n2C;
import X.InterfaceC1423380n2D;
import X.InterfaceC1423430n2I;
import X.InterfaceC1427960n9b;
import X.InterfaceC1431290nEy;
import X.InterfaceC1431790nFm;
import X.InterfaceC1432230nGU;
import X.InterfaceC1432320nGd;
import X.InterfaceC1432340nGf;
import X.InterfaceC1432830nHS;
import X.InterfaceC1432990nHi;
import X.InterfaceC1436340nN7;
import X.InterfaceC1436410nNE;
import X.InterfaceC701040RVb;
import X.InterfaceC846000X0p;
import Y.ACListenerS17S0200100_2;
import Y.ACListenerS30S0300000_30;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS51S0100000_14;
import Y.ACListenerS554S0100000_30;
import Y.ACListenerS66S0100000_29;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.ATListenerS636S0100000_30;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.base.EffectDataFetchType;
import com.bytedance.android.live.effect.base.LiveEffectPagerSlidingTabStrip;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.MultiAnchorEffectHelper;
import com.bytedance.android.live.effect.sticker.api.AigcBackgroundImageGenerateTask;
import com.bytedance.android.live.effect.sticker.api.LiveEffectApi;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView;
import com.bytedance.android.live.effect.sticker.ui.StickerSearchBox;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanel;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanelClickType;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanelStatus;
import com.bytedance.android.live.effect.sticker.ui.aigc.HorizontalScrollItemSelector;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.InsertEffectType;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.uicomponent.popover.PopOver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectPanelModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS206S1100000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveStickerDialog extends LiveDialogFragment {
    public static final Companion Companion = new Companion();
    public static final List<String> SEARCH_RESULT_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_sug", "search_sug_rec", "search_rec"});
    public C1432250nGW adapter;
    public C06W0 aigcTaskPanelListener;
    public InterfaceC1431790nFm commonAbility;
    public C1432400nGl curTraceInfo;
    public Sticker currentPreviewSticker;
    public int enterSourceType;
    public C1432410nGm extraInfo;
    public boolean hasInsertRecommendEffect;
    public boolean hasInsertedEffect;
    public Sticker injectSelectSticker;
    public InsertStickerInfo insertStickerInfo;
    public InterfaceC1423380n2D interactStickerInfoUpdateListener;
    public boolean isDialogShowing;
    public boolean isEffectPreViewShowIng;
    public boolean isEffectPreviewInit;
    public boolean isPerformanceOk;
    public boolean isSearchingWithKeyboard;
    public Disposable mEffectPreViewDisposable;
    public Disposable mEffectPreViewShowDisposable;
    public boolean mEnableEffectPreview;
    public Map<String, String> mExtras;
    public MultiAnchorEffectHelper mMultiAnchorEffectHelper;
    public int maxPixelLoopListWidth;
    public int maxTabSize;
    public View.OnClickListener onEffectTryOutFinishClickListener;
    public Sticker previewRenderSticker;
    public long rewardEffectLastUpdateTime;
    public RecyclerView.OnScrollListener scrollListener;
    public TextView searchEmptyResultTextView;
    public int searchIndex;
    public TextView searchRecommendText;
    public LoadingStatusView searchStatusView;
    public int searchTabPosition;
    public boolean shouldDismissWhenPause;
    public InterfaceC1432990nHi stickerSelectListener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public LiveEffectContextFactoryDelegate$Type type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public int scene = -1;
    public String panel = C1431860nFt.LIZJ;
    public List<? extends Companion.SpecialTabType> specialTabList = CollectionsKt__CollectionsKt.listOf((Object[]) new Companion.SpecialTabType[]{Companion.SpecialTabType.SEARCH, Companion.SpecialTabType.FAVORITE});
    public boolean enableSearch = true;
    public boolean enableFavorite = true;
    public int favoriteTabPosition = 1;
    public int defaultTabPosition = 2;
    public int campaignTabPosition = -1;
    public int offScreenPageLimit = 2;
    public int maxStickerPerPage = CameraPositionSearchWaitTime.DEFAULT;
    public int searchCount = 60;
    public final C1431470nFG mEffectPreviewHelper = new C1431470nFG();
    public final Lazy liveStickerComposerPresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 519));
    public final Lazy searchListAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 520));
    public final List<InterfaceC701040RVb> onStickerViewListeners = new ArrayList();
    public final CompositeDisposable disposables = new CompositeDisposable();
    public boolean isSearchPageNormal = true;
    public final List<EffectCategoryModel> tabList = new ArrayList();
    public String page = "live_take_detail";
    public boolean isFirstShow = true;
    public LiveEffectScene liveEffectScene = LiveEffectScene.Live;
    public String defaultTabKey = "";
    public final C1427970n9c mOnMultiAnchorEffectLoadListener = new InterfaceC1427960n9b() { // from class: X.0n9c
        @Override // X.InterfaceC1427960n9b
        public final void LIZ(final List<? extends Effect> effectList) {
            Intrinsics.checkNotNullParameter(effectList, "effectList");
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveStickerDialog$mOnMultiAnchorEffectLoadListener$1_onMultiAnchorEffectLoadCallBack");
            final LiveStickerDialog liveStickerDialog = this.LIZ;
            transmitHandler.post(new Runnable() { // from class: X.0n9d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    liveStickerDialog.handleMultiAnchorEffectList(effectList);
                }
            });
        }
    };
    public final Lazy stickerDataManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 521));
    public final Lazy aigcTaskManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 517));
    public final Lazy enableAigcSticker$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(278));
    public final Lazy commonInteractStickerManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 518));
    public final Lazy enableCommonInteractSticker$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(279));
    public final Lazy enableNewTipStyle$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(280));
    public final C1432280nGZ fetchPanelInfoListener = new InterfaceC1436340nN7() { // from class: X.0nGZ
        @Override // X.InterfaceC1436340nN7
        public final void LIZ() {
            LiveStickerDialog liveStickerDialog = this.LIZ;
            C1432400nGl c1432400nGl = liveStickerDialog.curTraceInfo;
            if (c1432400nGl != null) {
                c1432400nGl.LJIIIZ = System.currentTimeMillis();
                if (!C1428340nAD.LIZ(liveStickerDialog.liveEffectScene)) {
                    C1432260nGX.LJIILL("10000", c1432400nGl, liveStickerDialog.page);
                }
            }
            LiveStickerDialog liveStickerDialog2 = this.LIZ;
            liveStickerDialog2.curTraceInfo = null;
            LoadingStatusView loadingStatusView = (LoadingStatusView) liveStickerDialog2._$_findCachedViewById(R.id.uje);
            if (loadingStatusView != null) {
                loadingStatusView.LIZJ();
            }
        }

        @Override // X.InterfaceC1436340nN7
        public final void LIZIZ(PanelInfoModel panelInfo, EffectDataFetchCacheType cacheType) throws Resources.NotFoundException, NumberFormatException {
            String extra;
            Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
            Intrinsics.checkNotNullParameter(cacheType, "cacheType");
            C1432400nGl c1432400nGl = this.LIZ.curTraceInfo;
            if (c1432400nGl != null) {
                c1432400nGl.LJIIIZ = System.currentTimeMillis();
            }
            C1432400nGl c1432400nGl2 = this.LIZ.curTraceInfo;
            if (c1432400nGl2 != null) {
                c1432400nGl2.LJFF = cacheType;
            }
            LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.uje);
            if (loadingStatusView != null) {
                loadingStatusView.LIZ();
            }
            this.LIZ.tabList.clear();
            this.LIZ.tabList.addAll(panelInfo.getCategoryList());
            for (LiveStickerDialog.Companion.SpecialTabType specialTabType : CollectionsKt__ReversedViewsKt.asReversed(this.LIZ.specialTabList)) {
                int i = C1431510nFK.LIZ[specialTabType.ordinal()];
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        List<String> list = LiveEffectContext.LJII;
                        if (C1435400nLb.LIZ(this.LIZ.type).LIZIZ().LJIIJ().LIZJ(this.LIZ.panel)) {
                            LiveStickerDialog liveStickerDialog = this.LIZ;
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1195d0);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            liveStickerDialog.campaignTabPosition = liveStickerDialog.getTabPositionByKey(strLJJIII) + 1;
                            LiveStickerDialog liveStickerDialog2 = this.LIZ;
                            int i2 = liveStickerDialog2.campaignTabPosition;
                            if (i2 >= 0 && i2 < liveStickerDialog2.tabList.size()) {
                                LiveStickerDialog liveStickerDialog3 = this.LIZ;
                                List<EffectCategoryModel> list2 = liveStickerDialog3.tabList;
                                int i3 = liveStickerDialog3.campaignTabPosition;
                                EffectCategoryModel effectCategoryModel = new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
                                effectCategoryModel.setName(specialTabType.getTabName());
                                effectCategoryModel.setKey(specialTabType.getTabKey());
                                list2.add(i3, effectCategoryModel);
                            }
                            LiveStickerDialog liveStickerDialog4 = this.LIZ;
                            liveStickerDialog4.rewardEffectLastUpdateTime = liveStickerDialog4.getStickerDataManager().LJII(this.LIZ.panel);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    List<EffectCategoryModel> list3 = this.LIZ.tabList;
                    EffectCategoryModel effectCategoryModel2 = new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
                    effectCategoryModel2.setName(specialTabType.getTabName());
                    effectCategoryModel2.setKey(specialTabType.getTabKey());
                    list3.add(0, effectCategoryModel2);
                }
            }
            LiveStickerDialog liveStickerDialog5 = this.LIZ;
            EffectPanelModel effect_panel = panelInfo.getEffect_panel();
            if (effect_panel == null || (extra = effect_panel.getExtra()) == null) {
                extra = "";
            }
            liveStickerDialog5.setPanelExtra(extra);
            this.LIZ.loadPanel();
        }
    };

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class SpecialTabType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ SpecialTabType[] $VALUES;
            public static final SpecialTabType CAMPAIGN;
            public static final SpecialTabType FAVORITE;
            public static final SpecialTabType SEARCH;
            public final String tabKey;
            public final String tabName;

            public static EnumEntries<SpecialTabType> getEntries() {
                return $ENTRIES;
            }

            public final String getTabKey() {
                return this.tabKey;
            }

            public final String getTabName() {
                return this.tabName;
            }

            public static SpecialTabType[] values() {
                return (SpecialTabType[]) $VALUES.clone();
            }

            static {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1195d1);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1195d2);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                SpecialTabType specialTabType = new SpecialTabType("SEARCH", 0, strLJJIII, strLJJIII2);
                SEARCH = specialTabType;
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f1195d9);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f1195ca);
                Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                SpecialTabType specialTabType2 = new SpecialTabType("FAVORITE", 1, strLJJIII3, strLJJIII4);
                FAVORITE = specialTabType2;
                String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f1195c8);
                Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
                String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f1195c9);
                Intrinsics.checkNotNullExpressionValue(strLJJIII6, "getString(...)");
                SpecialTabType specialTabType3 = new SpecialTabType("CAMPAIGN", 2, strLJJIII5, strLJJIII6);
                CAMPAIGN = specialTabType3;
                SpecialTabType[] specialTabTypeArr = {specialTabType, specialTabType2, specialTabType3};
                $VALUES = specialTabTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(specialTabTypeArr);
            }

            public static SpecialTabType valueOf(String str) {
                return (SpecialTabType) Enum.valueOf(SpecialTabType.class, str);
            }

            public SpecialTabType(String str, int i, String str2, String str3) {
                this.tabName = str2;
                this.tabKey = str3;
            }
        }
    }

    private final void initPixelLoop() {
    }

    private final void showPageRedDot() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_live_effect_sticker_ui_LiveStickerDialog_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    private final boolean isEffectPreViewShow() {
        return this.isEffectPreViewShowIng;
    }

    public final boolean isDialogShowing() {
        return this.isDialogShowing;
    }

    public final boolean shouldDismissWhenPause() {
        return this.shouldDismissWhenPause;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        clearCache();
        super.onDestroy();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final InterfaceC1423430n2I getCommonInteractStickerManager() {
        Object value = this.commonInteractStickerManager$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC1423430n2I) value;
    }

    private final boolean getEnableAigcSticker() {
        return ((Boolean) this.enableAigcSticker$delegate.getValue()).booleanValue();
    }

    private final boolean getEnableCommonInteractSticker() {
        return ((Boolean) this.enableCommonInteractSticker$delegate.getValue()).booleanValue();
    }

    private final boolean getEnableNewTipStyle() {
        return ((Boolean) this.enableNewTipStyle$delegate.getValue()).booleanValue();
    }

    private final void hideEffectPreview() {
        if (this.mEnableEffectPreview && isEffectPreViewShow()) {
            onEffectPreViewHide(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0nGt] */
    private final void updateFavoriteStickers() {
        getStickerDataManager().LJIJJ(new InterfaceC1436410nNE() { // from class: X.0nGt
            @Override // X.InterfaceC1436410nNE
            public final void onFail() {
            }

            @Override // X.InterfaceC1436410nNE
            public final void LIZ(EffectCategoryResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                LiveStickerDialog liveStickerDialog = this.LIZ;
                C1432250nGW c1432250nGW = liveStickerDialog.adapter;
                if (c1432250nGW != null) {
                    c1432250nGW.LJJ(response, liveStickerDialog.favoriteTabPosition);
                }
                C1432250nGW c1432250nGW2 = this.LIZ.adapter;
                if (c1432250nGW2 != null) {
                    c1432250nGW2.LJJIIZI(response.getTotalEffects().isEmpty());
                }
            }
        }, this.panel);
    }

    public final void clearSelectStatus() {
        C1432250nGW c1432250nGW = this.adapter;
        if (c1432250nGW != null) {
            C1432250nGW.LJJIIZ(c1432250nGW, 0, null, false, 12);
        }
    }

    public final LiveEffectAigcTaskManager getAigcTaskManager() {
        Object value = this.aigcTaskManager$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LiveEffectAigcTaskManager) value;
    }

    public final InterfaceC1432340nGf getLiveStickerComposerPresenter() {
        return (InterfaceC1432340nGf) this.liveStickerComposerPresenter$delegate.getValue();
    }

    public final C1432020nG9 getSearchListAdapter() {
        return (C1432020nG9) this.searchListAdapter$delegate.getValue();
    }

    public final InterfaceC1432230nGU getStickerDataManager() {
        Object value = this.stickerDataManager$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC1432230nGU) value;
    }

    private final void bindFavoriteView() {
        final StickerFavoriteView stickerFavoriteView = (StickerFavoriteView) _$_findCachedViewById(R.id.ibz);
        if (stickerFavoriteView != null) {
            stickerFavoriteView.setVisibility(8);
            stickerFavoriteView.setFavoriteStatusListener(new InterfaceC846000X0p() { // from class: X.0nGp
                @Override // X.InterfaceC846000X0p
                public final void LIZ(Sticker sticker, boolean z) {
                    String str;
                    this.LIZ.getLiveStickerComposerPresenter().I4(z, this.LIZ.panel, sticker);
                    this.LIZ.bindFavoriteStickers();
                    StickerFavoriteView stickerFavoriteView2 = stickerFavoriteView;
                    if (z) {
                        str = "收藏成功";
                    } else {
                        str = "已取消收藏";
                    }
                    LiveAccessibilityHelper.LJFF(stickerFavoriteView2, str);
                }
            });
        }
    }

    private final void disposeEffectPreviewGuide() {
        Disposable disposable = this.mEffectPreViewDisposable;
        if (disposable != null) {
            disposable.dispose();
            this.mEffectPreViewDisposable = null;
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.hj7);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (this.mEnableEffectPreview && isEffectPreViewShow()) {
            onEffectPreViewHide(true);
        }
    }

    public final void updateCampaignSticker() throws Resources.NotFoundException {
        if (this.isDialogShowing && LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue()) {
            updateRewardStickerDataIfNeed();
        }
    }

    private final void clearAigcStickerRenderCache() {
        int i = 0;
        for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"", "", "", ""})) {
            i++;
            List<String> list = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.type).LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("amgOnly_live_bg_");
            sb.append(i);
            iLiveEffectComposerManagerLIZ.LLLLZLLIL(StringBuilderCache.release(sb), str);
        }
    }

    private final void clearCache() {
        ((SparseArray) C1428190n9y.LJFF(this.liveEffectScene).LIZ(this.type)).clear();
        ((HashMap) C1428190n9y.LIZJ(this.liveEffectScene).LIZ(this.type)).clear();
        this.disposables.clear();
    }

    private final Sticker getCurrentSelectSticker() {
        if (C1428340nAD.LIZ(this.liveEffectScene)) {
            return this.injectSelectSticker;
        }
        List<String> list = LiveEffectContext.LJII;
        List<Sticker> currentSticker = C1435400nLb.LIZ(this.type).LIZ().getCurrentSticker(this.panel);
        if (currentSticker.isEmpty()) {
            return null;
        }
        return currentSticker.get(0);
    }

    private final void initPanelView() throws Resources.NotFoundException {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.bws);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 325));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.cca);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS67S0100000_30(this, 22));
        }
        ((ViewPager) _$_findCachedViewById(R.id.y4z)).setOffscreenPageLimit(this.offScreenPageLimit);
        initEffectPreview();
    }

    private final void initView() throws Throwable {
        registerEvent();
        if (this.enableFavorite) {
            bindFavoriteView();
        }
        initStatusView();
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.uje);
        if (loadingStatusView != null) {
            loadingStatusView.LIZLLL();
        }
        initPixelLoop();
        initSearch();
        initPanelView();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0lRW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1432400nGl c1432400nGl = this.a.curTraceInfo;
                    if (c1432400nGl != null) {
                        c1432400nGl.LJIIIIZZ = System.currentTimeMillis();
                    }
                    InterfaceC1432340nGf liveStickerComposerPresenter = this.a.getLiveStickerComposerPresenter();
                    LiveStickerDialog liveStickerDialog = this.a;
                    liveStickerComposerPresenter.z4(liveStickerDialog.panel, liveStickerDialog.maxTabSize, liveStickerDialog.fetchPanelInfoListener);
                }
            });
        }
    }

    private final void onEffectPreviewFirstFrameAva() {
        if (this.isEffectPreViewShowIng) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.hj5);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            SurfaceView surfaceView = (SurfaceView) _$_findCachedViewById(R.id.hj8);
            if (surfaceView != null) {
                surfaceView.setVisibility(0);
            }
            Disposable disposable = this.mEffectPreViewShowDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    private final void showKeyboard() {
        EditText editText;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xf_);
        if (view_$_findCachedViewById != null && (editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById, R.id.edit_text)) != null) {
            editText.requestFocus();
            C1303204wd.LIZIZ(editText.getContext(), editText);
        }
        StickerSearchBox stickerSearchBox = (StickerSearchBox) _$_findCachedViewById(R.id.w44);
        if (stickerSearchBox != null) {
            stickerSearchBox.E1(true);
        }
    }

    private final void showLinkageShareGuideViewWithAnimation() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ow9);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view_$_findCachedViewById, "translationY", view_$_findCachedViewById.getHeight(), 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
    }

    private final void updatePerformanceResult() {
        if (this.mEnableEffectPreview) {
            List<Integer> list = C1431470nFG.LIZJ;
            this.isPerformanceOk = C1432950nHe.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isPerformanceOk:");
            sb.append(this.isPerformanceOk);
            ALogger.i("EffectPreviewHelper", StringBuilderCache.release(sb));
        }
    }

    public final void bindFavoriteStickers() {
        EffectCategoryResponse effectCategoryResponseM4 = getLiveStickerComposerPresenter().M4(this.panel);
        if (effectCategoryResponseM4 != null) {
            C1432250nGW c1432250nGW = this.adapter;
            if (c1432250nGW != null) {
                c1432250nGW.LJJ(effectCategoryResponseM4, this.favoriteTabPosition);
            }
            C1432250nGW c1432250nGW2 = this.adapter;
            if (c1432250nGW2 != null) {
                c1432250nGW2.LJJIIZI(effectCategoryResponseM4.getTotalEffects().isEmpty());
            }
        }
    }

    public final void hideKeyboard() {
        EditText editText;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xf_);
        if (view_$_findCachedViewById != null) {
            editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById, R.id.edit_text);
            if (editText != null) {
                editText.clearFocus();
            }
        } else {
            editText = null;
        }
        C1303204wd.LIZ(getContext(), editText);
    }

    public final void hideLinkageShareGuideViewWithAnimation() {
        final View view_$_findCachedViewById = _$_findCachedViewById(R.id.ow9);
        if (view_$_findCachedViewById != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view_$_findCachedViewById, "translationY", 0.0f, view_$_findCachedViewById.getHeight());
            objectAnimatorOfFloat.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07nN
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view_$_findCachedViewById.setVisibility(4);
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    private final void initStatusView() throws Throwable {
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3b3e, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS66S0100000_29(this, 5));
        }
        Context context = getContext();
        if (context != null) {
            liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
            int dimensionPixelSize = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams);
        }
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.uje);
        if (loadingStatusView != null) {
            C07IB c07ibLIZ = C07IB.LIZ(loadingStatusView.getContext());
            c07ibLIZ.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            c07ibLIZ.LIZIZ = liveDoubleColorBallAnimationView;
            loadingStatusView.setBuilder(c07ibLIZ);
        }
    }

    private final void recoverToOldState() {
        C1431470nFG c1431470nFG = this.mEffectPreviewHelper;
        Sticker sticker = c1431470nFG.LIZ;
        if (sticker != null) {
            C1432250nGW c1432250nGW = this.adapter;
            if (c1432250nGW != null) {
                int i = c1431470nFG.LIZIZ;
                if (i != -1) {
                    C1428190n9y.LIZLLL(c1432250nGW.h).LIZJ(c1432250nGW.f, Integer.valueOf(i));
                }
                long id = sticker.getId();
                C1432020nG9 c1432020nG9 = c1432250nGW.r;
                if (c1432020nG9 != null) {
                    c1432020nG9.LLLLLLJ(id, sticker, true);
                }
                int i2 = 0;
                if (c1432250nGW.i) {
                    int size = ((ArrayList) c1432250nGW.w).size();
                    while (i2 < size) {
                        C1432020nG9 c1432020nG92 = c1432250nGW.l.get(i2);
                        if (c1432020nG92 != null) {
                            c1432020nG92.LLLLLLJ(id, sticker, true);
                        }
                        i2++;
                    }
                } else {
                    int size2 = ((ArrayList) c1432250nGW.f3322m).size();
                    while (i2 < size2) {
                        C1432020nG9 c1432020nG93 = c1432250nGW.l.get(i2);
                        if (c1432020nG93 != null) {
                            c1432020nG93.LLLLLLJ(id, sticker, true);
                        }
                        i2++;
                    }
                }
                c1432250nGW.d = sticker;
                return;
            }
            return;
        }
        clearSelectStatus();
    }

    private final void registerEvent() {
        if (!C1428340nAD.LIZ(this.liveEffectScene)) {
            this.disposables.add(RxBus.LIZJ().LIZIZ(C1432010nG8.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 810), 364)));
        }
        this.disposables.add(RxBus.LIZJ().LIZIZ(C1355870lHK.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 811), 364)));
        this.disposables.add(RxBus.LIZJ().LIZIZ(C1360670lP4.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS913S0100000_29(this, 23), 364)));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        MultiAnchorEffectHelper multiAnchorEffectHelper;
        super.dismiss();
        this.isDialogShowing = false;
        clearCache();
        hideKeyboard();
        disposeEffectPreviewGuide();
        if (!C1428340nAD.LIZ(this.liveEffectScene) && (multiAnchorEffectHelper = this.mMultiAnchorEffectHelper) != null) {
            multiAnchorEffectHelper.LIZJ(false);
        }
        if (this.mEnableEffectPreview) {
            if (isEffectPreViewShow()) {
                onEffectPreViewHide(true);
            }
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.type).LIZ().LJJLIIIIJ();
            this.isEffectPreviewInit = false;
        }
        Iterator<T> it = this.onStickerViewListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC701040RVb) it.next()).LIZ(this.panel);
        }
        if (C1428340nAD.LIZ(this.liveEffectScene) && this.liveEffectScene == LiveEffectScene.GiftMenuPreview) {
            List<String> list2 = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.type).LIZ().removeCurrentPanelSticker(this.panel, "GiftMenuPreview_dismiss");
        }
    }

    public final EffectCategoryModel getCurrentShowingTab() {
        Integer num = (Integer) C1428190n9y.LIZIZ(this.liveEffectScene).LIZ(this.type);
        if (num != null && (num.intValue() == -1 || num.intValue() == -2)) {
            if (isTabPositionValid(this.searchTabPosition)) {
                return this.tabList.get(this.searchTabPosition);
            }
            return null;
        }
        Intrinsics.checkNotNull(num);
        if (isTabPositionValid(num.intValue())) {
            return this.tabList.get(num.intValue());
        }
        return null;
    }

    public final void showNormalPanel() {
        String name;
        View view_$_findCachedViewById;
        if (this.mEnableEffectPreview && (view_$_findCachedViewById = _$_findCachedViewById(R.id.hj5)) != null) {
            LayoutParamExtensionsKt.LJIIJJI(view_$_findCachedViewById, C1621630sBy.LIZJ(321.0f));
        }
        this.isSearchPageNormal = true;
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.w4z);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(4);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.xf_);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(4);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.r___res_0x7f0a78f9);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(0);
        }
        hideKeyboard();
        if (!C1428340nAD.LIZ(this.liveEffectScene)) {
            EffectCategoryModel currentShowingTab = getCurrentShowingTab();
            if (currentShowingTab == null || (name = currentShowingTab.getName()) == null) {
                name = "";
            }
            C1432260nGX.LJIILIIL(-1, name, this.type, this.page);
        }
    }

    public final void showSearchPanel() {
        String name;
        View view_$_findCachedViewById;
        if (this.mEnableEffectPreview && (view_$_findCachedViewById = _$_findCachedViewById(R.id.hj5)) != null) {
            LayoutParamExtensionsKt.LJIIJJI(view_$_findCachedViewById, C1621630sBy.LIZJ(522.0f));
        }
        this.isSearchPageNormal = false;
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.w4z);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.xf_);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(0);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.r___res_0x7f0a78f9);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(4);
        }
        showKeyboard();
        if (!C1428340nAD.LIZ(this.liveEffectScene)) {
            EffectCategoryModel currentShowingTab = getCurrentShowingTab();
            if (currentShowingTab == null || (name = currentShowingTab.getName()) == null) {
                name = "";
            }
            C1432260nGX.LJIILIIL(-2, name, this.type, this.page);
        }
    }

    private final void initEffectPreview() {
        TextView textView;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hj7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        if (!this.mEnableEffectPreview) {
            return;
        }
        if (_$_findCachedViewById(R.id.hj8) == null) {
            this.mEnableEffectPreview = false;
            return;
        }
        if (!LiveEffectSettings.LIVE_EFFECT_FIX_STICKER_PREVIEW_BLACK_SCREEN.getValue().booleanValue() || !this.isEffectPreviewInit) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.type).LIZ().LJJLI((SurfaceView) _$_findCachedViewById(R.id.hj8));
            this.isEffectPreviewInit = true;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.hj4);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 324));
        }
        LiveEffectScene liveEffectScene = this.liveEffectScene;
        if ((liveEffectScene == LiveEffectScene.GiftMenuPreview || liveEffectScene == LiveEffectScene.GiftMenuLive) && (textView = (TextView) _$_findCachedViewById(R.id.hj4)) != null) {
            textView.setText("选择");
        }
        PluginProperty<Boolean> pluginProperty = InterfaceC1432320nGd.LJJIJIIJI;
        if (!pluginProperty.LIZ().booleanValue() && !C1428340nAD.LIZ(this.liveEffectScene)) {
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
            ImageLoader.LJIIJ((HSImageView) _$_findCachedViewById(R.id.hj_), "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/webcast_native_resource_douyin/effect_preview/image_effect_preview_tips.png");
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.hj7);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(0);
            }
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.hj7);
            if (view_$_findCachedViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS51S0100000_14(this, 2));
            }
            this.mEffectPreViewDisposable = Observable.just("").delay(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS913S0100000_29(this, 22), 364));
        }
    }

    private final void updateLinkageShareView() {
        Drawable drawableLJIIJJI;
        String str;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.blb);
        if (view_$_findCachedViewById != null) {
            if (!MultiAnchorEffectHelper.LJIIIZ) {
                view_$_findCachedViewById.setVisibility(8);
                return;
            }
            if (MultiAnchorEffectHelper.Companion.LIZJ()) {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086750);
            } else {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08674f);
            }
            view_$_findCachedViewById.setBackground(drawableLJIIJJI);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 326));
            view_$_findCachedViewById.setVisibility(0);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("live_type", "video_live"));
            mapHashMapOf.put("connect_type", MultiAnchorEffectHelper.Companion.LIZIZ());
            if (MultiAnchorEffectHelper.Companion.LIZJ()) {
                str = "on";
            } else {
                str = "off";
            }
            mapHashMapOf.put("status", str);
            C1432260nGX.LJI("livesdk_effect_info_public_button_show", "live_take_detail", mapHashMapOf);
            if (!MultiAnchorEffectHelper.Companion.LIZJ()) {
                PluginProperty<Boolean> pluginProperty = InterfaceC1432320nGd.LJJIJL;
                if (!pluginProperty.LIZ().booleanValue()) {
                    showBubbleView(view_$_findCachedViewById, new LiveStickerDialog$updateLinkageShareView$1$2(this));
                    C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                }
            }
        }
    }

    public final void hide() {
        MultiAnchorEffectHelper multiAnchorEffectHelper;
        View view_$_findCachedViewById;
        disposeEffectPreviewGuide();
        if (this.mEnableEffectPreview && isEffectPreViewShow()) {
            onEffectPreViewHide(true);
        } else {
            if (LiveEffectSettings.LIVE_EFFECT_FIX_STICKER_PREVIEW_BLACK_SCREEN.getValue().booleanValue() && this.mEnableEffectPreview) {
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(this.type).LIZ().LJJLIIIIJ();
                this.isEffectPreviewInit = false;
            }
            if (MultiAnchorEffectHelper.Companion.LJ().booleanValue() && !C1428340nAD.LIZ(this.liveEffectScene) && (multiAnchorEffectHelper = this.mMultiAnchorEffectHelper) != null) {
                C1432250nGW c1432250nGW = this.adapter;
                if (c1432250nGW != null && c1432250nGW.q.size() > 0) {
                    c1432250nGW.q.clear();
                    c1432250nGW.LJJIIJ();
                }
                multiAnchorEffectHelper.LIZJ(false);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.y3q);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(4);
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.y3q);
            if (view_$_findCachedViewById3 != null) {
                TimonTransmit.android_view_View_post(view_$_findCachedViewById3, new Runnable() { // from class: X.0nHN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveStickerDialog.hide$onHide(this.a);
                    }
                });
            }
        }
        if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue()) {
            this.insertStickerInfo = null;
        }
        if (getEnableNewTipStyle() && (view_$_findCachedViewById = _$_findCachedViewById(R.id.l6a)) != null) {
            view_$_findCachedViewById.setVisibility(4);
        }
    }

    public final void onLinkageShareSwitchChange() {
        int i;
        String str;
        boolean zLIZJ = MultiAnchorEffectHelper.Companion.LIZJ();
        if (zLIZJ) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.blb);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08674f));
            }
            i = R.string.__res_0x7f11960c;
        } else {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.blb);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086750));
            }
            i = R.string.__res_0x7f11960d;
        }
        ToastUtil.centerToast(i);
        boolean z = !zLIZJ;
        PluginProperty<Boolean> pluginProperty = InterfaceC1432320nGd.LJJIJIL;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        PluginProperty<Boolean> pluginProperty2 = InterfaceC1432320nGd.LJJIJIIJIL;
        Boolean boolValueOf2 = Boolean.valueOf(z);
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, boolValueOf2);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("live_type", "video_live"));
        mapHashMapOf.put("connect_type", MultiAnchorEffectHelper.Companion.LIZIZ());
        if (MultiAnchorEffectHelper.Companion.LIZJ()) {
            str = "on";
        } else {
            str = "off";
        }
        mapHashMapOf.put("click_type", str);
        C1432260nGX.LJI("livesdk_effect_info_public_button_click", "live_take_detail", mapHashMapOf);
        MultiAnchorEffectHelper multiAnchorEffectHelper = this.mMultiAnchorEffectHelper;
        if (multiAnchorEffectHelper != null) {
            multiAnchorEffectHelper.LIZJ(true);
        }
    }

    private final void initSearch() throws Throwable {
        LoadingStatusView loadingStatusView;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
        TextView textView;
        TextView textView2;
        FlowLayout flowLayout;
        String strLJJIII;
        String str;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w4z);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 327));
        }
        C1432020nG9 searchListAdapter = getSearchListAdapter();
        InterfaceC1360980lPZ interfaceC1360980lPZ = new InterfaceC1360980lPZ() { // from class: X.0nGi
            @Override // X.InterfaceC1360980lPZ
            public final void LIZ(Sticker sticker, C1431610nFU c1431610nFU) {
                if (sticker != null) {
                    Integer numLIZ = InterfaceC1432320nGd.LJJIIJ.LIZ(this.LIZ.type);
                    Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
                    sticker.setSearchResultType(numLIZ.intValue());
                    sticker.setSearchId(InterfaceC1432320nGd.LJJIIJZLJL.LIZ(this.LIZ.type));
                }
                LiveStickerDialog liveStickerDialog = this.LIZ;
                C1432250nGW c1432250nGW = liveStickerDialog.adapter;
                if (c1432250nGW != null) {
                    C1432250nGW.LJJIIZ(c1432250nGW, liveStickerDialog.searchTabPosition, sticker, true, 8);
                }
            }
        };
        searchListAdapter.getClass();
        searchListAdapter.j = interfaceC1360980lPZ;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.wqc);
        if (recyclerView != null) {
            recyclerView.setAdapter(getSearchListAdapter());
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.wqc);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new SSGridLayoutManager(getContext(), 5, 1));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.wqc);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view_$_findCachedViewById2, new ATListenerS636S0100000_30(this, 1));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.btn_cancel);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 328));
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.xf_);
        final FlowLayout flowLayout2 = null;
        if (view_$_findCachedViewById4 != null) {
            loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById4, R.id.pyp);
        } else {
            loadingStatusView = null;
        }
        this.searchStatusView = loadingStatusView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3b3e, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 329));
        }
        Context context = getContext();
        if (context != null) {
            liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
            int dimensionPixelSize = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams);
        } else {
            liveDoubleColorBallAnimationView = null;
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.xf_);
        if (view_$_findCachedViewById5 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById5, R.id._28t_res_0x7f0abd89);
        } else {
            textView = null;
        }
        this.searchEmptyResultTextView = textView;
        if (textView != null) {
            C1432410nGm c1432410nGm = this.extraInfo;
            if (c1432410nGm != null && (str = c1432410nGm.LIZ) != null && str.length() != 0) {
                C1432410nGm c1432410nGm2 = this.extraInfo;
                if (c1432410nGm2 != null) {
                    strLJJIII = c1432410nGm2.LIZ;
                } else {
                    strLJJIII = null;
                }
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119620);
            }
            textView.setText(strLJJIII);
        }
        LoadingStatusView loadingStatusView2 = this.searchStatusView;
        if (loadingStatusView2 != null) {
            C07IB c07ibLIZ = C07IB.LIZ(getContext());
            c07ibLIZ.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            c07ibLIZ.LIZIZ = liveDoubleColorBallAnimationView;
            loadingStatusView2.setBuilder(c07ibLIZ);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.xf_);
        if (view_$_findCachedViewById6 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById6, R.id._0c5_res_0x7f0aabe0);
        } else {
            textView2 = null;
        }
        this.searchRecommendText = textView2;
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.xf_);
        if (view_$_findCachedViewById7 != null && (flowLayout = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById7, R.id.e1w)) != null) {
            flowLayout.setItemSpacing(UtilityKotlinExtentionsKt.LJIIJ(12));
            flowLayout.setLineSpacing(UtilityKotlinExtentionsKt.LJIIJ(12));
            flowLayout2 = flowLayout;
        }
        StickerSearchBox stickerSearchBox = (StickerSearchBox) _$_findCachedViewById(R.id.w44);
        if (stickerSearchBox != null) {
            stickerSearchBox.setEditTextOnKeyListener(new View.OnKeyListener() { // from class: X.0nH7
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    String content;
                    if (i != 66) {
                        return false;
                    }
                    StickerSearchBox stickerSearchBox2 = (StickerSearchBox) this.a._$_findCachedViewById(R.id.w44);
                    if (stickerSearchBox2 != null) {
                        content = stickerSearchBox2.getContent();
                    } else {
                        content = null;
                    }
                    if (content != null && content.length() != 0) {
                        LiveStickerDialog liveStickerDialog = this.a;
                        liveStickerDialog.isSearchingWithKeyboard = true;
                        StickerSearchBox stickerSearchBox3 = (StickerSearchBox) liveStickerDialog._$_findCachedViewById(R.id.w44);
                        if (stickerSearchBox3 != null) {
                            stickerSearchBox3.I1();
                        }
                        this.a.hideKeyboard();
                    }
                    return true;
                }
            });
        }
        StickerSearchBox stickerSearchBox2 = (StickerSearchBox) _$_findCachedViewById(R.id.w44);
        if (stickerSearchBox2 != null) {
            stickerSearchBox2.setOnChangeListener(new C1432840nHT() { // from class: X.0nGc
                @Override // X.InterfaceC1280804t1
                public final void LIZJ(String newContent, boolean z, boolean z2) {
                    boolean z3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    LoadingStatusView loadingStatusView3;
                    View view;
                    View view2;
                    View view3;
                    WeakReference<View> weakReference;
                    View view4;
                    StickerSearchBox stickerSearchBox3;
                    C1432020nG9 c1432020nG9;
                    Intrinsics.checkNotNullParameter(newContent, "newContent");
                    C1436560nNT<Boolean> c1436560nNT = InterfaceC1432320nGd.LJJIII;
                    if (c1436560nNT.LIZ(this.LIZ.type).booleanValue()) {
                        c1436560nNT.LIZJ(this.LIZ.type, Boolean.FALSE);
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z) {
                        LoadingStatusView loadingStatusView4 = this.LIZ.searchStatusView;
                        if (loadingStatusView4 != null) {
                            loadingStatusView4.LIZ();
                        }
                        TextView textView3 = this.LIZ.searchEmptyResultTextView;
                        if (textView3 != null) {
                            textView3.setVisibility(8);
                        }
                        View view_$_findCachedViewById8 = this.LIZ._$_findCachedViewById(R.id.wqc);
                        if (view_$_findCachedViewById8 != null) {
                            view_$_findCachedViewById8.setVisibility(4);
                        }
                        ((HashMap) C1428190n9y.LIZJ(this.LIZ.liveEffectScene).LIZ(this.LIZ.type)).clear();
                        HashMap map = (HashMap) ((SparseArray) C1428190n9y.LJFF(this.LIZ.liveEffectScene).LIZ(this.LIZ.type)).get(-1);
                        if (map != null) {
                            map.clear();
                        }
                        HashMap map2 = (HashMap) ((SparseArray) C1428190n9y.LJFF(this.LIZ.liveEffectScene).LIZ(this.LIZ.type)).get(-2);
                        if (map2 != null) {
                            map2.clear();
                        }
                        this.LIZ.getSearchListAdapter().LLLLIL(CollectionsKt__CollectionsKt.emptyList());
                        C1432250nGW c1432250nGW = this.LIZ.adapter;
                        if (c1432250nGW != null && (c1432020nG9 = c1432250nGW.r) != null) {
                            c1432020nG9.LLLLIL(CollectionsKt__CollectionsKt.emptyList());
                        }
                        TextView textView4 = this.LIZ.searchRecommendText;
                        if (textView4 != null) {
                            textView4.setVisibility(0);
                        }
                        FlowLayout flowLayout3 = flowLayout2;
                        if (flowLayout3 != null) {
                            flowLayout3.setVisibility(0);
                        }
                        StickerSearchBox stickerSearchBox4 = (StickerSearchBox) this.LIZ._$_findCachedViewById(R.id.w44);
                        if (stickerSearchBox4 != null) {
                            stickerSearchBox4.E1(true);
                        }
                    } else {
                        LiveStickerDialog liveStickerDialog = this.LIZ;
                        boolean z4 = liveStickerDialog.isSearchingWithKeyboard;
                        if (z4) {
                            liveStickerDialog.isSearchingWithKeyboard = false;
                        }
                        int i = liveStickerDialog.searchIndex + 1;
                        liveStickerDialog.searchIndex = i;
                        TextView textView5 = liveStickerDialog.searchEmptyResultTextView;
                        if (textView5 != null) {
                            textView5.setVisibility(8);
                        }
                        View view_$_findCachedViewById9 = this.LIZ._$_findCachedViewById(R.id.wqc);
                        if (view_$_findCachedViewById9 != null) {
                            view_$_findCachedViewById9.setVisibility(4);
                        }
                        LoadingStatusView loadingStatusView5 = this.LIZ.searchStatusView;
                        if (loadingStatusView5 != null) {
                            loadingStatusView5.LIZLLL();
                        }
                        C1432250nGW c1432250nGW2 = this.LIZ.adapter;
                        if (c1432250nGW2 != null) {
                            WeakReference<View> weakReference2 = c1432250nGW2.f3323t;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                            if (weakReference2 != null && (view3 = weakReference2.get()) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.wqc);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            WeakReference<View> weakReference3 = c1432250nGW2.f3323t;
                            if (weakReference3 != null && (view2 = weakReference3.get()) != null) {
                                loadingStatusView3 = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pyp);
                            } else {
                                loadingStatusView3 = null;
                            }
                            WeakReference<View> weakReference4 = c1432250nGW2.f3323t;
                            if (weakReference4 != null && (view = weakReference4.get()) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._28t_res_0x7f0abd89);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                            }
                            if (loadingStatusView3 != null) {
                                loadingStatusView3.LIZLLL();
                            }
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (z3) {
                            this.LIZ.hideKeyboard();
                            StickerSearchBox stickerSearchBox5 = (StickerSearchBox) this.LIZ._$_findCachedViewById(R.id.w44);
                            if (stickerSearchBox5 != null) {
                                stickerSearchBox5.E1(false);
                            }
                        } else {
                            StickerSearchBox stickerSearchBox6 = (StickerSearchBox) this.LIZ._$_findCachedViewById(R.id.w44);
                            if (stickerSearchBox6 != null) {
                                stickerSearchBox6.E1(true);
                            }
                        }
                        this.LIZ.doSearch(newContent, i, z3, z4, jCurrentTimeMillis);
                        TextView textView6 = this.LIZ.searchRecommendText;
                        if (textView6 != null) {
                            textView6.setVisibility(4);
                        }
                        FlowLayout flowLayout4 = flowLayout2;
                        if (flowLayout4 != null) {
                            flowLayout4.setVisibility(4);
                        }
                    }
                    C1432250nGW c1432250nGW3 = this.LIZ.adapter;
                    if (c1432250nGW3 != null && (weakReference = c1432250nGW3.f3323t) != null && (view4 = weakReference.get()) != null && (stickerSearchBox3 = (StickerSearchBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.w44)) != null) {
                        stickerSearchBox3.D1(newContent);
                    }
                }
            });
        }
    }

    private final void onShow() {
        String name;
        String name2;
        SurfaceView surfaceView;
        updatePerformanceResult();
        if (!C1428340nAD.LIZ(this.liveEffectScene)) {
            MultiAnchorEffectHelper multiAnchorEffectHelper = this.mMultiAnchorEffectHelper;
            if (multiAnchorEffectHelper != null) {
                multiAnchorEffectHelper.LIZIZ();
            }
            if (MultiAnchorEffectHelper.Companion.LJ().booleanValue()) {
                updateLinkageShareView();
            }
        }
        if (LiveEffectSettings.LIVE_EFFECT_FIX_STICKER_PREVIEW_BLACK_SCREEN.getValue().booleanValue() && this.mEnableEffectPreview && !this.isEffectPreviewInit) {
            View view = getView();
            if (view != null && (surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hj8)) != null) {
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(this.type).LIZ().LJJLI(surfaceView);
            }
            this.isEffectPreviewInit = true;
        }
        C1432400nGl c1432400nGl = new C1432400nGl();
        c1432400nGl.LJII = System.currentTimeMillis();
        c1432400nGl.LJ = this.isFirstShow;
        String str = this.panel;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1432400nGl.LIZIZ = str;
        c1432400nGl.LIZLLL = EffectDataFetchType.FetchByCategory;
        this.curTraceInfo = c1432400nGl;
        if (!this.isFirstShow) {
            c1432400nGl.LJIIL = System.currentTimeMillis();
            if (!C1428340nAD.LIZ(this.liveEffectScene)) {
                C1432260nGX.LJIILL("0", c1432400nGl, this.page);
            }
            this.curTraceInfo = null;
        }
        this.shouldDismissWhenPause = false;
        Dialog dialog = getDialog();
        if (dialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        }
        this.isDialogShowing = true;
        Iterator<T> it = this.onStickerViewListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC701040RVb) it.next()).LIZJ(this.panel);
        }
        HashMap map = (HashMap) C1428190n9y.LIZJ(this.liveEffectScene).LIZ(this.type);
        String str2 = "";
        if (!C1428340nAD.LIZ(this.liveEffectScene)) {
            Intrinsics.checkNotNull(map);
            for (Map.Entry entry : map.entrySet()) {
                String strValueOf = String.valueOf(((C1432000nG7) entry.getValue()).LIZ);
                boolean z = ((C1432000nG7) entry.getValue()).LIZIZ;
                int i = ((C1432000nG7) entry.getValue()).LIZJ;
                EffectCategoryModel currentShowingTab = getCurrentShowingTab();
                if (currentShowingTab == null || (name2 = currentShowingTab.getName()) == null) {
                    name2 = "";
                }
                C1432260nGX.LJIIJJI(strValueOf, z, i, name2, this.type, this.page, ((C1432000nG7) entry.getValue()).LIZLLL, ((C1432000nG7) entry.getValue()).LJ, "");
            }
        }
        if (this.isFirstShow) {
            this.isFirstShow = false;
            return;
        }
        if (C1428340nAD.LIZ(this.liveEffectScene)) {
            return;
        }
        EffectCategoryModel currentShowingTab2 = getCurrentShowingTab();
        if (currentShowingTab2 != null && (name = currentShowingTab2.getName()) != null) {
            str2 = name;
        }
        C1432260nGX.LJIIJ(str2, true, this.type, this.page);
    }

    private final void updateRewardStickerDataIfNeed() throws Resources.NotFoundException {
        if (getStickerDataManager().LJII(this.panel) > this.rewardEffectLastUpdateTime) {
            updateFavoriteStickers();
            this.rewardEffectLastUpdateTime = getStickerDataManager().LJII(this.panel);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1195c8);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            int tabPositionByName = getTabPositionByName(strLJJIII);
            if (tabPositionByName >= 0) {
                if (getStickerDataManager().LIZJ(this.panel)) {
                    C1432250nGW c1432250nGW = this.adapter;
                    if (c1432250nGW != null) {
                        List<Effect> effectList = getStickerDataManager().LIZLLL(this.panel);
                        Intrinsics.checkNotNullParameter(effectList, "effectList");
                        if (tabPositionByName >= c1432250nGW.l.size()) {
                            C1484260ocP.LIZIZ("LiveStickerComposerPageAdapterKt", "bind data position out of bounds", false);
                            return;
                        }
                        C1432020nG9 c1432020nG9 = c1432250nGW.l.get(tabPositionByName);
                        if (c1432020nG9 == null) {
                            return;
                        }
                        c1432020nG9.LLLLJI(effectList, null);
                        return;
                    }
                    return;
                }
                ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.y4z);
                if (viewPager != null && viewPager.getCurrentItem() == tabPositionByName) {
                    ViewPager viewPager2 = (ViewPager) _$_findCachedViewById(R.id.y4z);
                    if (viewPager2 != null) {
                        viewPager2.setCurrentItem(this.defaultTabPosition);
                    }
                    C1428190n9y.LIZIZ(this.liveEffectScene).LIZJ(this.type, Integer.valueOf(this.defaultTabPosition));
                }
                this.tabList.remove(tabPositionByName);
                C1432250nGW c1432250nGW2 = this.adapter;
                if (c1432250nGW2 != null) {
                    c1432250nGW2.LJJI(this.tabList, true);
                }
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip = (LiveEffectPagerSlidingTabStrip) _$_findCachedViewById(R.id.zvu);
                if (liveEffectPagerSlidingTabStrip == null) {
                    return;
                }
                liveEffectPagerSlidingTabStrip.LIZIZ();
                return;
            }
            if (!getStickerDataManager().LIZJ(this.panel)) {
                return;
            }
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1195d0);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            int tabPositionByKey = getTabPositionByKey(strLJJIII2);
            if (tabPositionByKey >= 0 && tabPositionByKey < this.tabList.size()) {
                EffectCategoryModel effectCategoryModel = new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f1195c8);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                effectCategoryModel.setName(strLJJIII3);
                String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f1195c9);
                Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                effectCategoryModel.setKey(strLJJIII4);
                this.tabList.add(tabPositionByKey + 1, effectCategoryModel);
            }
            C1432250nGW c1432250nGW3 = this.adapter;
            if (c1432250nGW3 != null) {
                c1432250nGW3.LJJI(this.tabList, true);
            }
            LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip2 = (LiveEffectPagerSlidingTabStrip) _$_findCachedViewById(R.id.zvu);
            if (liveEffectPagerSlidingTabStrip2 == null) {
                return;
            }
            liveEffectPagerSlidingTabStrip2.LIZIZ();
        }
    }

    public final void showLinkageShareGuideView() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.m8u);
        if (imageView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append("p6-webcast.douyinpic.com");
            sb.append("/obj/live-android/ttlive_effect_linkage_share_guide_image_1.png");
            ImageUtil.LJ(imageView, new ImageModel("", CollectionsKt__CollectionsKt.arrayListOf(StringBuilderCache.release(sb))), 0);
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.m8v);
        if (imageView2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append("p6-webcast.douyinpic.com");
            sb2.append("/obj/live-android/ttlive_effect_linkage_share_guide_image_2.png");
            ImageUtil.LJ(imageView2, new ImageModel("", CollectionsKt__CollectionsKt.arrayListOf(StringBuilderCache.release(sb2))), 0);
        }
        ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.m8w);
        if (imageView3 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("https://");
            sb3.append("p6-webcast.douyinpic.com");
            sb3.append("/obj/live-android/ttlive_effect_linkage_share_guide_image_3.png");
            ImageUtil.LJ(imageView3, new ImageModel("", CollectionsKt__CollectionsKt.arrayListOf(StringBuilderCache.release(sb3))), 0);
        }
        boolean zLIZJ = MultiAnchorEffectHelper.Companion.LIZJ();
        TextView textView = (TextView) _$_findCachedViewById(R.id.cpb);
        if (textView != null) {
            if (zLIZJ) {
                textView.setActivated(false);
                textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                textView.setText(R.string.__res_0x7f119618);
            } else {
                textView.setActivated(true);
                textView.setTextColor(-1);
                textView.setText(R.string.__res_0x7f119619);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 322));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ow__res_0x7f0a636d);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 323));
        }
        showLinkageShareGuideViewWithAnimation();
        PluginProperty<Boolean> pluginProperty = InterfaceC1432320nGd.LJJIJLIJ;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        String page = this.page;
        Intrinsics.checkNotNullParameter(page, "page");
        C1432260nGX.LJI("livesdk_multi_live_sticker_instruction_show", page, MapsKt__MapsKt.hashMapOf(TuplesKt.to("connect_type", MultiAnchorEffectHelper.Companion.LIZIZ())));
    }

    public final void loadPanel() throws Resources.NotFoundException, NumberFormatException {
        List<String> listEmptyList;
        String insertTabKey;
        String effect_id;
        String string;
        InsertStickerInfo insertStickerInfo;
        Effect effect;
        C1432250nGW c1432250nGW;
        Effect effect2;
        InsertEffectType insertType;
        C1432250nGW c1432250nGW2;
        String str;
        StickerSearchBox stickerSearchBox;
        C1432250nGW c1432250nGW3;
        C1432250nGW c1432250nGW4;
        if (getContext() == null) {
            return;
        }
        Sticker currentSelectSticker = getCurrentSelectSticker();
        if (currentSelectSticker != null) {
            changeFavoriteViewStatus(currentSelectSticker);
            changeImageSelectorStatus(currentSelectSticker);
            updateUsedSticker(currentSelectSticker);
            if (getEnableAigcSticker() && currentSelectSticker.isAigcSticker()) {
                showAigcTaskPanel(currentSelectSticker);
            }
            if (getEnableNewTipStyle() && currentSelectSticker.getEffectTipsInfo() != null) {
                Sticker.EffectTipsInfo effectTipsInfo = currentSelectSticker.getEffectTipsInfo();
                Intrinsics.checkNotNull(effectTipsInfo);
                showHint(currentSelectSticker, effectTipsInfo, true);
            }
        }
        if (this.adapter == null) {
            Context context = getContext();
            InterfaceC1432340nGf liveStickerComposerPresenter = getLiveStickerComposerPresenter();
            Intrinsics.checkNotNullExpressionValue(liveStickerComposerPresenter, "<get-liveStickerComposerPresenter>(...)");
            C1432250nGW c1432250nGW5 = new C1432250nGW(context, currentSelectSticker, liveStickerComposerPresenter, this.type, this.liveEffectScene, this.panel, this.maxStickerPerPage);
            this.adapter = c1432250nGW5;
            c1432250nGW5.o = new InterfaceC1432830nHS() { // from class: X.0nHK
                @Override // X.InterfaceC1432830nHS
                public final void LIZ(Sticker sticker, Sticker sticker2, int i, C1431610nFU c1431610nFU) {
                    this.LIZ.handleEffectPreview(sticker, sticker2, i, c1431610nFU);
                }
            };
            MultiAnchorEffectHelper multiAnchorEffectHelper = this.mMultiAnchorEffectHelper;
            if (multiAnchorEffectHelper != null && (c1432250nGW4 = this.adapter) != null) {
                ArrayList<Effect> effect3 = multiAnchorEffectHelper.LJFF;
                Intrinsics.checkNotNullParameter(effect3, "effect");
                c1432250nGW4.q.clear();
                c1432250nGW4.q.addAll(effect3);
            }
        }
        C1432410nGm c1432410nGm = this.extraInfo;
        if (c1432410nGm != null && (c1432250nGW3 = this.adapter) != null) {
            c1432250nGW3.v = c1432410nGm;
        }
        C1432410nGm c1432410nGm2 = this.extraInfo;
        if (c1432410nGm2 != null && (str = c1432410nGm2.LIZJ) != null && str.length() > 0 && (stickerSearchBox = (StickerSearchBox) _$_findCachedViewById(R.id.w44)) != null) {
            stickerSearchBox.setSearchHint(str);
        }
        C1432410nGm c1432410nGm3 = this.extraInfo;
        if (c1432410nGm3 == null || (listEmptyList = c1432410nGm3.LIZIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        setRecommendKeyWords(listEmptyList);
        C1432250nGW c1432250nGW6 = this.adapter;
        if (c1432250nGW6 != null) {
            c1432250nGW6.s = new C1432840nHT() { // from class: X.0nH8
                @Override // X.C1432840nHT, X.InterfaceC1280804t1
                public final void LIZLLL() {
                    this.LIZ.showSearchPanel();
                }

                @Override // X.C1432840nHT, X.InterfaceC1280804t1
                public final void LIZIZ() {
                    StickerSearchBox stickerSearchBox2 = (StickerSearchBox) this.LIZ._$_findCachedViewById(R.id.w44);
                    if (stickerSearchBox2 != null) {
                        stickerSearchBox2.I1();
                    }
                }

                @Override // X.C1432840nHT, X.InterfaceC1280804t1
                public final void LJ() {
                    StickerSearchBox stickerSearchBox2 = (StickerSearchBox) this.LIZ._$_findCachedViewById(R.id.w44);
                    if (stickerSearchBox2 != null) {
                        stickerSearchBox2.D1("");
                    }
                    this.LIZ.showSearchPanel();
                }

                @Override // X.InterfaceC1280804t1
                public final void LIZJ(String newContent, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(newContent, "newContent");
                    StickerSearchBox stickerSearchBox2 = (StickerSearchBox) this.LIZ._$_findCachedViewById(R.id.w44);
                    if (stickerSearchBox2 != null) {
                        stickerSearchBox2.D1(newContent);
                    }
                }
            };
        }
        InsertStickerInfo insertStickerInfo2 = this.insertStickerInfo;
        if (insertStickerInfo2 != null && (effect2 = insertStickerInfo2.getEffect()) != null) {
            InsertStickerInfo insertStickerInfo3 = this.insertStickerInfo;
            if (insertStickerInfo3 != null && insertStickerInfo3.LJ && (c1432250nGW2 = this.adapter) != null) {
                c1432250nGW2.p = effect2;
            }
            InsertStickerInfo insertStickerInfo4 = this.insertStickerInfo;
            if (insertStickerInfo4 != null) {
                insertType = insertStickerInfo4.getInsertType();
            } else {
                insertType = null;
            }
            if (insertType == InsertEffectType.Recommend) {
                this.hasInsertRecommendEffect = true;
            }
        }
        C1432250nGW c1432250nGW7 = this.adapter;
        if (c1432250nGW7 != null) {
            c1432250nGW7.x = this.curTraceInfo;
            c1432250nGW7.LJJI(this.tabList, false);
        }
        C1432250nGW c1432250nGW8 = this.adapter;
        if (c1432250nGW8 != null) {
            c1432250nGW8.n = this.enterSourceType;
        }
        if (currentSelectSticker == null && c1432250nGW8 != null) {
            Object objLIZ = C1428190n9y.LIZLLL(this.liveEffectScene).LIZ(this.type);
            Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
            C1432250nGW.LJJIIZ(c1432250nGW8, ((Number) objLIZ).intValue(), null, false, 12);
        }
        InsertStickerInfo insertStickerInfo5 = this.insertStickerInfo;
        if (insertStickerInfo5 == null || (insertTabKey = insertStickerInfo5.getInsertTabKey()) == null) {
            insertTabKey = "";
        }
        int tabPositionByKey = getTabPositionByKey(insertTabKey);
        if (tabPositionByKey < 0) {
            tabPositionByKey = this.defaultTabPosition;
        }
        InsertStickerInfo insertStickerInfo6 = this.insertStickerInfo;
        if (insertStickerInfo6 != null && !insertStickerInfo6.LJ) {
            Effect effect4 = insertStickerInfo6.getEffect();
            if (effect4 != null) {
                effect_id = effect4.getEffect_id();
            } else {
                effect_id = null;
            }
            Sticker sticker = this.currentPreviewSticker;
            if (sticker != null) {
                string = Long.valueOf(sticker.getId()).toString();
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(effect_id, string) && (insertStickerInfo = this.insertStickerInfo) != null && (effect = insertStickerInfo.getEffect()) != null && (c1432250nGW = this.adapter) != null) {
                long j = Long.parseLong(effect.getEffect_id());
                if (c1432250nGW.l.get(tabPositionByKey) == null) {
                    c1432250nGW.y = tabPositionByKey;
                    c1432250nGW.z = j;
                } else {
                    c1432250nGW.l.get(tabPositionByKey).LLLLLL(j, null);
                }
            }
        }
        if (C1428340nAD.LIZ(this.liveEffectScene) && this.defaultTabKey.length() > 0 && (tabPositionByKey = getTabPositionByKey(this.defaultTabKey)) < 0) {
            tabPositionByKey = this.defaultTabPosition;
        }
        LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip = (LiveEffectPagerSlidingTabStrip) _$_findCachedViewById(R.id.zvu);
        if (liveEffectPagerSlidingTabStrip != null) {
            liveEffectPagerSlidingTabStrip.setTextSelectedStyle(1);
            liveEffectPagerSlidingTabStrip.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0nG6
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    boolean z;
                    boolean z2;
                    String name;
                    String name2;
                    int i2 = i;
                    LiveStickerDialog liveStickerDialog = this.a;
                    int i3 = liveStickerDialog.searchTabPosition;
                    Object objLIZ2 = C1428190n9y.LIZIZ(liveStickerDialog.liveEffectScene).LIZ(this.a.type);
                    Intrinsics.checkNotNullExpressionValue(objLIZ2, "getValue(...)");
                    int iMax = Math.max(i3, ((Number) objLIZ2).intValue());
                    boolean z3 = true;
                    if (i2 != this.a.searchTabPosition && Math.abs(iMax - i2) > this.a.offScreenPageLimit) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1436560nNT c1436560nNTLIZIZ = C1428190n9y.LIZIZ(this.a.liveEffectScene);
                    LiveStickerDialog liveStickerDialog2 = this.a;
                    LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = liveStickerDialog2.type;
                    if (liveStickerDialog2.enableSearch && i2 == liveStickerDialog2.searchTabPosition) {
                        i2 = liveStickerDialog2.isSearchPageNormal ? -1 : -2;
                    }
                    c1436560nNTLIZIZ.LIZJ(liveEffectContextFactoryDelegate$Type, Integer.valueOf(i2));
                    HashMap map = (HashMap) C1428190n9y.LIZJ(this.a.liveEffectScene).LIZ(this.a.type);
                    map.clear();
                    SparseArray sparseArray = (SparseArray) C1428190n9y.LJFF(this.a.liveEffectScene).LIZ(this.a.type);
                    Object objLIZ3 = C1428190n9y.LIZIZ(this.a.liveEffectScene).LIZ(this.a.type);
                    Intrinsics.checkNotNullExpressionValue(objLIZ3, "getValue(...)");
                    HashMap map2 = (HashMap) sparseArray.get(((Number) objLIZ3).intValue());
                    if (map2 != null && !map2.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    String str2 = "";
                    if (!z2 && !z && !C1428340nAD.LIZ(this.a.liveEffectScene)) {
                        LiveStickerDialog liveStickerDialog3 = this.a;
                        for (Map.Entry entry : map2.entrySet()) {
                            String str3 = (String) entry.getKey();
                            boolean z4 = ((C1432000nG7) entry.getValue()).LIZIZ;
                            int i4 = ((C1432000nG7) entry.getValue()).LIZJ;
                            EffectCategoryModel currentShowingTab = liveStickerDialog3.getCurrentShowingTab();
                            if (currentShowingTab == null || (name2 = currentShowingTab.getName()) == null) {
                                name2 = "";
                            }
                            C1432260nGX.LJIIJJI(str3, z4, i4, name2, liveStickerDialog3.type, liveStickerDialog3.page, ((C1432000nG7) entry.getValue()).LIZLLL, ((C1432000nG7) entry.getValue()).LJ, "");
                            map.put(String.valueOf(((C1432000nG7) entry.getValue()).LIZ), entry.getValue());
                        }
                    }
                    if (((Boolean) C1428190n9y.LJ(this.a.liveEffectScene).LIZ(this.a.type)).booleanValue()) {
                        C1428190n9y.LJ(this.a.liveEffectScene).LIZJ(this.a.type, Boolean.FALSE);
                    } else {
                        z3 = false;
                    }
                    if (!C1428340nAD.LIZ(this.a.liveEffectScene)) {
                        EffectCategoryModel currentShowingTab2 = this.a.getCurrentShowingTab();
                        if (currentShowingTab2 != null && (name = currentShowingTab2.getName()) != null) {
                            str2 = name;
                        }
                        LiveStickerDialog liveStickerDialog4 = this.a;
                        C1432260nGX.LJIIJ(str2, z3, liveStickerDialog4.type, liveStickerDialog4.page);
                    }
                }
            });
            if (this.enableSearch) {
                liveEffectPagerSlidingTabStrip.f5759J.put(Integer.valueOf(this.searchTabPosition).intValue(), new C0X3O());
            }
            ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.y4z);
            if (viewPager != null) {
                viewPager.setAdapter(this.adapter);
                liveEffectPagerSlidingTabStrip.setViewPager(viewPager);
            }
        }
        if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue()) {
            ViewPager viewPager2 = (ViewPager) _$_findCachedViewById(R.id.y4z);
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(tabPositionByKey);
            }
            C1428190n9y.LIZLLL(this.liveEffectScene).LIZJ(this.type, Integer.valueOf(tabPositionByKey));
        } else {
            ViewPager viewPager3 = (ViewPager) _$_findCachedViewById(R.id.y4z);
            if (viewPager3 != null) {
                viewPager3.setCurrentItem(this.defaultTabPosition);
            }
        }
        showPageRedDot();
    }

    public final void setInsertEffectInfo(InsertStickerInfo insertStickerInfo) {
        this.insertStickerInfo = insertStickerInfo;
    }

    private final void changeImageSelectorStatus(Sticker sticker) {
        List<String> tags;
        if (sticker != null && (tags = sticker.getTags()) != null) {
            tags.contains("background_photo_for_live");
        }
    }

    private final boolean isTabPositionValid(int i) {
        if (i >= 0 && i < this.tabList.size()) {
            return true;
        }
        return false;
    }

    private final void updateUsedSticker(Sticker sticker) {
        if (this.mEnableEffectPreview) {
            this.mEffectPreviewHelper.LIZ = sticker;
        }
    }

    public final void addOnStickerViewListener(InterfaceC701040RVb listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onStickerViewListeners.add(listener);
    }

    private final void changeFavoriteViewStatus(Sticker sticker) {
        StickerFavoriteView stickerFavoriteView = (StickerFavoriteView) _$_findCachedViewById(R.id.ibz);
        if (stickerFavoriteView != null) {
            stickerFavoriteView.LIZ(sticker, getLiveStickerComposerPresenter().K4(sticker, this.panel));
        }
    }

    public final void handleMultiAnchorEffectList(List<? extends Effect> effectList) {
        C1432250nGW c1432250nGW;
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        if (this.isDialogShowing && (c1432250nGW = this.adapter) != null) {
            c1432250nGW.q.clear();
            c1432250nGW.q.addAll(effectList);
            c1432250nGW.LJJIIJ();
        }
    }

    private final String getEffectImgK(String str) {
        try {
            String strLIZ = ((C1432770nHM) GsonHelper.get().fromJson(str, C1432770nHM.class)).LIZ().LIZ();
            if (strLIZ == null) {
                return "";
            }
            return strLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.liv339", "gefimgk", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    private final int getTabPositionByName(String str) {
        Iterator<T> it = this.tabList.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (Intrinsics.areEqual(((EffectCategoryModel) it.next()).getName(), str)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public static final void hide$onHide(LiveStickerDialog liveStickerDialog) {
        LiveEffectScene liveEffectScene = liveStickerDialog.liveEffectScene;
        if (liveEffectScene != LiveEffectScene.GiftMenuPreview && liveEffectScene != LiveEffectScene.GiftMenuLive) {
            liveStickerDialog.shouldDismissWhenPause = true;
            liveStickerDialog.hideKeyboard();
            Dialog dialog = liveStickerDialog.getDialog();
            if (dialog != null) {
                dialog.hide();
            }
            liveStickerDialog.isDialogShowing = false;
            Iterator<T> it = liveStickerDialog.onStickerViewListeners.iterator();
            while (it.hasNext()) {
                ((InterfaceC701040RVb) it.next()).LIZ(liveStickerDialog.panel);
            }
            return;
        }
        liveStickerDialog.dismiss();
    }

    private final void hideAigcTaskPanel(Sticker sticker) {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.adg);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        AigcTaskPanel aigcTaskPanel = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
        if (aigcTaskPanel != null) {
            aigcTaskPanel.setCurrentEffectID(0L);
            aigcTaskPanel.f5783t = null;
            aigcTaskPanel.setVisibility(8);
        }
    }

    private final void showEffectPreviewHint(boolean z) {
        if (z) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id._0_3_res_0x7f0ab14b);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.top_view);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(4);
                return;
            }
            return;
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._0_3_res_0x7f0ab14b);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.top_view);
        if (view_$_findCachedViewById4 == null) {
            return;
        }
        view_$_findCachedViewById4.setVisibility(0);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final int getTabPositionByKey(String str) {
        Iterator<T> it = this.tabList.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (Intrinsics.areEqual(((EffectCategoryModel) it.next()).getKey(), str)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    private final void setRecommendKeyWords(List<String> list) {
        ViewGroup viewGroup;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xf_);
        if (view_$_findCachedViewById != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById, R.id.e1w);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
        } else {
            viewGroup = null;
        }
        for (String str : list) {
            if (getContext() != null && str.length() > 0 && (!StringsKt__StringsKt.isBlank(str))) {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                RecommendKeywordView recommendKeywordView = new RecommendKeywordView(context);
                recommendKeywordView.setKeyword(str);
                recommendKeywordView.setOnClick(new ALambdaS206S1100000_30(this, str, 43));
                if (viewGroup != null) {
                    viewGroup.addView(recommendKeywordView);
                }
            }
        }
    }

    private final void showAigcInstruction(Sticker sticker) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.adh);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/live_aigc_teachingvideo.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById, R.id.wz6);
            if (draweeView != null) {
                draweeView.setController(abstractDraweeControllerBuild);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById, R.id.coo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS17S0200100_2(jCurrentTimeMillis, this, sticker, 1));
            }
        }
    }

    private final void showAigcTaskPanel(Sticker sticker) {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.adg);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        AigcTaskPanel aigcTaskPanel = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
        if (aigcTaskPanel != null) {
            aigcTaskPanel.r = AigcTaskPanelStatus.Default;
            ((ArrayList) aigcTaskPanel.s).clear();
            aigcTaskPanel.v = 0L;
            HorizontalScrollItemSelector keywordSelectorContentView = aigcTaskPanel.getKeywordSelectorContentView();
            if (keywordSelectorContentView != null) {
                ((ArrayList) keywordSelectorContentView.c).clear();
                keywordSelectorContentView.d = -1;
                keywordSelectorContentView.scrollTo(0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(keywordSelectorContentView.getContainerLinearLayout());
            }
            aigcTaskPanel.setCurrentEffectID(sticker.getId());
            aigcTaskPanel.setKeywordList(CollectionsKt___CollectionsKt.toList(sticker.getAigcEffectInfo().getKeywordInfoMap().keySet()));
            updateAigcTaskPanelStatus(sticker);
        }
    }

    public final void changeSelectSticker(Sticker sticker) {
        long id;
        if (this.isFirstShow) {
            return;
        }
        this.mEffectPreviewHelper.LIZ = sticker;
        if (this.isEffectPreViewShowIng) {
            return;
        }
        C1432250nGW c1432250nGW = this.adapter;
        if (c1432250nGW != null) {
            if (sticker != null) {
                id = sticker.getId();
            } else {
                id = 0;
            }
            C1432020nG9 c1432020nG9 = c1432250nGW.r;
            if (c1432020nG9 != null) {
                c1432020nG9.LLLLLLJ(id, sticker, false);
            }
            if (c1432250nGW.i) {
                int size = ((ArrayList) c1432250nGW.w).size();
                for (int i = 0; i < size; i++) {
                    C1432020nG9 c1432020nG92 = c1432250nGW.l.get(i);
                    if (c1432020nG92 != null) {
                        c1432020nG92.LLLLLLJ(id, sticker, true);
                    }
                }
            } else {
                int size2 = ((ArrayList) c1432250nGW.f3322m).size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C1432020nG9 c1432020nG93 = c1432250nGW.l.get(i2);
                    if (c1432020nG93 != null) {
                        c1432020nG93.LLLLLLJ(id, sticker, false);
                    }
                }
            }
            c1432250nGW.d = sticker;
        }
        changeFavoriteViewStatus(sticker);
        if (sticker == null) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.lhr);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
                return;
            }
            return;
        }
        changeImageSelectorStatus(sticker);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View bottomSheetView;
        LiveBottomSheetDialog liveBottomSheetDialog;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        ViewGroup.LayoutParams layoutParams = null;
        if ((dialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog) != null) {
            bottomSheetView = liveBottomSheetDialog.getBottomSheetView();
            if (bottomSheetView != null) {
                layoutParams = bottomSheetView.getLayoutParams();
            }
        } else {
            bottomSheetView = null;
        }
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        if (bottomSheetView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheetView, layoutParams);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            Window window = dialog2.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = C1621630sBy.LJJI();
                attributes.height = C1621630sBy.LJIL();
                window.setAttributes(attributes);
                window.setGravity(80);
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4);
                if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setVisibility(8);
                }
            }
            dialog2.setCanceledOnTouchOutside(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            super.onCreate(r5)
            r2 = 1
            r0 = 2131889104(0x7f120bd0, float:1.9412862E38)
            r4.setStyle(r2, r0)
            X.0nHZ r0 = new X.InterfaceC1461790o2A() { // from class: X.0nHZ
                static {
                    /*
                        X.0nHZ r0 = new X.0nHZ
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0nHZ) X.0nHZ.LIZ X.0nHZ
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1432900nHZ.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1432900nHZ.<init>():void");
                }

                @Override // X.InterfaceC1461790o2A
                public final /* synthetic */ boolean LIZ(int r2) {
                    /*
                        r1 = this;
                        r0 = 1
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1432900nHZ.LIZ(int):boolean");
                }

                @Override // X.InterfaceC1461790o2A
                public final boolean LIZIZ() {
                    /*
                        r1 = this;
                        r0 = 1
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1432900nHZ.LIZIZ():boolean");
                }
            }
            r4.setBottomSheetSlideProcessor(r0)
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r3 = com.bytedance.android.live.effect.base.setting.LiveEffectSettings.LIVE_ENABLE_ANCHOR_EFFECT_PREVIEW
            java.lang.Object r0 = r3.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L37
            java.lang.String r1 = "live_take_detail"
            java.lang.String r0 = r4.page
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L37
            java.util.List<java.lang.Integer> r0 = X.C1431470nFG.LIZJ
            int r0 = r4.scene
            java.util.List<java.lang.Integer> r1 = X.C1431470nFG.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L4d
        L37:
            java.lang.Object r0 = r3.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L73
            com.bytedance.android.live.effect.api.LiveEffectScene r1 = r4.liveEffectScene
            com.bytedance.android.live.effect.api.LiveEffectScene r0 = com.bytedance.android.live.effect.api.LiveEffectScene.GiftMenuPreview
            if (r1 == r0) goto L4d
            com.bytedance.android.live.effect.api.LiveEffectScene r0 = com.bytedance.android.live.effect.api.LiveEffectScene.GiftMenuLive
            if (r1 != r0) goto L73
        L4d:
            r4.mEnableEffectPreview = r2
            r4.updatePerformanceResult()
            java.util.Map<java.lang.String, java.lang.String> r1 = r4.mExtras
            if (r1 == 0) goto L72
            java.lang.String r0 = "room_id"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "anchor_id"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r2 == 0) goto L72
            if (r1 == 0) goto L72
            X.0n9c r0 = r4.mOnMultiAnchorEffectLoadListener
            com.bytedance.android.live.effect.sticker.MultiAnchorEffectHelper r0 = com.bytedance.android.live.effect.sticker.MultiAnchorEffectHelper.Companion.LIZLLL(r0, r2, r1)
            r4.mMultiAnchorEffectHelper = r0
        L72:
            return
        L73:
            r2 = 0
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031 A[PHI: r2
      0x0031: PHI (r2v4 java.lang.String) = (r2v1 java.lang.String), (r2v5 java.lang.String) binds: [B:10:0x002f, B:8:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0037 A[PHI: r2
      0x0037: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:10:0x002f, B:12:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPanelExtra(java.lang.String r13) {
        /*
            r12 = this;
            com.google.gson.Gson r1 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> Ld
            java.lang.Class<X.0nGq> r0 = X.C1432450nGq.class
            java.lang.Object r5 = r1.fromJson(r13, r0)     // Catch: java.lang.Exception -> Ld
            X.0nGq r5 = (X.C1432450nGq) r5     // Catch: java.lang.Exception -> Ld
            goto L22
        Ld:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.ef.st.ui.liv339"
            java.lang.String r0 = "sepanex"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.0nGq r5 = new X.0nGq
            java.lang.String r0 = ""
            r1 = r0
            r0 = r0
            r5.<init>(r0, r1, r0)
        L22:
            X.0nGm r4 = new X.0nGm
            java.lang.String r3 = ""
            if (r5 == 0) goto L2e
            java.lang.String r2 = r5.LIZJ()
            if (r2 != 0) goto L31
        L2e:
            r2 = r3
            if (r5 == 0) goto L37
        L31:
            java.lang.String r6 = r5.LIZIZ()
            if (r6 != 0) goto L38
        L37:
            r6 = r3
        L38:
            java.lang.String r0 = ","
            java.lang.String[] r7 = new java.lang.String[]{r0}
            r8 = 0
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r1 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            if (r5 == 0) goto L4f
            java.lang.String r0 = r5.LIZ()
            if (r0 == 0) goto L4f
            r3 = r0
        L4f:
            r4.<init>(r2, r1, r3)
            r12.extraInfo = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog.setPanelExtra(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateScene(int r4) {
        /*
            r3 = this;
            r3.scene = r4
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r2 = com.bytedance.android.live.effect.base.setting.LiveEffectSettings.LIVE_ENABLE_ANCHOR_EFFECT_PREVIEW
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2a
            java.lang.String r1 = "live_take_detail"
            java.lang.String r0 = r3.page
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2a
            java.util.List<java.lang.Integer> r0 = X.C1431470nFG.LIZJ
            int r0 = r3.scene
            java.util.List<java.lang.Integer> r1 = X.C1431470nFG.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L40
        L2a:
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L44
            com.bytedance.android.live.effect.api.LiveEffectScene r1 = r3.liveEffectScene
            com.bytedance.android.live.effect.api.LiveEffectScene r0 = com.bytedance.android.live.effect.api.LiveEffectScene.GiftMenuPreview
            if (r1 == r0) goto L40
            com.bytedance.android.live.effect.api.LiveEffectScene r0 = com.bytedance.android.live.effect.api.LiveEffectScene.GiftMenuLive
            if (r1 != r0) goto L44
        L40:
            r0 = 1
        L41:
            r3.mEnableEffectPreview = r0
            return
        L44:
            r0 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog.updateScene(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2 A[PHI: r6
      0x00b2: PHI (r6v2 com.bytedance.android.livesdkapi.depend.model.Sticker$EffectTipsInfo) = 
      (r6v0 com.bytedance.android.livesdkapi.depend.model.Sticker$EffectTipsInfo)
      (r6v3 com.bytedance.android.livesdkapi.depend.model.Sticker$EffectTipsInfo)
     binds: [B:20:0x0058, B:18:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void onEffectPreViewHide(boolean r13) {
        /*
            r12 = this;
            com.bytedance.android.live.effect.api.LiveEffectScene r1 = r12.liveEffectScene
            com.bytedance.android.live.effect.api.LiveEffectScene r0 = com.bytedance.android.live.effect.api.LiveEffectScene.GiftMenuPreview
            r5 = 0
            if (r1 != r0) goto Le
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = r12.previewRenderSticker
            if (r0 == 0) goto Le
            r12.renderStickerForGiftMenu(r0, r5)
        Le:
            r2 = 0
            r12.currentPreviewSticker = r2
            io.reactivex.disposables.Disposable r0 = r12.mEffectPreViewDisposable
            if (r0 == 0) goto L18
            r0.dispose()
        L18:
            io.reactivex.disposables.Disposable r0 = r12.mEffectPreViewShowDisposable
            if (r0 == 0) goto L1f
            r0.dispose()
        L1f:
            r12.isEffectPreViewShowIng = r5
            boolean r0 = r12.getEnableNewTipStyle()
            if (r0 == 0) goto Lb4
            java.util.List<java.lang.String> r0 = com.bytedance.android.live.effect.api.LiveEffectContext.LJII
            com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r0 = r12.type
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r0)
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r1 = r0.LIZ()
            java.lang.String r0 = r12.panel
            java.util.List r0 = r1.getCurrentSticker(r0)
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.livesdkapi.depend.model.Sticker r1 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r1
            r12.changeFavoriteViewStatus(r1)
            if (r1 == 0) goto L4a
            com.bytedance.android.livesdkapi.depend.model.Sticker$EffectTipsInfo r6 = r1.getEffectTipsInfo()
            if (r6 != 0) goto Lb2
        L4a:
            com.bytedance.android.livesdkapi.depend.model.Sticker$EffectTipsInfo r6 = new com.bytedance.android.livesdkapi.depend.model.Sticker$EffectTipsInfo
            java.lang.String r7 = ""
            r8 = r7
            r9 = r7
            java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()
            r10 = r7
            r6.<init>(r7, r8, r9, r10, r11)
            if (r1 != 0) goto Lb2
            r0 = 0
        L5b:
            r12.showHint(r1, r6, r0)
        L5e:
            java.util.List<java.lang.String> r0 = com.bytedance.android.live.effect.api.LiveEffectContext.LJII
            com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r0 = r12.type
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r0)
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r4 = r0.LIZ()
            java.lang.String[] r3 = new java.lang.String[r5]
            int[] r1 = new int[r5]
            java.lang.String r0 = ""
            r4.setStickerPaths(r3, r1, r0)
            com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r0 = r12.type
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r0)
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r0 = r0.LIZ()
            r0.LJJLIIIJ()
            r0 = 2131375319(0x7f0a34d7, float:1.8370782E38)
            android.view.View r0 = r12._$_findCachedViewById(r0)
            r1 = 8
            if (r0 == 0) goto L8e
            r0.setVisibility(r1)
        L8e:
            r0 = 2131375322(0x7f0a34da, float:1.8370788E38)
            android.view.View r0 = r12._$_findCachedViewById(r0)
            android.view.SurfaceView r0 = (android.view.SurfaceView) r0
            if (r0 == 0) goto L9c
            r0.setVisibility(r1)
        L9c:
            r0 = 2131375320(0x7f0a34d8, float:1.8370784E38)
            android.view.View r0 = r12._$_findCachedViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            if (r0 == 0) goto Laa
            r0.setVisibility(r1)
        Laa:
            r12.onEffectTryOutFinishClickListener = r2
            if (r13 == 0) goto Lb1
            r12.recoverToOldState()
        Lb1:
            return
        Lb2:
            r0 = 1
            goto L5b
        Lb4:
            r12.showEffectPreviewHint(r5)
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog.onEffectPreViewHide(boolean):void");
    }

    private final void onEffectPreViewShow(Sticker sticker) {
        Disposable disposable = this.mEffectPreViewShowDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableDelay = Observable.just("").delay(300L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableDelay, "delay(...)");
        this.mEffectPreViewShowDisposable = RxUtilKt.LJ(observableDelay).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 809), 364));
        this.isEffectPreViewShowIng = true;
        this.currentPreviewSticker = sticker;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.hj6);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (getEnableNewTipStyle()) {
            if (sticker.getEffectTipsInfo() != null) {
                Sticker.EffectTipsInfo effectTipsInfo = sticker.getEffectTipsInfo();
                Intrinsics.checkNotNull(effectTipsInfo);
                showHint(sticker, effectTipsInfo, true);
                return;
            }
            String hint = sticker.getHint();
            if (hint != null && hint.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("应用后：");
                sb.append(sticker.getHint());
                showHint(sticker, new Sticker.EffectTipsInfo(StringBuilderCache.release(sb), "", "", "", CollectionsKt__CollectionsKt.emptyList()), true);
                return;
            }
            showHint(null, new Sticker.EffectTipsInfo("", "", "", "", CollectionsKt__CollectionsKt.emptyList()), false);
            return;
        }
        String hint2 = sticker.getHint();
        if (hint2 != null && hint2.length() != 0) {
            showEffectPreviewHint(true);
            TextView textView = (TextView) _$_findCachedViewById(R.id._0_4_res_0x7f0ab14c);
            if (textView == null) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("应用后：");
            sb2.append(sticker.getHint());
            textView.setText(StringBuilderCache.release(sb2));
            return;
        }
        showEffectPreviewHint(false);
    }

    private final void showEffectDowngradeView(Sticker sticker) {
        IImageModel iImageModelLJ;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hj5);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        SurfaceView surfaceView = (SurfaceView) _$_findCachedViewById(R.id.hj8);
        if (surfaceView != null) {
            surfaceView.setVisibility(8);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.hj6);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.hj6);
        C1484910odS icon = sticker.getIcon();
        if (icon != null) {
            iImageModelLJ = icon.LJ();
        } else {
            iImageModelLJ = null;
        }
        ImageUtil.LJ(imageView2, iImageModelLJ, 0);
        if (getEnableNewTipStyle()) {
            if (sticker.getEffectTipsInfo() != null) {
                Sticker.EffectTipsInfo effectTipsInfo = sticker.getEffectTipsInfo();
                Intrinsics.checkNotNull(effectTipsInfo);
                showHint(sticker, effectTipsInfo, true);
            } else if (this.liveEffectScene != LiveEffectScene.GiftMenuPreview) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119612);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                showHint(sticker, new Sticker.EffectTipsInfo(strLJJIII, "", "", "", CollectionsKt__CollectionsKt.emptyList()), true);
            }
        } else {
            showEffectPreviewHint(true);
            TextView textView = (TextView) _$_findCachedViewById(R.id._0_4_res_0x7f0ab14c);
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119612));
            }
        }
        this.isEffectPreViewShowIng = true;
        if (this.liveEffectScene == LiveEffectScene.GiftMenuPreview) {
            renderStickerForGiftMenu(sticker, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.String] */
    private final void updateAigcTaskPanelStatus(final Sticker sticker) {
        Object objFirstOrNull;
        final long id = sticker.getId();
        Map mapEmptyMap = (Map) ((LinkedHashMap) getAigcTaskManager().LJII(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(id)))).get(Long.valueOf(id));
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String keyWord = "";
        objectRef.element = "";
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        for (AigcBackgroundImageGenerateTask aigcBackgroundImageGenerateTask : mapEmptyMap.values()) {
            if (aigcBackgroundImageGenerateTask.getStatus() == LiveEffectApi.AigcTaskStatus.FINISH.getValue()) {
                objectRef.element = aigcBackgroundImageGenerateTask.getKeyWord();
                arrayList.clear();
                Iterator<ImageModel> it = aigcBackgroundImageGenerateTask.getImageList().iterator();
                while (it.hasNext()) {
                    List<String> urls = it.next().getUrls();
                    if (urls != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls)) != null) {
                        arrayList.add(objFirstOrNull);
                    }
                }
                z = true;
            } else if (aigcBackgroundImageGenerateTask.getStatus() == LiveEffectApi.AigcTaskStatus.RUNNING.getValue()) {
                keyWord = aigcBackgroundImageGenerateTask.getKeyWord();
                z2 = true;
            }
        }
        if (this.liveEffectScene == LiveEffectScene.Live && (!arrayList.isEmpty()) && ((CharSequence) objectRef.element).length() > 0) {
            setImageListToAigcSticker(getAigcTaskManager().LJI(arrayList), sticker);
            getAigcTaskManager().LJIILJJIL(sticker, (String) objectRef.element, this.page);
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.adu);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        if (z2) {
            AigcTaskPanel aigcTaskPanel = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
            if (aigcTaskPanel != null) {
                aigcTaskPanel.H1(keyWord, false);
            }
        } else if (z) {
            if (getAigcTaskManager().LJIIIIZZ(sticker.getId())) {
                setImageListToAigcSticker(getAigcTaskManager().LJI(arrayList), sticker);
                AigcTaskPanel aigcTaskPanel2 = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
                if (aigcTaskPanel2 != null) {
                    aigcTaskPanel2.E1(true);
                }
                getAigcTaskManager().LJIILJJIL(sticker, (String) objectRef.element, this.page);
            } else {
                AigcTaskPanel aigcTaskPanel3 = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
                if (aigcTaskPanel3 != null) {
                    aigcTaskPanel3.H1((String) objectRef.element, true);
                }
                getAigcTaskManager().LJ(arrayList, new InterfaceC1431290nEy() { // from class: X.0nF8
                    @Override // X.InterfaceC1431290nEy
                    public final void LIZ(List<String> succeedPathList) {
                        Intrinsics.checkNotNullParameter(succeedPathList, "succeedPathList");
                        AigcTaskPanel aigcTaskPanel4 = (AigcTaskPanel) this.LIZ._$_findCachedViewById(R.id.adu);
                        if (aigcTaskPanel4 != null && aigcTaskPanel4.getCurrentEffectID() == sticker.getId()) {
                            if (succeedPathList.isEmpty()) {
                                this.LIZ.onApplyHistoryTaskFail(sticker, objectRef.element);
                                return;
                            }
                            this.LIZ.setImageListToAigcSticker(succeedPathList, sticker);
                            AigcTaskPanel aigcTaskPanel5 = (AigcTaskPanel) this.LIZ._$_findCachedViewById(R.id.adu);
                            if (aigcTaskPanel5 != null) {
                                aigcTaskPanel5.E1(true);
                            }
                            this.LIZ.getAigcTaskManager().LJIILJJIL(sticker, objectRef.element, this.LIZ.page);
                        }
                    }
                });
            }
        } else {
            AigcTaskPanel aigcTaskPanel4 = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
            if (aigcTaskPanel4 != null) {
                aigcTaskPanel4.E1(false);
            }
        }
        C06W0 c06w0 = new C06W0() { // from class: X.0nFE
            @Override // X.C06W0
            public final void LIZIZ() {
                this.hide();
            }

            @Override // X.C06W0
            public final void LIZ(String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                C1432260nGX.LIZJ(sticker, keyword, AigcTaskPanelClickType.ReSelectKeyword, this.page);
            }

            @Override // X.C06W0
            public final void LIZLLL(AigcTaskPanelStatus status) {
                View view_$_findCachedViewById2;
                Intrinsics.checkNotNullParameter(status, "status");
                if (status != AigcTaskPanelStatus.Done && (view_$_findCachedViewById2 = this._$_findCachedViewById(R.id.adg)) != null) {
                    view_$_findCachedViewById2.setVisibility(8);
                }
            }

            @Override // X.C06W0
            public final void LIZJ(final String keyword, AigcTaskPanelClickType clickType) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(clickType, "clickType");
                AigcTaskPanel aigcTaskPanel5 = (AigcTaskPanel) this._$_findCachedViewById(R.id.adu);
                if (aigcTaskPanel5 != null) {
                    aigcTaskPanel5.H1(keyword, true);
                }
                LiveEffectAigcTaskManager aigcTaskManager = this.getAigcTaskManager();
                long j = id;
                String modelPrompt = sticker.getAigcEffectInfo().getModelPrompt(keyword);
                String modelReqKey = sticker.getAigcEffectInfo().getModelReqKey();
                final LiveStickerDialog liveStickerDialog = this;
                final Sticker sticker2 = sticker;
                aigcTaskManager.LIZLLL(j, keyword, modelPrompt, modelReqKey, new InterfaceC788350UpS() { // from class: X.0nF5
                    @Override // X.InterfaceC788350UpS
                    public final void onFail() {
                        AigcTaskPanel aigcTaskPanel6 = (AigcTaskPanel) liveStickerDialog._$_findCachedViewById(R.id.adu);
                        if (aigcTaskPanel6 != null && aigcTaskPanel6.getCurrentEffectID() == sticker2.getId()) {
                            liveStickerDialog.onCommitAigcTaskFinish(sticker2, keyword, CollectionsKt__CollectionsKt.emptyList());
                        }
                    }

                    @Override // X.InterfaceC788350UpS
                    public final void LIZ(AigcBackgroundImageGenerateTask task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                        AigcTaskPanel aigcTaskPanel6 = (AigcTaskPanel) liveStickerDialog._$_findCachedViewById(R.id.adu);
                        if (aigcTaskPanel6 != null && aigcTaskPanel6.getCurrentEffectID() == sticker2.getId()) {
                            LiveEffectAigcTaskManager aigcTaskManager2 = liveStickerDialog.getAigcTaskManager();
                            long taskID = task.getTaskID();
                            final LiveStickerDialog liveStickerDialog2 = liveStickerDialog;
                            final Sticker sticker3 = sticker2;
                            final String str = keyword;
                            aigcTaskManager2.LIZ(taskID, new InterfaceC788330UpQ() { // from class: X.0nF3
                                @Override // X.InterfaceC788330UpQ
                                public final void LIZ(AigcBackgroundImageGenerateTask task2) {
                                    Object objFirstOrNull2;
                                    Intrinsics.checkNotNullParameter(task2, "task");
                                    if (task2.getStatus() == LiveEffectApi.AigcTaskStatus.FINISH.getValue()) {
                                        LiveEffectAigcTaskManager aigcTaskManager3 = liveStickerDialog2.getAigcTaskManager();
                                        long taskID2 = task2.getTaskID();
                                        aigcTaskManager3.getClass();
                                        List list = (List) ((LinkedHashMap) aigcTaskManager3.LIZJ).get(Long.valueOf(taskID2));
                                        if (list != null) {
                                            list.remove(this);
                                        }
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator<ImageModel> it2 = task2.getImageList().iterator();
                                        while (it2.hasNext()) {
                                            List<String> urls2 = it2.next().getUrls();
                                            if (urls2 != null && (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls2)) != null) {
                                                arrayList2.add(objFirstOrNull2);
                                            }
                                        }
                                        LiveEffectAigcTaskManager aigcTaskManager4 = liveStickerDialog2.getAigcTaskManager();
                                        final LiveStickerDialog liveStickerDialog3 = liveStickerDialog2;
                                        final Sticker sticker4 = sticker3;
                                        final String str2 = str;
                                        aigcTaskManager4.LJ(arrayList2, new InterfaceC1431290nEy() { // from class: X.0nF4
                                            @Override // X.InterfaceC1431290nEy
                                            public final void LIZ(List<String> succeedPathList) {
                                                Intrinsics.checkNotNullParameter(succeedPathList, "succeedPathList");
                                                liveStickerDialog3.onCommitAigcTaskFinish(sticker4, str2, succeedPathList);
                                            }
                                        });
                                    }
                                }
                            });
                        }
                    }
                });
                C1432260nGX.LIZJ(sticker, keyword, clickType, this.page);
            }
        };
        this.aigcTaskPanelListener = c06w0;
        AigcTaskPanel aigcTaskPanel5 = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
        if (aigcTaskPanel5 != null) {
            aigcTaskPanel5.setListener(c06w0);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
        onShow();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.showNow(manager, str);
        onShow();
    }

    private final void showBubbleView(final View view, final Function0<Unit> function0) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveStickerDialog_showBubbleView");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0O9m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveStickerDialog liveStickerDialog = this.a;
                if (!liveStickerDialog.isDialogShowing) {
                    return;
                }
                View viewInflate = LayoutInflater.from(liveStickerDialog.getContext()).inflate(R.layout.__res_0x7f0d3b08, (ViewGroup) null);
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    LiveStickerDialog liveStickerDialog2 = this.a;
                    final Function0<Unit> function02 = function0;
                    View view2 = view;
                    PopOver.Builder builder = new PopOver.Builder(activity);
                    builder.LJI = false;
                    Intrinsics.checkNotNull(viewInflate);
                    builder.setView(viewInflate);
                    builder.setOnClickListener(new PopOver.OnBubbleClickListener() { // from class: X.0O9r
                        @Override // com.bytedance.android.uicomponent.popover.PopOver.OnBubbleClickListener
                        public final void clickBubble() {
                            function02.invoke();
                        }
                    });
                    builder.LJFF = 5000L;
                    builder.setAnimTime(0L);
                    builder.setYOffset((int) C1752906my.LIZ(liveStickerDialog2.getContext(), 2.0f));
                    builder.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44");
                    builder.setUseTopV1(true);
                    builder.LIZ().show(view2, 48, C1752906my.LIZ(liveStickerDialog2.getContext(), 40.0f), -((int) C1752906my.LIZ(liveStickerDialog2.getContext(), 191.0f)));
                }
            }
        }, 200L);
    }

    public final void hideAigcInstruction(Sticker sticker, long j) {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.adh);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(4);
        }
        C1432260nGX.LIZLLL(sticker, System.currentTimeMillis() - j, this.page);
    }

    public final void sendInteractionEffectMessage(String str, String str2) {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.type).LIZ().LLJILLL(new C638600OuV(40, 102, 1000000, str), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, str2);
    }

    public final String appendParams(String str, Sticker sticker) {
        String effectId;
        if (str.length() == 0) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        String resourceId = null;
        if (sticker != null) {
            effectId = sticker.getEffectId();
        } else {
            effectId = null;
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("effect_id", effectId);
        if (sticker != null) {
            resourceId = sticker.getResourceId();
        }
        String string = builderAppendQueryParameter.appendQueryParameter("resource_id", resourceId).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void onApplyHistoryTaskFail(Sticker sticker, String str) {
        AigcTaskPanel aigcTaskPanel = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
        if (aigcTaskPanel != null && aigcTaskPanel.getCurrentEffectID() == sticker.getId()) {
            AigcTaskPanel aigcTaskPanel2 = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
            if (aigcTaskPanel2 != null) {
                aigcTaskPanel2.D1(str);
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.adg);
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1195bd));
                textView.setVisibility(0);
            }
        }
    }

    public final void setImageListToAigcSticker(List<String> list, Sticker sticker) {
        int i = 0;
        for (String str : list) {
            i++;
            List<String> list2 = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.type).LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("amgOnly_live_bg_");
            sb.append(i);
            iLiveEffectComposerManagerLIZ.LLLLZLLIL(StringBuilderCache.release(sb), str);
        }
    }

    public final void setPixelLoopData(List<Pair<String, Boolean>> dataList, int i) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList();
        for (Pair<String, Boolean> pair : dataList) {
            pair.getFirst();
            pair.getSecond().booleanValue();
            arrayList.add(new Object() { // from class: X.0nHb
            });
        }
    }

    private final void renderStickerForGiftMenu(Sticker sticker, boolean z) {
        Sticker sticker2;
        if (z) {
            this.previewRenderSticker = sticker;
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.type).LIZ().removeCurrentPanelSticker(this.panel, "renderStickerForGiftMenu");
            C1435400nLb.LIZ(this.type).LIZ().addCurrentSticker(this.panel, sticker, "renderStickerForGiftMenu");
            return;
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.type).LIZ().removeCurrentSticker(this.panel, sticker, "renderStickerForGiftMenu");
        Sticker sticker3 = this.injectSelectSticker;
        if ((sticker3 == null || sticker3.getId() != sticker.getId()) && (sticker2 = this.injectSelectSticker) != null) {
            C1435400nLb.LIZ(this.type).LIZ().addCurrentSticker(this.panel, sticker2, "renderStickerForGiftMenu");
        }
        this.previewRenderSticker = this.injectSelectSticker;
    }

    public final void showRepelDialog(Context context, Function0<Unit> function0) {
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_conflict_popup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "show")), IRoom.class);
        C0BVD.LIZ().getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJJI = false;
        c297850BfA.LIZLLL = "当前已佩戴其他特效，是否替换为当前特效？";
        builder.LIZJ(1, "稍后再说", new DialogInterface.OnClickListener() { // from class: X.0nHR
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZJ(0, "确认", new ACListenerS554S0100000_30(function0, 52));
        builder.LIZLLL(1, false);
        builder.LIZLLL(0, true);
        builder.LJII();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b07, viewGroup, false);
    }

    public void com_bytedance_android_live_effect_sticker_ui_LiveStickerDialog_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        if (i == 50003 && i2 == -1) {
            if (intent != null) {
                data = intent.getData();
            } else {
                data = null;
            }
            String strValueOf = String.valueOf(data);
            Context context = getContext();
            if (context != null) {
                C542880LAt.LIZIZ(context, strValueOf, C542880LAt.LIZ, AFLambdaS388S0000000_30.get$arr$(184));
            }
        }
    }

    private final boolean onInteractStickerSelectChange(Sticker sticker, Sticker sticker2, boolean z) {
        long jLongValue;
        String str;
        Long longOrNull;
        LiveEffectScene liveEffectScene = this.liveEffectScene;
        if (liveEffectScene == LiveEffectScene.Preview) {
            if (sticker2 != null && sticker2.isInteractSticker()) {
                getCommonInteractStickerManager().LIZLLL(sticker2, new InterfaceC1423380n2D() { // from class: X.0n4c
                    @Override // X.InterfaceC1423380n2D
                    public final void onFail() {
                        ToastUtil.centerToast(R.string.__res_0x7f1195de);
                    }

                    @Override // X.InterfaceC1423380n2D
                    public final void onInfo(String info) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        this.LIZ.sendInteractionEffectMessage(info, "LiveStickerDialog_onStickerSelectChange_onInteractInfoUpdate_preview");
                    }
                });
            }
        } else if (liveEffectScene == LiveEffectScene.Live) {
            if (sticker2 == null) {
                if (sticker != null && sticker.isInteractSticker()) {
                    getCommonInteractStickerManager().LIZIZ(sticker);
                    return true;
                }
            } else if (sticker2.isInteractSticker()) {
                InterfaceC1423430n2I commonInteractStickerManager = getCommonInteractStickerManager();
                Map<String, String> map = this.mExtras;
                if (map != null && (str = map.get("room_id")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                commonInteractStickerManager.LIZ(sticker2, jLongValue, new InterfaceC1423370n2C() { // from class: X.0nHJ
                    @Override // X.InterfaceC1423370n2C
                    public final void onFail() {
                        ToastUtil.centerToast(R.string.__res_0x7f1195de);
                    }

                    @Override // X.InterfaceC1423370n2C
                    public final void onSuccess(String cacheInfo) {
                        Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
                        if (cacheInfo.length() > 0) {
                            this.LIZ.sendInteractionEffectMessage(cacheInfo, "LiveStickerDialog_onStickerSelectChange_onInteractInfoUpdate_live_onInteractStickerInUse");
                        }
                    }
                }, true);
                return true;
            }
        }
        return true;
    }

    public final void onCommitAigcTaskFinish(Sticker sticker, String str, List<String> list) {
        String strRelease;
        AigcTaskPanel aigcTaskPanel = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
        if (aigcTaskPanel != null && aigcTaskPanel.getCurrentEffectID() == sticker.getId()) {
            setImageListToAigcSticker(list, sticker);
            AigcTaskPanel aigcTaskPanel2 = (AigcTaskPanel) _$_findCachedViewById(R.id.adu);
            if (aigcTaskPanel2 != null) {
                aigcTaskPanel2.D1(str);
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.adg);
            if (textView != null) {
                if (list.isEmpty()) {
                    strRelease = C1621630sBy.LJJIII(R.string.__res_0x7f1195ba);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f1195bb));
                    sb.append(list.size());
                    sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f1195bc));
                    strRelease = StringBuilderCache.release(sb);
                }
                textView.setText(strRelease);
                textView.setVisibility(0);
            }
            if (!list.isEmpty()) {
                C1432260nGX.LJ(sticker, str, this.page);
            }
        }
    }

    private final void showHint(Sticker sticker, Sticker.EffectTipsInfo effectTipsInfo, boolean z) {
        String str;
        int i;
        ViewGroup.LayoutParams layoutParams = null;
        if ((!z || C1428340nAD.LIZ(this.liveEffectScene)) && effectTipsInfo.getTipText().length() <= 0) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.ds6);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.y4z);
            if (view_$_findCachedViewById2 != null && (layoutParams = view_$_findCachedViewById2.getLayoutParams()) != null) {
                layoutParams.height = C1621630sBy.LIZJ(273.0f);
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.y4z);
            if (view_$_findCachedViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById3, layoutParams);
                return;
            }
            return;
        }
        if (C1428340nAD.LIZIZ(this.liveEffectScene)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1432260nGX.LJFF(sticker, "show", str);
        TextView textView = (TextView) _$_findCachedViewById(R.id._0k0_res_0x7f0aad20);
        if (textView != null) {
            textView.setText(effectTipsInfo.getTipText());
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id._0ky_res_0x7f0aad1e);
        if (imageView != null) {
            if (!(!effectTipsInfo.getSubTipList().isEmpty()) && effectTipsInfo.getTipText().length() <= 0) {
                i = 4;
            } else {
                i = 0;
            }
            imageView.setVisibility(i);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.ds6);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS30S0300000_30(effectTipsInfo, this, sticker, 4));
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.ds6);
        if (view_$_findCachedViewById5 != null) {
            view_$_findCachedViewById5.setVisibility(0);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.y4z);
        if (view_$_findCachedViewById6 != null && (layoutParams = view_$_findCachedViewById6.getLayoutParams()) != null) {
            layoutParams.height = C1621630sBy.LIZJ(238.0f);
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.y4z);
        if (view_$_findCachedViewById7 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById7, layoutParams);
    }

    public final void showStickerDialog(FragmentManager manager, String str, InsertStickerInfo insertStickerInfo) {
        String string;
        C1432250nGW c1432250nGW;
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue()) {
            showNow(manager, str);
            return;
        }
        boolean z = !this.isFirstShow;
        if (!z) {
            this.insertStickerInfo = insertStickerInfo;
        } else {
            updateRewardStickerDataIfNeed();
        }
        if (!this.isDialogShowing) {
            showNow(manager, str);
        }
        if (z && insertStickerInfo != null) {
            int tabPositionByKey = getTabPositionByKey(insertStickerInfo.getInsertTabKey());
            Effect effect = insertStickerInfo.getEffect();
            if (tabPositionByKey >= 0 && tabPositionByKey < this.tabList.size()) {
                if (effect != null) {
                    if (insertStickerInfo.LJ) {
                        C1432250nGW c1432250nGW2 = this.adapter;
                        if (c1432250nGW2 != null) {
                            c1432250nGW2.p = effect;
                        }
                    } else {
                        Sticker sticker = this.currentPreviewSticker;
                        if (sticker != null) {
                            string = Long.valueOf(sticker.getId()).toString();
                        } else {
                            string = null;
                        }
                        if (!Intrinsics.areEqual(string, effect.getEffect_id()) && (c1432250nGW = this.adapter) != null) {
                            long j = Long.parseLong(effect.getEffect_id());
                            if (c1432250nGW.l.get(tabPositionByKey) == null) {
                                c1432250nGW.y = tabPositionByKey;
                                c1432250nGW.z = j;
                            } else {
                                c1432250nGW.l.get(tabPositionByKey).LLLLLL(j, null);
                            }
                        }
                    }
                }
                ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.y4z);
                if (viewPager != null) {
                    viewPager.setCurrentItem(tabPositionByKey);
                }
                C1428190n9y.LIZLLL(this.liveEffectScene).LIZJ(this.type, Integer.valueOf(tabPositionByKey));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void onStickerSelectChange(com.bytedance.android.livesdkapi.depend.model.Sticker r23, com.bytedance.android.livesdkapi.depend.model.Sticker r24, X.C1431610nFU r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog.onStickerSelectChange(com.bytedance.android.livesdkapi.depend.model.Sticker, com.bytedance.android.livesdkapi.depend.model.Sticker, X.0nFU, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleEffectPreview(final com.bytedance.android.livesdkapi.depend.model.Sticker r19, final com.bytedance.android.livesdkapi.depend.model.Sticker r20, final int r21, final X.C1431610nFU r22) {
        /*
            Method dump skipped, instructions count: 775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog.handleEffectPreview(com.bytedance.android.livesdkapi.depend.model.Sticker, com.bytedance.android.livesdkapi.depend.model.Sticker, int, X.0nFU):void");
    }

    public final void applyStickerChange(int i, Sticker sticker, Sticker sticker2, C1431610nFU c1431610nFU, boolean z) {
        C1431470nFG c1431470nFG = this.mEffectPreviewHelper;
        c1431470nFG.LIZIZ = i;
        c1431470nFG.LIZ = sticker;
        onEffectPreViewHide(false);
        onStickerSelectChange(sticker2, sticker, c1431610nFU, z);
        if (C1428340nAD.LIZ(this.liveEffectScene)) {
            dismiss();
        }
    }

    public final void doSearch(final String str, final int i, final boolean z, final boolean z2, final long j) {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.type).LIZLLL().searchEffects("0", str, this.searchCount, 0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", this.panel)), new ISearchEffectListenerV2() { // from class: X.0nGe
            @Override // com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2
            public final void onFail(ExceptionResult exceptionResult) {
                WeakReference<View> weakReference;
                View view;
                LoadingStatusView loadingStatusView;
                Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                LoadingStatusView loadingStatusView2 = this.LIZ.searchStatusView;
                if (loadingStatusView2 != null) {
                    loadingStatusView2.LIZJ();
                }
                C1432250nGW c1432250nGW = this.LIZ.adapter;
                if (c1432250nGW != null && (weakReference = c1432250nGW.f3323t) != null && (view = weakReference.get()) != null && (loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pyp)) != null) {
                    loadingStatusView.LIZJ();
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(SearchEffectResponseV2 searchEffectResponseV2) {
                final boolean zAreEqual;
                String search_id;
                int i2;
                List<Effect> listEmptyList;
                List<Effect> listEmptyList2;
                List<Effect> listEmptyList3;
                final RecyclerView recyclerView;
                final LoadingStatusView loadingStatusView;
                final TextView textView;
                final TextView textView2;
                C1432020nG9 c1432020nG9;
                View view;
                View view2;
                View view3;
                View view4;
                View view5;
                SearchEffectResponseV2 searchEffectResponseV22 = searchEffectResponseV2;
                Intrinsics.checkNotNullParameter(searchEffectResponseV22, "searchEffectResponseV2");
                TextView textView3 = this.LIZ.searchRecommendText;
                final boolean z3 = true;
                if (textView3 != null && textView3.getVisibility() == 4 && i == this.LIZ.searchIndex) {
                    SearchEffectModel data = searchEffectResponseV22.getData();
                    if (data != null) {
                        zAreEqual = Intrinsics.areEqual(data.getUse_hot(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    SearchEffectModel data2 = searchEffectResponseV22.getData();
                    if (data2 == null || (search_id = data2.getSearch_id()) == null) {
                        search_id = "";
                    }
                    if (z) {
                        i2 = 2;
                    } else if (zAreEqual) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    InterfaceC1432320nGd.LJJIIJZLJL.LIZJ(this.LIZ.type, search_id);
                    InterfaceC1432320nGd.LJJIIJ.LIZJ(this.LIZ.type, Integer.valueOf(i2));
                    ((HashMap) C1428190n9y.LIZJ(this.LIZ.liveEffectScene).LIZ(this.LIZ.type)).clear();
                    C1432260nGX.LJIIIIZZ(System.currentTimeMillis() - j, search_id, z, str, this.LIZ.page, zAreEqual);
                    C1432250nGW c1432250nGW = this.LIZ.adapter;
                    if (c1432250nGW != null) {
                        SearchEffectModel data3 = searchEffectResponseV22.getData();
                        final FlowLayout flowLayout = null;
                        if (data3 != null) {
                            listEmptyList3 = data3.getEffectList();
                        } else {
                            listEmptyList3 = null;
                        }
                        boolean z4 = z2;
                        WeakReference<View> weakReference = c1432250nGW.f3323t;
                        if (weakReference != null && (view5 = weakReference.get()) != null) {
                            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.wqc);
                        } else {
                            recyclerView = null;
                        }
                        WeakReference<View> weakReference2 = c1432250nGW.f3323t;
                        if (weakReference2 != null && (view4 = weakReference2.get()) != null) {
                            loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.pyp);
                        } else {
                            loadingStatusView = null;
                        }
                        WeakReference<View> weakReference3 = c1432250nGW.f3323t;
                        if (weakReference3 != null && (view3 = weakReference3.get()) != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._28t_res_0x7f0abd89);
                        } else {
                            textView = null;
                        }
                        WeakReference<View> weakReference4 = c1432250nGW.f3323t;
                        if (weakReference4 != null && (view2 = weakReference4.get()) != null) {
                            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0c5_res_0x7f0aabe0);
                        } else {
                            textView2 = null;
                        }
                        WeakReference<View> weakReference5 = c1432250nGW.f3323t;
                        if (weakReference5 != null && (view = weakReference5.get()) != null) {
                            flowLayout = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e1w);
                        }
                        if (z4 || !zAreEqual) {
                            z3 = false;
                        }
                        if (listEmptyList3 != null && (c1432020nG9 = c1432250nGW.r) != null) {
                            if (z3) {
                                listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            c1432020nG9.LLLLJI(listEmptyList3, new InterfaceC1372780lib() { // from class: X.0nHE
                                @Override // X.InterfaceC1372780lib
                                public final void LIZ() {
                                    int i3 = 8;
                                    if (z3) {
                                        RecyclerView recyclerView2 = recyclerView;
                                        if (recyclerView2 != null) {
                                            recyclerView2.setVisibility(4);
                                        }
                                        TextView textView4 = textView2;
                                        if (textView4 != null) {
                                            textView4.setVisibility(0);
                                        }
                                        FlowLayout flowLayout2 = flowLayout;
                                        if (flowLayout2 != null) {
                                            flowLayout2.setVisibility(0);
                                        }
                                        TextView textView5 = textView;
                                        if (textView5 != null) {
                                            textView5.setVisibility(8);
                                        }
                                    } else {
                                        RecyclerView recyclerView3 = recyclerView;
                                        if (recyclerView3 != null) {
                                            recyclerView3.setVisibility(0);
                                        }
                                        TextView textView6 = textView;
                                        if (textView6 != null) {
                                            if (zAreEqual) {
                                                i3 = 0;
                                            }
                                            textView6.setVisibility(i3);
                                        }
                                    }
                                    LoadingStatusView loadingStatusView2 = loadingStatusView;
                                    if (loadingStatusView2 != null) {
                                        loadingStatusView2.LIZ();
                                    }
                                }
                            });
                        }
                    }
                    if (zAreEqual) {
                        if (z2) {
                            C1432020nG9 searchListAdapter = this.LIZ.getSearchListAdapter();
                            SearchEffectModel data4 = searchEffectResponseV22.getData();
                            if (data4 == null || (listEmptyList2 = data4.getEffectList()) == null) {
                                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            final LiveStickerDialog liveStickerDialog = this.LIZ;
                            searchListAdapter.LLLLJI(listEmptyList2, new InterfaceC1372780lib() { // from class: X.0nGs
                                @Override // X.InterfaceC1372780lib
                                public final void LIZ() {
                                    LoadingStatusView loadingStatusView2 = liveStickerDialog.searchStatusView;
                                    if (loadingStatusView2 != null) {
                                        loadingStatusView2.LIZ();
                                    }
                                    RecyclerView recyclerView2 = (RecyclerView) liveStickerDialog._$_findCachedViewById(R.id.wqc);
                                    if (recyclerView2 != null) {
                                        recyclerView2.scrollToPosition(0);
                                    }
                                    View view_$_findCachedViewById = liveStickerDialog._$_findCachedViewById(R.id.wqc);
                                    if (view_$_findCachedViewById != null) {
                                        view_$_findCachedViewById.setVisibility(0);
                                    }
                                    TextView textView4 = liveStickerDialog.searchEmptyResultTextView;
                                    if (textView4 != null) {
                                        textView4.setVisibility(0);
                                    }
                                }
                            });
                            return;
                        }
                        C1432020nG9 searchListAdapter2 = this.LIZ.getSearchListAdapter();
                        List<? extends Effect> listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
                        final LiveStickerDialog liveStickerDialog2 = this.LIZ;
                        searchListAdapter2.LLLLJI(listEmptyList4, new InterfaceC1372780lib() { // from class: X.0nHG
                            @Override // X.InterfaceC1372780lib
                            public final void LIZ() {
                                LoadingStatusView loadingStatusView2 = liveStickerDialog2.searchStatusView;
                                if (loadingStatusView2 != null) {
                                    loadingStatusView2.LIZ();
                                }
                                View view_$_findCachedViewById = liveStickerDialog2._$_findCachedViewById(R.id.wqc);
                                if (view_$_findCachedViewById != null) {
                                    view_$_findCachedViewById.setVisibility(0);
                                }
                            }
                        });
                        return;
                    }
                    C1432020nG9 searchListAdapter3 = this.LIZ.getSearchListAdapter();
                    SearchEffectModel data5 = searchEffectResponseV22.getData();
                    if (data5 == null || (listEmptyList = data5.getEffectList()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    final LiveStickerDialog liveStickerDialog3 = this.LIZ;
                    searchListAdapter3.LLLLJI(listEmptyList, new InterfaceC1372780lib() { // from class: X.0nH9
                        @Override // X.InterfaceC1372780lib
                        public final void LIZ() {
                            LoadingStatusView loadingStatusView2 = liveStickerDialog3.searchStatusView;
                            if (loadingStatusView2 != null) {
                                loadingStatusView2.LIZ();
                            }
                            RecyclerView recyclerView2 = (RecyclerView) liveStickerDialog3._$_findCachedViewById(R.id.wqc);
                            if (recyclerView2 != null) {
                                recyclerView2.scrollToPosition(0);
                            }
                            View view_$_findCachedViewById = liveStickerDialog3._$_findCachedViewById(R.id.wqc);
                            if (view_$_findCachedViewById != null) {
                                view_$_findCachedViewById.setVisibility(0);
                            }
                        }
                    });
                }
            }
        });
    }

    private final boolean onAigcStickerSelectChange(Sticker sticker, Sticker sticker2, C1431610nFU c1431610nFU, boolean z, HashMap<String, String> map) {
        if (sticker2 == null) {
            if (sticker != null && sticker.isAigcSticker()) {
                clearAigcStickerRenderCache();
                hideAigcTaskPanel(sticker);
                return true;
            }
            return true;
        }
        if (sticker2.isAigcSticker()) {
            clearAigcStickerRenderCache();
            HashMap<String, String> map2 = new HashMap<>();
            if (sticker != null) {
                map2.put("block_update_effect_status_when_remove", ProfileManager.VERSION);
            }
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.type).LIZ().LLLLLLL(this.panel, "LiveStickerDialog_onSelectChange_enableAigcSticker", map2);
            C1435400nLb.LIZ(this.type).LIZ().LLLZZIL(this.panel, sticker2, "LiveStickerDialog_onSelectChange_enableAigcSticker", map, c1431610nFU, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
            C1436560nNT<Boolean> c1436560nNT = InterfaceC1432320nGd.LJJJJLI;
            if (!c1436560nNT.LIZ(this.type).booleanValue() && Intrinsics.areEqual(this.page, "live_take_page")) {
                c1436560nNT.LIZJ(this.type, Boolean.TRUE);
                showAigcInstruction(sticker2);
            }
            showAigcTaskPanel(sticker2);
            return false;
        }
        clearAigcStickerRenderCache();
        hideAigcTaskPanel(sticker2);
        return true;
    }
}
