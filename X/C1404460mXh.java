package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsRouterConstant$EnterMethod;
import com.ss.android.ugc.aweme.closefriends.experiment.CFLandingUseNewSetting;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404460mXh extends AmeBaseFragment {
    public C1405340mZ7 d;
    public C1403760mWZ e;
    public C1403760mWZ f;
    public boolean g;
    public final CompositeDisposable c = new CompositeDisposable();
    public final C1403530mWC h = new C1403530mWC();
    public final C1404470mXi j = new C1404470mXi(this);

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/closefriends/moment3/container/MomentFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MomentFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C1I30.LIZIZ.LJFF();
        this.c.clear();
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, this.e);
        return sparseArrayRegisterComponents;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        SparseArray<InterfaceC1403770mWa> components = getComponents();
        if (components != null && components.size() > 0) {
            int size = getComponents().size();
            for (int i = 0; i < size; i++) {
                getComponents().valueAt(i).onDestroyView();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Object obj;
        super.onResume();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("enter_from", "close_friends_moment");
        boolean zLIZLLL = C1404840mYJ.LIZLLL("android.permission.CAMERA");
        String str = ProfileManager.VERSION;
        if (!zLIZLLL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("camera", obj);
        if (!C1404840mYJ.LIZLLL("android.permission.RECORD_AUDIO")) {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("mic", str);
        pairArr[3] = TuplesKt.to("storage", C1402410mUO.LJ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_permission_status", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendCheckPermissionMob", "()V", "0");
    }

    public final void uV() {
        C1403400mVz c1403400mVz;
        MomentFeedPageParam momentFeedPageParamLJIIJ;
        boolean z;
        InterfaceC1404480mXj interfaceC1404480mXj;
        C1405340mZ7 c1405340mZ7 = this.d;
        if (c1405340mZ7 != null && (c1403400mVz = c1405340mZ7.LIZJ) != null && (momentFeedPageParamLJIIJ = c1403400mVz.LJIIJ()) != null) {
            boolean z2 = true;
            if (!Intrinsics.areEqual(momentFeedPageParamLJIIJ.isBackToMessage(), ProfileManager.VERSION) && ActivityStack.getPreviousActivity() != null) {
                z = false;
            } else {
                z = true;
            }
            if (C8284035j.LIZ() && z) {
                if (((Boolean) CFLandingUseNewSetting.LIZ.getValue()).booleanValue()) {
                    Intent intent = new Intent(requireActivity(), MainPageServiceImpl.LIZJ().getMainActivityClass());
                    if (ActivityStack.getMainActivity() == null) {
                        z2 = false;
                        intent.setAction("android.intent.action.MAIN");
                        intent.addCategory("android.intent.category.LAUNCHER");
                    }
                    intent.addFlags(603979776);
                    intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "NOTIFICATION");
                    intent.putExtra("route_cid", "MomentFragment_toMainActivityWithLanding");
                    intent.putExtra("is_moment_publish_landing", false);
                    intent.putExtra("has_main", z2);
                    startActivity(intent);
                } else {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(requireActivity().getApplication(), "aweme://main?com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB=NOTIFICATION");
                    smartRouteBuildRoute.withParam("route_cid", "MomentFragment_exit");
                    smartRouteBuildRoute.open();
                }
            }
            C1403760mWZ c1403760mWZ = this.f;
            if (c1403760mWZ != null && (interfaceC1404480mXj = (InterfaceC1404480mXj) c1403760mWZ.LJLLLL(InterfaceC1404480mXj.class)) != null) {
                interfaceC1404480mXj.LJLLLLLL();
                return;
            }
            return;
        }
        throw new IllegalStateException("FeedParam is Null on Get");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!this.g) {
            this.g = true;
            C1403690mWS.LIZ("state_fragment_on_attach");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof AppCompatActivity) {
            C1405340mZ7 c1405340mZ7 = new C1405340mZ7((AppCompatActivity) activity, this);
            C1403760mWZ c1403760mWZ = new C1403760mWZ(c1405340mZ7);
            this.e = c1403760mWZ;
            this.f = c1403760mWZ;
            this.h.LIZ = c1405340mZ7.LIZJ;
            this.d = c1405340mZ7;
        }
        C1405340mZ7 c1405340mZ72 = this.d;
        if (c1405340mZ72 != null && (activity2 = getActivity()) != null) {
            C551480LdH.LJ(activity2, "MomentActivityExtHelper", c1405340mZ72);
        }
        super.onAttach(activity);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        FragmentActivity activity;
        C1403400mVz c1403400mVz;
        MomentFeedPageParam momentFeedPageParamLJIIJ;
        if (!C8284035j.LIZ() || CloseFriendsRelationService.LIZIZ.LIZ()) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("message");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "message_page") && (activity = getActivity()) != null) {
                activity.overridePendingTransition(R.anim.slide_in_bottom, 0);
            }
        }
        C1405340mZ7 c1405340mZ7 = this.d;
        if (c1405340mZ7 != null && (c1403400mVz = c1405340mZ7.LIZJ) != null && (momentFeedPageParamLJIIJ = c1403400mVz.LJIIJ()) != null) {
            String enterMethodValue = momentFeedPageParamLJIIJ.getEnterMethodValue();
            if (enterMethodValue == null || enterMethodValue.length() == 0) {
                momentFeedPageParamLJIIJ.setEnterMethodValue(CloseFriendsRouterConstant$EnterMethod.OTHER_CLICK.getValue());
            }
            if (Intrinsics.areEqual(momentFeedPageParamLJIIJ.getEnterType(), "camera")) {
                momentFeedPageParamLJIIJ.setShowShareAnimEnter(false);
            }
        }
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Boolean boolValueOf;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraMobService nowCameraMobService;
        Intrinsics.checkNotNullParameter(view, "view");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null && (nowCameraMobService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowCameraMobService()) != null) {
            nowCameraMobService.mobSocialMomentFragment(System.currentTimeMillis());
        }
        super.onViewCreated(view, bundle);
        if (getActivity() != null) {
            boolValueOf = Boolean.valueOf(!DeviceUtils.hasNavBar(r0));
        } else {
            boolValueOf = null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xjh);
        if (textView != null) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            textView.setText(brandService.getString(R.string.__res_0x7f112d9e, BrandService.LIZIZ));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m63);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            BrandService brandService2 = BrandService.INSTANCE;
            brandService2.getClass();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(brandService2.getString(R.string.__res_0x7f112d31, BrandService.LIZIZ));
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.transparentStatusBar();
            immersionBarWith.transparentNavigationBar();
            immersionBarWith.titleBar(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4s9_res_0x7f0ac7af));
            immersionBarWith.init();
        } else {
            ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
            immersionBarWith2.transparentStatusBar();
            immersionBarWith2.titleBar(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4s9_res_0x7f0ac7af));
            immersionBarWith2.init();
        }
        SparseArray<InterfaceC1403770mWa> components = getComponents();
        if (components != null && components.size() > 0) {
            int size = getComponents().size();
            for (int i = 0; i < size; i++) {
                getComponents().valueAt(i).onViewCreated(view, bundle);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1000, viewGroup, false);
    }
}
