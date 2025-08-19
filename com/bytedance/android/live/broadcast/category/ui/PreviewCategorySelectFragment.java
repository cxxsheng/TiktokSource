package com.bytedance.android.live.broadcast.category.ui;

import X.C079A;
import X.C0C7G;
import X.C1445270nbW;
import X.C1445550nby;
import X.C1445560nbz;
import X.C1445580nc1;
import X.C1448600ngt;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC1485280oe3;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySelectFragment;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewCategorySelectFragment extends LiveDialogFragment {
    public boolean hasReport;
    public long resumeTimestampMs;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy mLiveMode$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 105));
    public final Lazy mCategoryScene$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 103));
    public final Lazy mCategoryViewModel$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 34));
    public final Lazy mPreviewWidgetContext$delegate = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(117));
    public final Lazy mInstalledAppsManager$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 104));
    public Long selectedCategoryId = 0L;
    public boolean isFromPreview = true;
    public final Lazy mRecentPanelClickListener$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 35));
    public final C1445550nby mPagerAdapter = new C1445550nby(this);

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/category/ui/PreviewCategorySelectFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PreviewCategorySelectFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void onNotifyDataChanged() {
        this.mPagerAdapter.notifyDataSetChanged();
    }

    private final View.OnClickListener getMRecentPanelClickListener() {
        return (View.OnClickListener) this.mRecentPanelClickListener$delegate.getValue();
    }

    public final CategoryScene getMCategoryScene() {
        return (CategoryScene) this.mCategoryScene$delegate.getValue();
    }

    public final PreviewCategoryViewModel getMCategoryViewModel() {
        return (PreviewCategoryViewModel) this.mCategoryViewModel$delegate.getValue();
    }

    public final C1448600ngt getMInstalledAppsManager() {
        return (C1448600ngt) this.mInstalledAppsManager$delegate.getValue();
    }

    public final LiveMode getMLiveMode() {
        return (LiveMode) this.mLiveMode$delegate.getValue();
    }

    public final PreviewWidgetContext getMPreviewWidgetContext() {
        return (PreviewWidgetContext) this.mPreviewWidgetContext$delegate.getValue();
    }

    private final void updateEnterFrom() {
        LiveMode mLiveMode = getMLiveMode();
        if (mLiveMode != null) {
            String strLIZIZ = C1445270nbW.LIZIZ(mLiveMode);
            if (!TextUtils.isEmpty(strLIZIZ)) {
                ((LiveData) getMCategoryViewModel().d.getValue()).postValue(strLIZIZ);
            }
        }
    }

    private final void addViewLayoutObserver() {
        View view_$_findCachedViewById;
        ViewTreeObserver viewTreeObserver;
        LiveMode mLiveMode = getMLiveMode();
        C1445560nbz c1445560nbz = C1445580nc1.LIZ;
        if (mLiveMode == LiveMode.SCREEN_RECORD && C1445580nc1.LIZ.LIZ() && (view_$_findCachedViewById = _$_findCachedViewById(R.id.c8u)) != null && (viewTreeObserver = view_$_findCachedViewById.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0POD
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    PreviewCategorySelectFragment previewCategorySelectFragment = this.a;
                    if (!previewCategorySelectFragment.hasReport) {
                        View view_$_findCachedViewById2 = previewCategorySelectFragment._$_findCachedViewById(R.id.c8u);
                        if (view_$_findCachedViewById2 != null && (viewTreeObserver2 = view_$_findCachedViewById2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        this.a.hasReport = true;
                        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", MapsKt__MapsKt.hashMapOf(TuplesKt.to("action_name", "recycler_view_optimize"), TuplesKt.to("push_duration", String.valueOf(System.currentTimeMillis() - this.a.resumeTimestampMs))), new Object[0]);
                    }
                }
            });
        }
    }

    private final void buildSearchPanel() {
        if (getMLiveMode() != LiveMode.SCREEN_RECORD) {
            _$_findCachedViewById(R.id.ogv).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.thg)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11af66));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.peg), new ACListenerS40S0100000_2(this, 172));
    }

    private final void buildRecentPanel() {
        List<CategoryNode> value;
        if (getMCategoryScene() == CategoryScene.GAME) {
            value = getMCategoryViewModel().Zk1().getValue();
        } else {
            value = (List) ((LiveData) getMCategoryViewModel().k.getValue()).getValue();
        }
        if (C079A.LIZ()) {
            ArrayList arrayList = new ArrayList();
            if (value != null) {
                for (CategoryNode categoryNode : value) {
                    if (!categoryNode.isOtherCategory) {
                        arrayList.add(categoryNode);
                    }
                }
            }
            value = arrayList;
        }
        if (value != null && !value.isEmpty()) {
            _$_findCachedViewById(R.id.pp3).setVisibility(0);
            CategoryNode categoryNode2 = value.get(0);
            ((TextView) _$_findCachedViewById(R.id.fg6)).setText(categoryNode2.title);
            _$_findCachedViewById(R.id.fg6).setTag(categoryNode2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fg6), getMRecentPanelClickListener());
            if (value.size() > 1) {
                CategoryNode categoryNode3 = value.get(1);
                ((TextView) _$_findCachedViewById(R.id.fg7)).setText(categoryNode3.title);
                _$_findCachedViewById(R.id.fg7).setTag(categoryNode3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fg7), getMRecentPanelClickListener());
                _$_findCachedViewById(R.id.fg7).setVisibility(0);
                return;
            }
            _$_findCachedViewById(R.id.fg7).setVisibility(4);
            return;
        }
        _$_findCachedViewById(R.id.pp3).setVisibility(8);
    }

    private final void fetchCategory() throws Resources.NotFoundException {
        List<CategoryNode> list;
        HashMap<CategoryScene, List<CategoryNode>> value = getMCategoryViewModel().Yk1().getValue();
        if (value != null) {
            list = value.get(getMCategoryScene());
        } else {
            list = null;
        }
        if (list != null && (!list.isEmpty())) {
            this.mPagerAdapter.a.clear();
            this.mPagerAdapter.a.addAll(list);
            this.mPagerAdapter.notifyDataSetChanged();
            setLoadViewShow(false);
            setCategoryById(this.selectedCategoryId, list);
            this.selectedCategoryId = 0L;
            scrollToLastSelectedTab();
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (!NetworkUtils.isNetworkAvailable(context)) {
            setLoadViewShow(false);
            UIUtils.setViewVisibility(_$_findCachedViewById(R.id.n_x_res_0x7f0a5fbd), 8);
            ToastUtil.centerToast(R.string.__res_0x7f119117);
        } else {
            ((LiveData) getMCategoryViewModel().c.getValue()).postValue(getMCategoryScene());
            getMCategoryViewModel().Yk1().observe(this, new AObjectS167S0100000_30(this, 5));
        }
    }

    private final void scrollToLastSelectedTab() throws Resources.NotFoundException {
        List<CategoryNode> value;
        List<CategoryNode> listEmptyList;
        CategoryScene mCategoryScene = getMCategoryScene();
        CategoryScene categoryScene = CategoryScene.GAME;
        if (mCategoryScene == categoryScene && (value = getMCategoryViewModel().Zk1().getValue()) != null && !value.isEmpty()) {
            CategoryNode categoryNode = value.get(0);
            HashMap<CategoryScene, List<CategoryNode>> value2 = getMCategoryViewModel().Yk1().getValue();
            if (value2 == null || (listEmptyList = value2.get(categoryScene)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listEmptyList.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                List<CategoryNode> subCategories = ((CategoryNode) it.next()).subCategories;
                Intrinsics.checkNotNullExpressionValue(subCategories, "subCategories");
                Iterator<T> it2 = subCategories.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((CategoryNode) next).categoryId, categoryNode.categoryId)) {
                            if (next != null) {
                                arrayList.add(Integer.valueOf(i));
                            }
                        }
                    }
                }
                i = i2;
            }
            if (arrayList.size() == 1) {
                ((ViewPager) _$_findCachedViewById(R.id.c8u)).setCurrentItem(((Number) arrayList.get(0)).intValue(), true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        String currentUserIdStr;
        String currentUserIdStr2;
        super.onResume();
        HashMap map = new HashMap();
        map.put("is_live", "0");
        map.put(Scene.SCENE_SERVICE, "tag");
        map.put("live_type", C0C7G.LIZ(getMLiveMode()));
        Long l = (Long) ((LiveData) getMCategoryViewModel().l.getValue()).getValue();
        if (l != null) {
            map.put("duration", String.valueOf(System.currentTimeMillis() - l.longValue()));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_bhv_monitor", map, new Object[0]);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).monitorPerformance("tag");
        String currentUserIdStr3 = null;
        if (getMLiveMode() == LiveMode.SCREEN_RECORD) {
            HashMap map2 = new HashMap();
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            if (interfaceC1485280oe3User != null) {
                currentUserIdStr2 = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr2 = null;
            }
            map2.put("anchor_id", String.valueOf(currentUserIdStr2));
            if (Intrinsics.areEqual(((LiveData) getMCategoryViewModel().n.getValue()).getValue(), Boolean.TRUE)) {
                map2.put("request_page", "live_room");
            } else {
                map2.put("request_page", "live_start");
            }
            map2.put("live_type", C0C7G.LIZ(getMLiveMode()));
            C2359291HGy.LIZLLL().sendLog("livesdk_room_content_select_show", map2, new Object[0]);
        } else if (getMLiveMode() == LiveMode.VIDEO) {
            HashMap map3 = new HashMap();
            InterfaceC1485280oe3 interfaceC1485280oe3User2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            if (interfaceC1485280oe3User2 != null) {
                currentUserIdStr = interfaceC1485280oe3User2.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            map3.put("anchor_id", String.valueOf(currentUserIdStr));
            if (Intrinsics.areEqual(((LiveData) getMCategoryViewModel().n.getValue()).getValue(), Boolean.TRUE)) {
                map3.put("request_page", "live_room");
            } else {
                map3.put("request_page", "live_start");
            }
            map3.put("live_type", C0C7G.LIZ(getMLiveMode()));
            if (!this.isFromPreview) {
                map3.put("request_page", "live_end");
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_room_content_select_show", map3, new Object[0]);
        }
        if (!this.isFromPreview) {
            HashMap map4 = new HashMap();
            InterfaceC1485280oe3 interfaceC1485280oe3User3 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            if (interfaceC1485280oe3User3 != null) {
                currentUserIdStr3 = interfaceC1485280oe3User3.getCurrentUserIdStr();
            }
            map4.put("anchor_id", String.valueOf(currentUserIdStr3));
            map4.put("live_type", "video_live");
            map4.put("request_page", "live_end");
            C2359291HGy.LIZLLL().sendLog("livesdk_room_content_select_show", map4, new Object[0]);
        }
        this.resumeTimestampMs = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setShouldUseNewPanel(true);
    }

    public final void setCurrentCategoryId(Long l) {
        this.selectedCategoryId = l;
        this.isFromPreview = false;
    }

    private final void initDialogUI(View view) {
        DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS851S0100000_20(view, 25));
    }

    private final void setLoadViewShow(boolean z) {
        if (z) {
            UIUtils.setViewVisibility(_$_findCachedViewById(R.id.n_x_res_0x7f0a5fbd), 8);
            UIUtils.setViewVisibility(_$_findCachedViewById(R.id.loading_view), 0);
        } else {
            UIUtils.setViewVisibility(_$_findCachedViewById(R.id.n_x_res_0x7f0a5fbd), 0);
            UIUtils.setViewVisibility(_$_findCachedViewById(R.id.loading_view), 8);
        }
        setLoadingFlavorShow(_$_findCachedViewById(R.id.loading_view), z);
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

    public final void onCategoryFetched(HashMap<CategoryScene, List<CategoryNode>> map) {
        List<CategoryNode> list;
        HashMap<CategoryScene, List<CategoryNode>> value = getMCategoryViewModel().Yk1().getValue();
        if (value != null) {
            list = value.get(getMCategoryScene());
            if (list != null) {
                this.mPagerAdapter.a.clear();
                this.mPagerAdapter.a.addAll(list);
                this.mPagerAdapter.notifyDataSetChanged();
            }
        } else {
            list = null;
        }
        setLoadViewShow(false);
        setCategoryById(this.selectedCategoryId, list);
        this.selectedCategoryId = 0L;
        if (map == null) {
            UIUtils.setViewVisibility(_$_findCachedViewById(R.id.n_x_res_0x7f0a5fbd), 8);
            ToastUtil.centerToast(R.string.__res_0x7f119117);
        }
        scrollToLastSelectedTab();
    }

    private final void setLoadingFlavorShow(View view, boolean z) {
        if (view instanceof LiveDoubleColorBallAnimationView) {
            if (z) {
                ((LiveDoubleColorBallAnimationView) view).startAnimate();
                return;
            } else {
                ((LiveDoubleColorBallAnimationView) view).stopAnimate();
                return;
            }
        }
        if (!(view instanceof ImageView)) {
            return;
        }
        if (z) {
            view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.ttlive_loading_dialog_animation));
        } else {
            view.clearAnimation();
        }
    }

    private final void setCategoryById(Long l, List<? extends CategoryNode> list) throws Resources.NotFoundException {
        if ((l == null || l.longValue() != 0) && list != null && !list.isEmpty()) {
            int i = 0;
            for (CategoryNode categoryNode : list) {
                int i2 = i + 1;
                if (Intrinsics.areEqual(categoryNode.categoryId, l)) {
                    ((ViewPager) _$_findCachedViewById(R.id.c8u)).setCurrentItem(i, true);
                    return;
                }
                List<CategoryNode> list2 = categoryNode.subCategories;
                if (list2.size() > 0) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((CategoryNode) it.next()).categoryId, l)) {
                            ((ViewPager) _$_findCachedViewById(R.id.c8u)).setCurrentItem(i, true);
                            return;
                        }
                    }
                }
                i = i2;
            }
        }
    }

    public final void logPreviewCategory(String str, HashMap<String, String> map) {
        String str2;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        if (Intrinsics.areEqual(((LiveData) getMCategoryViewModel().n.getValue()).getValue(), Boolean.TRUE)) {
            str2 = "live_room";
        } else {
            str2 = "live_start";
        }
        if (!this.isFromPreview) {
            str2 = "live_end";
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("anchor_id", currentUserIdStr), TuplesKt.to("live_type", C0C7G.LIZ(getMLiveMode())), TuplesKt.to("request_page", str2));
        mapHashMapOf.putAll(map);
        C2359291HGy.LIZLLL().sendLog(str, mapHashMapOf, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setLoadViewShow(true);
        initDialogUI(view);
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.c8u);
        if (viewPager != null) {
            viewPager.setAdapter(this.mPagerAdapter);
        }
        updateEnterFrom();
        buildSearchPanel();
        buildRecentPanel();
        LivePagerSlidingTabStrip livePagerSlidingTabStrip = (LivePagerSlidingTabStrip) _$_findCachedViewById(R.id.c8j);
        if (livePagerSlidingTabStrip != null) {
            livePagerSlidingTabStrip.setTextSelectedStyle(1);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip2 = (LivePagerSlidingTabStrip) _$_findCachedViewById(R.id.c8j);
        if (livePagerSlidingTabStrip2 != null) {
            livePagerSlidingTabStrip2.setTypeface(null, 0);
        }
        fetchCategory();
        ((LiveData) getMCategoryViewModel().p.getValue()).observe(this, new AObjectS167S0100000_30(this, 6));
        LivePagerSlidingTabStrip livePagerSlidingTabStrip3 = (LivePagerSlidingTabStrip) _$_findCachedViewById(R.id.c8j);
        if (livePagerSlidingTabStrip3 != null) {
            livePagerSlidingTabStrip3.setTabClickListener(new LivePagerSlidingTabStrip.OnTabClickListener() { // from class: X.0nbx
                @Override // com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip.OnTabClickListener
                public final void onClick(int i) {
                    PreviewCategorySelectFragment previewCategorySelectFragment = this.LIZ;
                    previewCategorySelectFragment.logPreviewCategory("livesdk_screen_game_tyepe_bar_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("type_name", String.valueOf(previewCategorySelectFragment.mPagerAdapter.getPageTitle(i)))));
                }
            });
        }
        addViewLayoutObserver();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LiveMode mLiveMode = getMLiveMode();
        C1445560nbz c1445560nbz = C1445580nc1.LIZ;
        if (mLiveMode == LiveMode.SCREEN_RECORD && C1445580nc1.LIZ.LJ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d385a, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3859, viewGroup, false);
    }
}
