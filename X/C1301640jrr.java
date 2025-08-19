package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.playback.MixPlaybackViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0jrr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301640jrr extends AbsFragment implements ViewModelProvider.Factory {
    public MixPlaybackViewModel d;
    public String e;
    public Map<Integer, View> c = new LinkedHashMap();
    public final C1301590jrm f = new InterfaceC1477705jg() { // from class: X.0jrm
        @Override // X.InterfaceC1477705jg
        public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
        }

        @Override // X.InterfaceC1477705jg
        public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
        }

        @Override // X.InterfaceC1477705jg
        public final void onClick(View view, Aweme aweme, String str) {
            String str2;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            String str3 = this.a.e;
            String aid = aweme.getAid();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("user_id", C02ZO.LIZ());
            eventMapBuilderNewBuilder.appendParam("video_id", aid);
            if (Intrinsics.areEqual(C02ZO.LIZ(), str3)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_anchor", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_replay_compilation_video_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.playback.util.PlaybackMobUtilKt", "com.ss.android.ugc.aweme.mix.playback.util.PlaybackMobUtilKt", "mobPlaybackClick", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            MixPlaybackViewModel mixPlaybackViewModel = this.a.d;
            if (mixPlaybackViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                mixPlaybackViewModel = null;
            }
            C562600LvD.LIZ = new C1301580jrl(mixPlaybackViewModel);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a.getContext(), "//aweme/detail");
            smartRouteBuildRoute.withParam("id", aweme.getAid());
            smartRouteBuildRoute.withParam("video_from", "from_playback_list");
            smartRouteBuildRoute.withParam("enter_from", "from_playback_list");
            smartRouteBuildRoute.open();
        }
    };

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/playback/view/LivePlaybackListFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LivePlaybackListFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        String string;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(MixPlaybackViewModel.class)) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("mix_playback_id");
            } else {
                string = null;
            }
            return new MixPlaybackViewModel(string);
        }
        throw new IllegalArgumentException("Not compatible view model class");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.d = (MixPlaybackViewModel) ViewModelProviders.of(this, this).get(MixPlaybackViewModel.class);
        Lifecycle lifecycle = getLifecycle();
        MixPlaybackViewModel mixPlaybackViewModel = this.d;
        if (mixPlaybackViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mixPlaybackViewModel = null;
        }
        lifecycle.addObserver(mixPlaybackViewModel);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null) {
            ((SmartRefreshLayout) _$_findCachedViewById(R.id.ymp)).LIZ(new C0O15(context));
            ((SmartRefreshLayout) _$_findCachedViewById(R.id.ymp)).LJJIII(new C0O13(context), -2);
        }
        ((SmartRefreshLayout) _$_findCachedViewById(R.id.ymp)).H0 = new OnRefreshListener() { // from class: X.0jro
            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout it) {
                Intrinsics.checkNotNullParameter(it, "it");
                MixPlaybackViewModel mixPlaybackViewModel = this.a.d;
                if (mixPlaybackViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    mixPlaybackViewModel = null;
                }
                mixPlaybackViewModel.Zk1(2, MixPlaybackViewModel.j);
            }
        };
        ((SmartRefreshLayout) _$_findCachedViewById(R.id.ymp)).LJJIFFI(new OnLoadMoreListener() { // from class: X.0jrn
            @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout it) {
                Intrinsics.checkNotNullParameter(it, "it");
                MixPlaybackViewModel mixPlaybackViewModel = this.a.d;
                MixPlaybackViewModel mixPlaybackViewModel2 = null;
                if (mixPlaybackViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    mixPlaybackViewModel = null;
                }
                if (mixPlaybackViewModel.f) {
                    MixPlaybackViewModel mixPlaybackViewModel3 = this.a.d;
                    if (mixPlaybackViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        mixPlaybackViewModel2 = mixPlaybackViewModel3;
                    }
                    mixPlaybackViewModel2.Zk1(0, MixPlaybackViewModel.j);
                }
            }
        });
        MixPlaybackViewModel mixPlaybackViewModel = this.d;
        String string = null;
        if (mixPlaybackViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mixPlaybackViewModel = null;
        }
        mixPlaybackViewModel.b.observe(this, new AObjectS165S0100000_28(this, 246));
        MixPlaybackViewModel mixPlaybackViewModel2 = this.d;
        if (mixPlaybackViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mixPlaybackViewModel2 = null;
        }
        C1298410jme c1298410jme = new C1298410jme() { // from class: X.0jrq
            @Override // X.C1298410jme
            public final void LIZ() {
                ((SmartRefreshLayout) this.LIZ._$_findCachedViewById(R.id.ymp)).finishLoadMore();
            }

            @Override // X.C1298410jme
            public final void LIZIZ() {
                ((SmartRefreshLayout) this.LIZ._$_findCachedViewById(R.id.ymp)).finishLoadMore();
            }

            @Override // X.C1298410jme
            public final void LIZJ() {
                ((SmartRefreshLayout) this.LIZ._$_findCachedViewById(R.id.ymp)).finishRefresh();
            }

            @Override // X.C1298410jme
            public final void LIZLLL() {
                ((SmartRefreshLayout) this.LIZ._$_findCachedViewById(R.id.ymp)).finishRefresh();
            }
        };
        mixPlaybackViewModel2.getClass();
        if (mixPlaybackViewModel2.e == null) {
            mixPlaybackViewModel2.e = new ArrayList<>();
        }
        ArrayList<C1298410jme> arrayList = mixPlaybackViewModel2.e;
        if (arrayList != null) {
            arrayList.add(c1298410jme);
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.hoy);
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        builder2.title(R.string.__res_0x7f115d6d);
        builder2.desc(R.string.__res_0x7f115d6c);
        builder2.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.setEmptyViewStatus(builder2.build());
        builder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builder);
        ((DmtStatusView) _$_findCachedViewById(R.id.hoy)).showLoading();
        MixPlaybackViewModel mixPlaybackViewModel3 = this.d;
        if (mixPlaybackViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mixPlaybackViewModel3 = null;
        }
        mixPlaybackViewModel3.c.observe(this, new AObjectS165S0100000_28(this, 247));
        ((RecyclerView) _$_findCachedViewById(R.id.hkp)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.hkp)).setAdapter(new C1307710k1e(this, this.f));
        ((RecyclerView) _$_findCachedViewById(R.id.hkp)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sb
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, (int) UIUtils.dip2Px(this.a.getContext(), 10.0f), 0, (int) UIUtils.dip2Px(this.a.getContext(), 10.0f));
            }
        });
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.hkp);
        MixPlaybackViewModel mixPlaybackViewModel4 = this.d;
        if (mixPlaybackViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mixPlaybackViewModel4 = null;
        }
        C1315210kDk.LIZ(recyclerView, mixPlaybackViewModel4, -1, 4);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("author_id");
        }
        this.e = string;
        if (Intrinsics.areEqual(string, C02ZO.LIZ())) {
            _$_findCachedViewById(R.id.rfk).setVisibility(0);
            C02ZO.LIZIZ("show");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.rfk), new ACListenerS40S0100000_2(this, 4627));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.rfq), new ACListenerS40S0100000_2(this, 4628));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d25ba, viewGroup, false);
    }
}
