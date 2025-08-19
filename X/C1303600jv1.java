package X;

import Y.ACListenerS42S0100000_4;
import Y.AObjectS162S0100000_24;
import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TabWidget;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.fallback.ui.MainBottomTabViewFallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303600jv1 extends AbsFragment implements FragmentTabHost.OnTabSwitchListener, InterfaceC1303590jv0 {
    public Map<Integer, View> c = new LinkedHashMap();
    public C1303660jv7 d;
    public C1303560jux e;
    public FragmentTabHost f;
    public float g;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/fallback/fragments/TeenMainPageFallbackFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenMainPageFallbackFragment";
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

    @Override // X.InterfaceC1303590jv0
    public final void K3(final String str, final String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("teen_special_version", "android_fallback");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_server_error_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "mobErrPageShow", "()V", "0");
        if (Intrinsics.areEqual(str, "TEEN_TAB_HOME")) {
            C1303660jv7 c1303660jv7 = this.d;
            if (c1303660jv7 != null) {
                c1303660jv7.d.setValue(Boolean.FALSE);
            }
        } else if (Intrinsics.areEqual(str, "TEEN_TAB_PROFILE")) {
            C1303660jv7 c1303660jv72 = this.d;
            if (c1303660jv72 != null) {
                c1303660jv72.d.setValue(Boolean.TRUE);
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("teen_special_version", "android_fallback");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_fast_entrance_exit_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "mobFastExitShow", "()V", "0");
        } else {
            C1303660jv7 c1303660jv73 = this.d;
            if (c1303660jv73 != null) {
                c1303660jv73.d.setValue(Boolean.FALSE);
            }
        }
        final MainBottomTabViewFallback mainBottomTabViewFallback = (MainBottomTabViewFallback) _$_findCachedViewById(R.id.qdv);
        mainBottomTabViewFallback.getClass();
        Worker.postMain(new Runnable() { // from class: X.08Jn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                int i;
                int i2;
                if (!TextUtils.equals(str, str2) && (str3 = str) != null) {
                    AbstractC2139108Jm abstractC2139108Jm = mainBottomTabViewFallback.d.get(str3);
                    if (abstractC2139108Jm != null) {
                        if (abstractC2139108Jm.b) {
                            abstractC2139108Jm.LIZJ();
                        } else {
                            abstractC2139108Jm.LIZ();
                        }
                    }
                    AbstractC2139108Jm abstractC2139108Jm2 = mainBottomTabViewFallback.d.get(str2);
                    if (abstractC2139108Jm2 != null) {
                        if (abstractC2139108Jm2.b) {
                            abstractC2139108Jm2.LIZLLL();
                        } else {
                            abstractC2139108Jm2.LIZIZ();
                        }
                    }
                    MainBottomTabViewFallback mainBottomTabViewFallback2 = mainBottomTabViewFallback;
                    String str4 = str;
                    mainBottomTabViewFallback2.getClass();
                    boolean zEquals = TextUtils.equals(str4, "TEEN_TAB_HOME");
                    int i3 = R.color.Transparent;
                    if (zEquals) {
                        i = R.color.__res_0x7f0600fc;
                    } else if (!TiktokSkinHelper.isNightMode()) {
                        i3 = R.color.BGReverse;
                        i = R.color.__res_0x7f0600f2;
                    } else {
                        i3 = R.color.ConstBGInverse;
                        i = R.color.Transparent;
                    }
                    if (i3 != mainBottomTabViewFallback2.c) {
                        View view = mainBottomTabViewFallback2.b;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mDivider");
                            view = null;
                        }
                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mainBottomTabViewFallback2.getContext(), i));
                        mainBottomTabViewFallback2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mainBottomTabViewFallback2.getContext(), i3));
                        mainBottomTabViewFallback2.c = i3;
                    }
                    MainBottomTabViewFallback mainBottomTabViewFallback3 = mainBottomTabViewFallback;
                    String str5 = str;
                    mainBottomTabViewFallback3.getClass();
                    if (!TextUtils.equals(str5, "TEEN_TAB_HOME") && !TiktokSkinHelper.isNightMode()) {
                        i2 = R.color.TextPrimary;
                    } else {
                        i2 = R.color.ConstTextInverse;
                    }
                    for (Map.Entry<String, AbstractC2139108Jm> entry : mainBottomTabViewFallback3.d.entrySet()) {
                        entry.getKey();
                        AbstractC2139108Jm value = entry.getValue();
                        if (value instanceof C2138708Ji) {
                            ((C2138708Ji) value).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mainBottomTabViewFallback3.getContext(), i2));
                        }
                    }
                    mainBottomTabViewFallback.setCurrentTab(str);
                }
            }
        });
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1303560jux c1303560juxLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.g = UIUtils.dip2Px(getContext(), 250.0f);
        FragmentTabHost fragmentTabHost = this.f;
        if (fragmentTabHost != null) {
            fragmentTabHost.setup(getActivity(), getChildFragmentManager(), R.id.ztr);
            TabWidget tabWidget = fragmentTabHost.getTabWidget();
            if (tabWidget != null) {
                tabWidget.setVisibility(8);
            }
            fragmentTabHost.setOnTabSwitchListener(this);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C1303560jux c1303560juxLIZ2 = C1300270jpe.LIZ(activity);
                this.e = c1303560juxLIZ2;
                if (c1303560juxLIZ2 != null) {
                    Intrinsics.checkNotNullExpressionValue(getChildFragmentManager(), "getChildFragmentManager(...)");
                    c1303560juxLIZ2.a = fragmentTabHost;
                }
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    C1303660jv7 c1303660jv7LIZ = C23462091d.LIZ(activity2);
                    C1303560jux c1303560jux = this.e;
                    if (c1303560jux != null) {
                        c1303560jux.f = new ALambdaS912S0100000_28(c1303660jv7LIZ, 472);
                    }
                }
                C1303560jux c1303560jux2 = this.e;
                if (c1303560jux2 != null) {
                    c1303560jux2.Zk1(this);
                }
                C1303560jux c1303560jux3 = this.e;
                if (c1303560jux3 != null) {
                    C1303560jux.Yk1(c1303560jux3, C1305740jyT.class, "TEEN_TAB_HOME");
                    C1303560jux.Yk1(c1303560jux3, C2257808mD.class, "TEEN_TAB_DISCOVER");
                    C1303560jux.Yk1(c1303560jux3, C2257608mB.class, "TEEN_TAB_PROFILE");
                }
            }
        }
        FragmentActivity activity3 = getActivity();
        C1303660jv7 c1303660jv7LIZ2 = null;
        if (activity3 != null) {
            c1303560juxLIZ = C1300270jpe.LIZ(activity3);
        } else {
            c1303560juxLIZ = null;
        }
        this.e = c1303560juxLIZ;
        FragmentActivity activity4 = getActivity();
        if (activity4 != null) {
            c1303660jv7LIZ2 = C23462091d.LIZ(activity4);
        }
        this.d = c1303660jv7LIZ2;
        if (c1303660jv7LIZ2 != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c1303660jv7LIZ2.i.observe(viewLifecycleOwner, new AObjectS165S0100000_28(this, 175));
        }
        C1303660jv7 c1303660jv7 = this.d;
        if (c1303660jv7 != null) {
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            c1303660jv7.j.observe(viewLifecycleOwner2, new AObjectS162S0100000_24(this, 137));
        }
        C1303660jv7 c1303660jv72 = this.d;
        if (c1303660jv72 != null) {
            LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            c1303660jv72.e.observe(viewLifecycleOwner3, new AObjectS165S0100000_28(this, 176));
        }
        C1303660jv7 c1303660jv73 = this.d;
        if (c1303660jv73 != null) {
            LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
            c1303660jv73.g.observe(viewLifecycleOwner4, new AObjectS165S0100000_28(this, 177));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z56), new ACListenerS42S0100000_4(this, 552));
        C1303560jux c1303560jux4 = this.e;
        if (c1303560jux4 != null) {
            C1303560jux.al1(c1303560jux4, "TEEN_TAB_HOME");
        }
        FragmentActivity activity5 = getActivity();
        if (activity5 != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity5, this);
            immersionBarWith.statusBarDarkFont(false);
            immersionBarWith.init();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3688, viewGroup, false);
        FragmentTabHost fragmentTabHost = (FragmentTabHost) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qff);
        this.f = fragmentTabHost;
        if (fragmentTabHost != null) {
            fragmentTabHost.setHideWhenTabChanged(true);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.uikit.tabhost.FragmentTabHost.OnTabSwitchListener
    public final void onTabSwitched(String str, Fragment fragment, Fragment fragment2) {
        FragmentActivity activity = getActivity();
        if (activity != null && fragment != null && !TiktokSkinHelper.isNightMode()) {
            if (Intrinsics.areEqual(str, "TEEN_TAB_HOME")) {
                ImmersionBar immersionBarWith = ImmersionBar.with(activity, fragment);
                immersionBarWith.statusBarDarkFont(false);
                immersionBarWith.init();
            } else {
                ImmersionBar immersionBarWith2 = ImmersionBar.with(activity, fragment);
                immersionBarWith2.statusBarDarkFont(true);
                immersionBarWith2.init();
            }
        }
    }
}
