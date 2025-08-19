package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS62S0100000_25;
import Y.ADListenerS103S0101000_4;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.seekbar.maintab.FeedVideoSeekBarControlDelegate;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mix.api.RecommendMixList;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0tgc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679070tgc extends C140Z<C1679130tgi<?>> implements InterfaceC21013084y<Aweme> {
    public View v;
    public C1659030tAI w;
    public Integer x;
    public FeedVideoSeekBarControlDelegate y;

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pinch/independency/ui/PinchDetailFeedFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PinchDetailFeedFragment";
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        UV();
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            return null;
        }
        return c1659030tAI;
    }

    @Override // X.C140Z, X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            return null;
        }
        return c1659030tAI;
    }

    public final PinchDetailFeedParam SV() {
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI = null;
        }
        return c1659030tAI.b2;
    }

    public final Aweme getCurrentAweme() {
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI = null;
        }
        return c1659030tAI.getCurrentAweme();
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI = null;
        }
        return c1659030tAI.getCurFeedViewHolder();
    }

    @Override // X.C140Z
    public final boolean BV() {
        T t2;
        AbstractC1023460cdB abstractC1023460cdB;
        if (!super.BV() || (t2 = this.r) == 0 || (abstractC1023460cdB = (AbstractC1023460cdB) t2.getModel()) == null || !abstractC1023460cdB.isHasMore()) {
            return false;
        }
        return true;
    }

    @Override // X.C140Z
    public final boolean NV() {
        C1679130tgi c1679130tgi = (C1679130tgi) this.r;
        if (c1679130tgi != null) {
            c1679130tgi.c = true;
        }
        UV();
        T t2 = this.r;
        if (t2 != 0) {
            return t2.isLoading();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        int i = C1012910cMA.LIZJ;
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI = null;
        }
        sparseArrayRegisterComponents.append(i, c1659030tAI);
        return sparseArrayRegisterComponents;
    }

    @Override // X.C140Z
    public final BaseListPresenter GV() {
        Aweme aweme;
        Aweme aweme2;
        PinchDetailFeedParam pinchDetailFeedParamSV = SV();
        if (pinchDetailFeedParamSV != null && (aweme2 = pinchDetailFeedParamSV.w) != null && C1693080u3D.LJIIZILJ(aweme2)) {
            final String str = this.d;
            return new C1679130tgi<C1674320tYx>(this, str) { // from class: X.0tgf
                @Override // X.C1679130tgi
                public final void LJJJJZI(List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    FeedItemList feedItemList = new FeedItemList();
                    feedItemList.setItems(list);
                    feedItemList.setHasMore(0);
                    T t2 = this.mModel;
                    if (t2 != 0) {
                        t2.handleResponse(feedItemList);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, str);
                    Intrinsics.checkNotNullParameter(this, "fragment");
                }
            };
        }
        PinchDetailFeedParam pinchDetailFeedParamSV2 = SV();
        if (pinchDetailFeedParamSV2 != null && (aweme = pinchDetailFeedParamSV2.w) != null && aweme.isMixAweme()) {
            final String str2 = this.d;
            return new C1679130tgi<C1679150tgk>(this, str2) { // from class: X.0tgh
                @Override // X.C1679130tgi, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
                public final void onSuccess() {
                    List items = ((AbstractC1023460cdB) this.mModel).getItems();
                    if (items != null && items.size() == 1 && !this.e) {
                        return;
                    }
                    super.onSuccess();
                }

                @Override // X.C1679130tgi
                public final void LJJJJZI(List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    RecommendMixList recommendMixList = new RecommendMixList();
                    recommendMixList.setAwemeList(list);
                    recommendMixList.setHasMore(1);
                    T t2 = this.mModel;
                    if (t2 != 0) {
                        t2.handleResponse(recommendMixList);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, str2);
                    Intrinsics.checkNotNullParameter(this, "fragment");
                }
            };
        }
        final String str3 = this.d;
        return new C1679130tgi<C1674330tYy>(this, str3) { // from class: X.0tgg
            @Override // X.C1679130tgi
            public final void LJJJJZI(List<Aweme> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                FeedItemList feedItemList = new FeedItemList();
                feedItemList.setItems(list);
                feedItemList.setHasMore(1);
                T t2 = this.mModel;
                if (t2 != 0) {
                    t2.handleResponse(feedItemList);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, str3);
                Intrinsics.checkNotNullParameter(this, "fragment");
            }
        };
    }

    public final void UV() {
        T t2;
        PinchDetailFeedParam pinchDetailFeedParamSV = SV();
        if (pinchDetailFeedParamSV != null && (t2 = this.r) != 0) {
            t2.sendRequest(4, new C1679140tgj(pinchDetailFeedParamSV.w, pinchDetailFeedParamSV.x, pinchDetailFeedParamSV.y, pinchDetailFeedParamSV.o));
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        Integer num = this.x;
        if (num != null) {
            num.intValue();
            SparseArray<InterfaceC1659000tAF> sparseArray = C1658870tA2.LJIIIIZZ;
            sparseArray.remove(num.intValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" on Clear AidCachedState remain ");
            sb.append(sparseArray.size());
            ALog.d("PinchDetailHolder", StringBuilderCache.release(sb));
        }
        FeedVideoSeekBarControlDelegate feedVideoSeekBarControlDelegate = this.y;
        if (feedVideoSeekBarControlDelegate != null) {
            feedVideoSeekBarControlDelegate.LIZIZ();
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        AbstractC1023460cdB abstractC1023460cdB;
        C1674330tYy c1674330tYy;
        super.onDestroyView();
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI = null;
        }
        c1659030tAI.onDestroyView();
        T t2 = this.r;
        if (t2 != 0) {
            abstractC1023460cdB = (AbstractC1023460cdB) t2.getModel();
        } else {
            abstractC1023460cdB = null;
        }
        if ((abstractC1023460cdB instanceof C1674330tYy) && (c1674330tYy = (C1674330tYy) abstractC1023460cdB) != null) {
            c1674330tYy.d.LIZ();
        }
        C1658870tA2.LJI = null;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String string;
        Aweme aweme;
        super.onPause();
        if (FamiliarFeedService.INSTANCE.isMixWrappedAweme(C1658870tA2.LIZIZ) && (aweme = C1658870tA2.LIZIZ) != null) {
            aweme.setStoryGroup(null);
        }
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI = null;
        }
        Aweme currentAweme = c1659030tAI.getCurrentAweme();
        C1659030tAI c1659030tAI2 = this.w;
        if (c1659030tAI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI2 = null;
        }
        C1679660thZ c1679660thZ = new C1679660thZ(2, currentAweme, c1659030tAI2);
        FragmentActivity activity = getActivity();
        if (activity != null && (string = Integer.valueOf(activity.hashCode()).toString()) != null) {
            c1679660thZ.LIZLLL = string;
        }
        EventBusWrapper.post(c1679660thZ);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String string;
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI = null;
        }
        c1659030tAI.setUserVisibleHint(true);
        super.onResume();
        ALog.i("slides_clip", "PinchDetailFeedFragment onResume");
        C1659030tAI c1659030tAI2 = this.w;
        if (c1659030tAI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI2 = null;
        }
        Aweme currentAweme = c1659030tAI2.getCurrentAweme();
        C1659030tAI c1659030tAI3 = this.w;
        if (c1659030tAI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI3 = null;
        }
        C1679660thZ c1679660thZ = new C1679660thZ(1, currentAweme, c1659030tAI3);
        FragmentActivity activity = getActivity();
        if (activity != null && (string = Integer.valueOf(activity.hashCode()).toString()) != null) {
            c1679660thZ.LIZLLL = string;
        }
        EventBusWrapper.post(c1679660thZ);
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI = null;
        }
        c1659030tAI.handlePageStop(z);
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C1659030tAI c1659030tAI = this.w;
        if (c1659030tAI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            c1659030tAI = null;
        }
        c1659030tAI.setUserVisibleHint(z);
    }

    public static FeedParam RV(PinchDetailFeedParam pinchDetailFeedParam) {
        FeedParam feedParam = new FeedParam();
        String str = pinchDetailFeedParam.a;
        if (str == null) {
            str = "pinch_detail";
        }
        feedParam.setFrom(str);
        String str2 = pinchDetailFeedParam.c;
        if (str2 == null) {
            str2 = "homepage_hot";
        }
        feedParam.setEventType(str2);
        feedParam.setPageType(pinchDetailFeedParam.b);
        String str3 = pinchDetailFeedParam.d;
        if (str3 == null) {
            str3 = "";
        }
        feedParam.setPreviousPage(str3);
        feedParam.setFrom("unknown");
        return feedParam;
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            C1659030tAI c1659030tAI = null;
            if (z) {
                C1659030tAI c1659030tAI2 = this.w;
                if (c1659030tAI2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                } else {
                    c1659030tAI = c1659030tAI2;
                }
                c1659030tAI.tryResumePlay();
                return;
            }
            C1659030tAI c1659030tAI3 = this.w;
            if (c1659030tAI3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            } else {
                c1659030tAI = c1659030tAI3;
            }
            c1659030tAI.handlePageResume();
        }
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        if (context == null) {
            return null;
        }
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 4708);
        FeedNetworkStateManager.LIZ.getClass();
        ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(aCListenerS40S0100000_2);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840ac);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        Intrinsics.checkNotNull(aCListenerS62S0100000_25LJFF);
        builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS62S0100000_25LJFF);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
        return dmtStatusView;
    }

    @Override // X.C1B2O
    public final void initArguments(Bundle bundle) {
        String string;
        super.initArguments(bundle);
        String str = "homepage_hot";
        if (bundle == null || (string = bundle.getString("event_type")) == null) {
            string = "homepage_hot";
        }
        this.d = string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            PinchDetailFeedParam pinchDetailFeedParamTV = TV(arguments);
            C1659030tAI c1659030tAI = this.w;
            C1659030tAI c1659030tAI2 = null;
            if (c1659030tAI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                c1659030tAI = null;
            }
            c1659030tAI.getClass();
            Intrinsics.checkNotNullParameter(pinchDetailFeedParamTV, "<set-?>");
            c1659030tAI.b2 = pinchDetailFeedParamTV;
            C1659030tAI c1659030tAI3 = this.w;
            if (c1659030tAI3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            } else {
                c1659030tAI2 = c1659030tAI3;
            }
            c1659030tAI2.setParam(RV(pinchDetailFeedParamTV));
            String str2 = pinchDetailFeedParamTV.c;
            if (str2 != null) {
                str = str2;
            }
            this.d = str;
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        FragmentActivity activity;
        Bundle arguments;
        Intrinsics.checkNotNullParameter(context, "context");
        PinchDetailFeedParam pinchDetailFeedParamTV = TV(getArguments());
        String string = pinchDetailFeedParamTV.c;
        if (string == null && ((arguments = getArguments()) == null || (string = arguments.getString("event_type")) == null)) {
            string = "homepage_hot";
        }
        this.d = string;
        this.w = new C1659030tAI(pinchDetailFeedParamTV, RV(pinchDetailFeedParamTV));
        if (getArguments() == null && (activity = getActivity()) != null) {
            activity.finish();
        }
        super.onAttach(context);
        C1401720mTH.e.getClass();
        C1401720mTH c1401720mTHLIZ = C1297210jki.LIZ(this);
        if (c1401720mTHLIZ != null) {
            c1401720mTHLIZ.a.postValue(pinchDetailFeedParamTV);
        }
    }

    public final PinchDetailFeedParam TV(Bundle bundle) {
        PinchDetailFeedParam pinchDetailFeedParam;
        Integer numValueOf;
        String string;
        String string2;
        String string3;
        InterfaceC1659000tAF interfaceC1659000tAF = null;
        if (bundle != null) {
            pinchDetailFeedParam = (PinchDetailFeedParam) bundle.getParcelable("pinch_detail_param");
            numValueOf = Integer.valueOf(bundle.getInt("pinch_detail_hashkey"));
        } else {
            pinchDetailFeedParam = null;
            numValueOf = null;
        }
        this.x = numValueOf;
        if (pinchDetailFeedParam != null) {
            pinchDetailFeedParam.w = C1658870tA2.LIZIZ;
            pinchDetailFeedParam.x = C1658870tA2.LIZJ;
            pinchDetailFeedParam.y = C1658870tA2.LIZLLL;
            pinchDetailFeedParam.A = C1658870tA2.LIZ;
            if (numValueOf != null) {
                interfaceC1659000tAF = C1658870tA2.LJIIIIZZ.get(numValueOf.intValue());
            }
            pinchDetailFeedParam.C = interfaceC1659000tAF;
            return pinchDetailFeedParam;
        }
        int i = 0;
        PinchDetailFeedParam pinchDetailFeedParam2 = new PinchDetailFeedParam(0);
        if (bundle == null || (string = bundle.getString("from")) == null) {
            string = "pinch_detail";
        }
        pinchDetailFeedParam2.a = string;
        if (bundle == null || (string2 = bundle.getString("event_type")) == null) {
            string2 = "homepage_hot";
        }
        pinchDetailFeedParam2.c = string2;
        if (bundle == null || (string3 = bundle.getString("previous_page")) == null) {
            string3 = "";
        }
        pinchDetailFeedParam2.d = string3;
        if (bundle != null) {
            i = bundle.getInt("page_type");
        }
        pinchDetailFeedParam2.b = i;
        CrashlyticsWrapper.catchException("PinchDetailActivity's param is null", new IllegalStateException("PinchDetailActivity's param is null"));
        return pinchDetailFeedParam2;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeAwemeEvent(C1351460lAD event) {
        FragmentActivity activity;
        String uid;
        Object objValueOf;
        Object objValueOf2;
        FragmentActivity activity2;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && event.LIZ && event.LJFF == 0 && (activity = getActivity()) != null && event.LJ == activity.hashCode()) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("group_id", currentAweme.getAid());
            User author = currentAweme.getAuthor();
            String str = "";
            if (author == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            eventMapBuilder.appendParam("author_id", uid);
            eventMapBuilder.appendParam("content_type", C16EO.LJIIIIZZ(currentAweme));
            eventMapBuilder.appendParam("aweme_type", Integer.valueOf(currentAweme.getAwemeType()));
            eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(getCurrentAweme())));
            C1659030tAI c1659030tAI = this.w;
            C1659030tAI c1659030tAI2 = null;
            if (c1659030tAI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                c1659030tAI = null;
            }
            eventMapBuilder.appendParam("enter_from", c1659030tAI.getEventType());
            if (getContext() != null) {
                objValueOf = Float.valueOf(event.LIZJ / ScreenUtils.getScreenWidth(getContext()));
            } else {
                objValueOf = 0;
            }
            eventMapBuilder.appendParam("long_press_x", objValueOf);
            if (getContext() != null) {
                objValueOf2 = Float.valueOf(event.LIZLLL / ScreenUtils.getScreenHeight(getContext()));
            } else {
                objValueOf2 = 0;
            }
            eventMapBuilder.appendParam("long_press_y", objValueOf2);
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            User userLIZJ = C10W6.LIZJ();
            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
            eventMapBuilder.appendParam("is_prop_creator_self", c19512111Fk.isEffectArtist(userLIZJ) ? 1 : 0);
            eventMapBuilder.appendParam("enter_method", "detail");
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            eventMapBuilder.appendParam("content_type", feedPinchService.getPinchContentType(getCurrentAweme()));
            eventMapBuilder.appendParam("pinch_zoom", feedPinchService.isFromPinchStableView(getActivity(), this.d, currentAweme));
            eventMapBuilder.appendParam("trigger_duration", C0UMS.LIZ());
            if (C21629519e6.LJJJIL(getCurrentAweme())) {
                List<ImageUrlStruct> list = currentAweme.images;
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                eventMapBuilder.appendParam("pic_cnt", numValueOf);
                if (TextUtils.isEmpty(currentAweme.getDesc())) {
                    numValueOf2 = 0;
                } else {
                    String desc = currentAweme.getDesc();
                    if (desc != null) {
                        numValueOf2 = Integer.valueOf(desc.length());
                    } else {
                        numValueOf2 = null;
                    }
                }
                eventMapBuilder.appendParam("text_length", numValueOf2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_trans_layer", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.pinch.independency.ui.PinchDetailFeedFragment", "com.ss.android.ugc.aweme.pinch.independency.ui.PinchDetailFeedFragment", "onDislikeAwemeEvent", "(Lcom/ss/android/ugc/aweme/feed/event/DislikeAwemeEvent;)V", "0");
            LongPressDialogMobBean longPressDialogMobBean = new LongPressDialogMobBean(0);
            C1659030tAI c1659030tAI3 = this.w;
            if (c1659030tAI3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                c1659030tAI3 = null;
            }
            longPressDialogMobBean.LJII(c1659030tAI3.getParam().getSearchId());
            C1659030tAI c1659030tAI4 = this.w;
            if (c1659030tAI4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                c1659030tAI4 = null;
            }
            String eventType = c1659030tAI4.getEventType();
            if (Intrinsics.areEqual(eventType, "general_search")) {
                str = "search_result_all_video";
            } else if (Intrinsics.areEqual(eventType, "search_result")) {
                str = "search_result_video_video";
            }
            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
            C1659030tAI c1659030tAI5 = this.w;
            if (c1659030tAI5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                c1659030tAI5 = null;
            }
            builder.LIZJ(c1659030tAI5.getCurrentAweme());
            C1659030tAI c1659030tAI6 = this.w;
            if (c1659030tAI6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                c1659030tAI6 = null;
            }
            builder.LJII(c1659030tAI6.getEventType());
            C1659030tAI c1659030tAI7 = this.w;
            if (c1659030tAI7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                c1659030tAI7 = null;
            }
            builder.LJJLIIIJL(c1659030tAI7.getPreviousPage());
            C1659030tAI c1659030tAI8 = this.w;
            if (c1659030tAI8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                c1659030tAI8 = null;
            }
            builder.LJJLIIIJLJLI(c1659030tAI8.getParam().getScene());
            builder.LIZ(str);
            C1659030tAI c1659030tAI9 = this.w;
            if (c1659030tAI9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
                c1659030tAI9 = null;
            }
            builder.LJJLIIJ(c1659030tAI9.getParam().getTabName());
            builder.LJJJLIIL(longPressDialogMobBean);
            LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
            LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
            LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, null);
            int i = event.LIZIZ;
            longPressPanelParamsLIZ.l = new ADListenerS103S0101000_4(this, i, 1);
            C1659030tAI c1659030tAI10 = this.w;
            if (c1659030tAI10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
            } else {
                c1659030tAI2 = c1659030tAI10;
            }
            if (!LongPressPanelLauncher.launch(this, longPressPanelParamsLIZ, c1659030tAI2) && (activity2 = getActivity()) != null) {
                Dialog dialogNewOptionsDialog = BusinessComponentServiceUtils.newOptionsDialog(activity2, longPressDialogConfig);
                Intrinsics.checkNotNullExpressionValue(dialogNewOptionsDialog, "newOptionsDialog(...)");
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogNewOptionsDialog, new ADListenerS103S0101000_4(this, i, 2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogNewOptionsDialog);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0278  */
    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1679070tgc.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            INitaView nitaView = Nita.INSTANCE.getNitaView("pinch_fragment_tag");
            nitaView.getClass();
            View viewLIZ = C1680320tid.LIZ(nitaView, R.layout.__res_0x7f0d106d, activity, true);
            if (viewLIZ != null) {
                return viewLIZ;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d106d, viewGroup, false);
    }
}
