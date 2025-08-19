package X;

import Y.ACListenerS65S0100000_28;
import Y.ADListenerS712S0100000_28;
import Y.ARunnableS362S0100000_26;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformShareManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.ModifyTimeLockActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hubble.api.service.DefaultHubbleSearchServiceImpl;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kEG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1315530kEG extends AbstractC1315510kEE {
    public static final /* synthetic */ int l = 0;
    public TeenagerModePresenter h;
    public int j;
    public boolean k;

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TeenCloseModeFragment";
    }

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenCloseModeFragment";
    }

    @Override // X.AbstractC1315510kEE, X.InterfaceC1313670kBG
    public final void onFailed() {
        super.onFailed();
        xV(false);
    }

    @Override // X.AbstractC1315510kEE, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        TeenagerModePresenter teenagerModePresenter = this.h;
        if (teenagerModePresenter != null) {
            teenagerModePresenter.LIZJ = null;
        }
        if (this.k && this.j == 1) {
            C817460VvJ.LJ(3, 2);
        }
    }

    @Override // X.AbstractC1315510kEE, X.InterfaceC1313670kBG
    public final void onSuccess() {
        C1315320kDv c1315320kDv;
        super.onSuccess();
        xV(true);
        Boolean bool = Boolean.TRUE;
        wV(this.c);
        FragmentActivity activity = getActivity();
        if (activity != null && (true ^ (activity instanceof ModifyTimeLockActivity))) {
            activity.onBackPressed();
        }
        C1315290kDs c1315290kDsLIZ = C1315290kDs.LIZ();
        synchronized (c1315290kDsLIZ) {
            c1315320kDv = c1315290kDsLIZ.LIZ.get("TimeLockEnterFragmentV2");
        }
        if (c1315320kDv != null) {
            c1315320kDv.LIZJ(bool);
        }
        this.k = false;
    }

    public final Map<String, String> FV() {
        String stringExtra;
        String str;
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        if (BV() == 0) {
            int i = this.j;
            if (i == 1) {
                renamedArrayMap.put("target", "unlock_time_lock");
            } else if (i == 2) {
                renamedArrayMap.put("target", "change_password");
            }
        } else if (BV() == 1) {
            int i2 = this.j;
            if (i2 == 1) {
                renamedArrayMap.put("target", "exit_teen_mode");
                if (getActivity().getIntent().hasExtra("enter_from")) {
                    stringExtra = getActivity().getIntent().getStringExtra("enter_from");
                } else {
                    stringExtra = "";
                }
                renamedArrayMap.put("teen_mode_method", stringExtra);
            } else if (i2 == 2) {
                renamedArrayMap.put("target", "change_password");
            }
        }
        if (TimeLockRuler.isTeenModeON()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        renamedArrayMap.put("is_teen_mode", str);
        return renamedArrayMap;
    }

    @Override // X.AbstractC1314610kCm
    public final void AV(String str) {
        DmtStatusView dmtStatusView;
        uV();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C1315200kDj.LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check password ");
        sb.append(str);
        CrashlyticsWrapper.log("TimeLockEnterFragmentV2", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && this.h != null && getActivity() != null && (dmtStatusView = this.g) != null) {
            dmtStatusView.showLoading();
            int i = this.j;
            if (i == 2) {
                this.h.LIZ(null, str, "change_time_lock_password");
            } else {
                if (i != 1) {
                    return;
                }
                this.h.LIZIZ(str, BV(), 0, null);
            }
        }
    }

    @Override // X.AbstractC1314610kCm
    public final void xV(boolean z) {
        String str;
        String str2;
        Map<String, String> mapFV = FV();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapFV.put("is_success", str);
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str2 = "android_fallback";
        } else {
            str2 = "";
        }
        mapFV.put("teen_special_version", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password", mapFV, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TeenCloseModeFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TeenCloseModeFragment", "mobSubmitPassword", "(Z)V", "0");
        if (this.j == 1 && this.k) {
            C817460VvJ.LJ(3, !z ? 1 : 0);
        }
    }

    @Override // X.AbstractC1314610kCm
    public final void zV(View view) {
        String curUserId;
        Set<String> stringSet = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_close_mode", 1).getStringSet("has_shown", new HashSet());
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            curUserId = iAccountServiceLIZLLL.userService().getCurUserId();
        } else {
            curUserId = "";
        }
        if (!stringSet.contains(curUserId)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                final boolean z = false;
                BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(activity, null, null, false, false, 16, null);
                final LinearLayout linearLayout = new LinearLayout(activity);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder();
                builder.LIZLLL = basicPanelDefaultHeader;
                builder.LJ = linearLayout;
                builder.allowHeaderFloating(true);
                builder.useToneBg(false);
                builder.isExpandable(false);
                builder.LJIJJLI = false;
                builder.autoSwitchDayNight(false);
                builder.backgroundDimEnable(true);
                DuxBasicPanel duxBasicPanelBuild = builder.build();
                basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS65S0100000_28(duxBasicPanelBuild, 26));
                linearLayout.addView(LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0a72, (ViewGroup) null), -1, -2);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.be9);
                if (AppContextManager.INSTANCE.isHubble()) {
                    DefaultHubbleSearchServiceImpl.LJIIL().LIZ();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS65S0100000_28(duxBasicPanelBuild, 27));
                duxBasicPanelBuild.setOnDismissListener(new ADListenerS712S0100000_28(this, 4));
                duxBasicPanelBuild.show(requireActivity().getSupportFragmentManager(), "teen_close_mode");
                TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0hd1
                    @Override // java.lang.Runnable
                    public final void run() {
                        String curUserId2;
                        C1315530kEG c1315530kEG = this.a;
                        final LinearLayout linearLayout2 = linearLayout;
                        boolean z2 = z;
                        c1315530kEG.getClass();
                        Set<String> stringSet2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_close_mode", 1).getStringSet("has_shown", new HashSet());
                        IAccountService iAccountServiceLIZLLL2 = AccountService.LIZLLL();
                        if (iAccountServiceLIZLLL2 != null) {
                            curUserId2 = iAccountServiceLIZLLL2.userService().getCurUserId();
                        } else {
                            curUserId2 = "";
                        }
                        stringSet2.add(curUserId2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_close_mode", 1).storeStringSet("has_shown", stringSet2);
                        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.m4u);
                        if (!z2) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f081640);
                            lightenImageRequestBuilderLoad.autoPlayAnimations(false);
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display(new AbstractC1215580hd3() { // from class: X.0hd2
                                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, final Animatable animatable) {
                                    if (animatable instanceof AnimatedDrawable2) {
                                        ((AnimatedDrawable2) animatable).setAnimationListener(new C1215600hd5() { // from class: X.0hd4
                                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                            public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
                                                animatable.stop();
                                                if (animatedDrawable2 != null) {
                                                    animatedDrawable2.jumpToFrame(0);
                                                }
                                            }
                                        });
                                    }
                                    if (animatable != null) {
                                        TimonTransmit.android_view_View_postDelayed(linearLayout2, new ARunnableS362S0100000_26(animatable, 0), 400L);
                                    }
                                }
                            });
                            return;
                        }
                        DefaultHubbleSearchServiceImpl.LJIIL().LJ();
                        throw null;
                    }
                });
                return;
            }
            return;
        }
        super.zV(view);
    }

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        String str3;
        int i;
        int i2;
        super.onViewCreated(view, bundle);
        boolean z = false;
        ((AbstractC817160Vup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub)).setColorMode(0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0cv_res_0x7f0aabd6);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0cu_res_0x7f0aabd5);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.g = dmtStatusView;
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getActivity()));
        int i3 = getArguments().getInt("type_close", 0);
        this.j = i3;
        if (i3 == 1) {
            if (TeenServiceProxy.INSTANCE.getMultiAppAdapter().LIZIZ()) {
                ParentalPlatformShareManager.LIZIZ();
            }
            if (BV() == 0) {
                CrashlyticsWrapper.log("TimeLockEnterFragmentV2", "turn off time lock");
            } else if (BV() == 1) {
                CrashlyticsWrapper.log("TimeLockEnterFragmentV2", "turn off teen mode");
                this.k = true;
            }
            if (BV() == 0) {
                i = R.string.__res_0x7f118b70;
            } else {
                i = R.string.__res_0x7f118a70;
            }
            textView.setText(getString(i));
            if (BV() == 0 || (BV() == 1 && !TimeLockRuler.isTimeLockOn() && AccountProxyService.userService().isLogin())) {
                i2 = R.string.__res_0x7f118b6f;
            } else {
                i2 = R.string.__res_0x7f118945;
            }
            textView2.setText(getString(i2));
            str = "exit_teen_mode";
        } else if (i3 == 2) {
            CrashlyticsWrapper.log("TimeLockEnterFragmentV2", "change pwd");
            textView.setText(getString(R.string.__res_0x7f118b7b));
            textView2.setText(getString(R.string.__res_0x7f118b77));
            str = "change_password";
        } else {
            str = null;
        }
        if (BV() == 0) {
            str2 = "time_lock";
        } else {
            str2 = "teen_mode";
        }
        if (this.j == 1) {
            z = true;
        }
        C1315250kDo.LJ(view, str2, z, str);
        TeenagerModePresenter teenagerModePresenter = new TeenagerModePresenter();
        this.h = teenagerModePresenter;
        teenagerModePresenter.LIZJ = this;
        Map<String, String> mapFV = FV();
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str3 = "android_fallback";
        } else {
            str3 = "";
        }
        mapFV.put("teen_special_version", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password_page_show", mapFV, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TeenCloseModeFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TeenCloseModeFragment", "mobPageShow", "()V", "0");
        if (this.j == 1 && this.k) {
            C817460VvJ.LJFF(3);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0a5d, viewGroup, false);
    }
}
