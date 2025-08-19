package Y;

import X.C0IZ9;
import X.C0JDJ;
import X.C473260IaP;
import X.C482310Ip0;
import X.C489560J1r;
import X.C490650J5w;
import X.RunnableC492810JEe;
import android.view.LayoutInflater;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.permission.MglServerPermission;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionModel;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionSettingConfig;
import com.bytedance.bdp.app.miniapp.se.debug.ProjectSettingsActivity;
import com.bytedance.bdp.app.miniapp.se.facialverify.FacialVerifyProtocolActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.minigame.merge.miniapp.subscribe.SubscriptionSettingsActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.view.AppbrandSwitch;
import com.tt.miniapphost.util.TimeMeter;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class AObjectS302S0100000_11 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$4(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        return ((MiniGameActivityProxyHelper) aObjectS302S0100000_11.l0).lambda$doOnCreateForUnity$3((TimeMeter) obj);
    }

    public static final Object invoke$5(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        return ((MiniGameActivityProxyHelper) aObjectS302S0100000_11.l0).lambda$doOnCreateForUnity$6((Integer) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    public AObjectS302S0100000_11(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((C490650J5w) aObjectS302S0100000_11.l0).f.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((ProjectSettingsActivity) aObjectS302S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((IpcBaseCallback) aObjectS302S0100000_11.l0).onResponse(0, "", obj);
        return null;
    }

    public static final Object invoke$11(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((IpcBaseCallback) aObjectS302S0100000_11.l0).onResponse(0, "", obj);
        return null;
    }

    public static final Object invoke$12(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((com.minigame.merge.miniapp.settings.ProjectSettingsActivity) aObjectS302S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((SubscriptionSettingsActivity) aObjectS302S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((FacialVerifyProtocolActivity) aObjectS302S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((com.minigame.merge.miniapp.facialverify.FacialVerifyProtocolActivity) aObjectS302S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((PermissionSettingActivity) aObjectS302S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public AObjectS302S0100000_11(PermissionSettingActivity permissionSettingActivity, int i) {
        this.$t = i;
        switch (i) {
            case 6:
            case 7:
                this.l0 = permissionSettingActivity;
                break;
            default:
                this.l0 = permissionSettingActivity;
                break;
        }
    }

    public static final Object invoke$16(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((LaunchScheduler) ((C489560J1r) aObjectS302S0100000_11.l0).getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(2, ExitReason.CAPSULE_BTN, "GameNotReady");
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        Runnable runnable = (Runnable) aObjectS302S0100000_11.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new ARunnableS148S0000000_11(1));
        callScope.on(2, runnable);
        callScope.on(4, new ARunnableS148S0000000_11(1));
        callScope.on(5, new ARunnableS148S0000000_11(1));
        callScope.on(6, new ARunnableS148S0000000_11(1));
        return callScope.onDefault(runnable);
    }

    public static final Object invoke$7(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        ((PermissionSettingActivity) aObjectS302S0100000_11.l0).finish();
        BdpAppContext bdpAppContext = ((PermissionSettingActivity) aObjectS302S0100000_11.l0).f;
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_privacy_setting_page_click", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("click_type", "back");
        c473260IaPLIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        RunnableC492810JEe runnableC492810JEe = (RunnableC492810JEe) aObjectS302S0100000_11.l0;
        CallScope callScope = (CallScope) obj;
        runnableC492810JEe.getClass();
        callScope.on(3, new ARunnableS147S0000000_10(11));
        callScope.on(2, new ARunnableS347S0100000_11(runnableC492810JEe, 33));
        callScope.on(4, new ARunnableS147S0000000_10(11));
        callScope.on(5, new ARunnableS147S0000000_10(11));
        return callScope.onDefault(new ARunnableS347S0100000_11(runnableC492810JEe, 34));
    }

    public static final Object invoke$8(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        String str;
        final PermissionSettingActivity permissionSettingActivity = (PermissionSettingActivity) aObjectS302S0100000_11.l0;
        final SubscribeFeedSettingInfoModel subscribeFeedSettingInfoModel = (SubscribeFeedSettingInfoModel) obj;
        permissionSettingActivity.getClass();
        AObjectS302S0100000_11 aObjectS302S0100000_112 = null;
        if (subscribeFeedSettingInfoModel != null) {
            final boolean zIsSubscribe = subscribeFeedSettingInfoModel.isSubscribe();
            PermissionSettingActivity.PermissionData permissionData = new PermissionSettingActivity.PermissionData(-1, subscribeFeedSettingInfoModel.getSubSwitchTitle(), zIsSubscribe, subscribeFeedSettingInfoModel.getSubSwitchDesc(), false, true, aObjectS302S0100000_112);
            final AppbrandSwitch appbrandSwitch = (AppbrandSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(permissionSettingActivity.W3(LayoutInflater.from(permissionSettingActivity), (LinearLayout) permissionSettingActivity.findViewById(R.id.nmt), permissionData, new C0JDJ(permissionSettingActivity)), R.id.qw__res_0x7f0a7000);
            appbrandSwitch.setToggleInterceptor(new AppbrandSwitch.ToggleInterceptor() { // from class: X.0J5t
                @Override // com.tt.miniapp.view.AppbrandSwitch.ToggleInterceptor
                public final boolean intercept() {
                    String str2;
                    String str3;
                    final PermissionSettingActivity permissionSettingActivity2 = permissionSettingActivity;
                    final AppbrandSwitch appbrandSwitch2 = appbrandSwitch;
                    SubscribeFeedSettingInfoModel subscribeFeedSettingInfoModel2 = subscribeFeedSettingInfoModel;
                    boolean z = zIsSubscribe;
                    permissionSettingActivity2.getClass();
                    boolean zIsChecked = appbrandSwitch2.isChecked();
                    final SubscribeFeedTemplateModel subscribeTemplate = subscribeFeedSettingInfoModel2.getSubscribeTemplate();
                    final SubscribeFeedModel subscribeFeedModel = new SubscribeFeedModel(null, null, Boolean.FALSE, Boolean.TRUE);
                    if (!zIsChecked) {
                        BdpPool.runOnMain(new Runnable() { // from class: X.0J5u
                            @Override // java.lang.Runnable
                            public final void run() {
                                PermissionSettingActivity permissionSettingActivity3 = permissionSettingActivity2;
                                final CompoundButton compoundButton = appbrandSwitch2;
                                ((SubscribeFeedService) permissionSettingActivity3.f.getService(SubscribeFeedService.class)).showInternalSubscribeFeedDialog(permissionSettingActivity3, new C0JDC() { // from class: X.0J5v
                                    @Override // X.C0JDC
                                    public final void onDialogShowResult(int i, String str4) {
                                        CompoundButton compoundButton2 = compoundButton;
                                        if (i == 0) {
                                            compoundButton2.setChecked(true);
                                        }
                                    }
                                }, "setting", subscribeFeedModel, subscribeTemplate);
                            }
                        });
                    } else {
                        ((SubscribeFeedService) permissionSettingActivity2.f.getService(SubscribeFeedService.class)).requestUnsubscribeFeed(subscribeFeedModel, new Function2() { // from class: X.0J5s
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                boolean z2;
                                String str4;
                                PermissionSettingActivity permissionSettingActivity3 = permissionSettingActivity2;
                                CompoundButton compoundButton = appbrandSwitch2;
                                Integer num = (Integer) obj2;
                                String str5 = (String) obj3;
                                permissionSettingActivity3.getClass();
                                if (num.intValue() == DefLocalErrorCode.success.code) {
                                    z2 = true;
                                    str4 = "取消订阅成功";
                                } else {
                                    z2 = false;
                                    str4 = "取消订阅失败";
                                }
                                DuxToast.showText(permissionSettingActivity3, str4, 17, 0, 0, 0, 0);
                                if (z2) {
                                    compoundButton.setChecked(false);
                                    return null;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("request unSubscribeFeed failed, code=");
                                sb.append(num);
                                sb.append(", msg");
                                sb.append(str5);
                                BdpLogger.i("PermissionSettingActivity", StringBuilderCache.release(sb));
                                return null;
                            }
                        });
                    }
                    if (!appbrandSwitch2.isChecked()) {
                        str2 = "open";
                    } else {
                        str2 = "close";
                    }
                    BdpAppContext bdpAppContext = permissionSettingActivity2.f;
                    if (z) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    C482310Ip0.LJJIJIIJI(bdpAppContext, "feedplay_auth", str3, str2);
                    return true;
                }
            });
            if (zIsSubscribe) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            BdpAppContext bdpAppContext = permissionSettingActivity.f;
            int i = C482310Ip0.LIZIZ;
            C473260IaP c473260IaP = new C473260IaP("mp_privacy_btn_show", bdpAppContext, null, null);
            c473260IaP.LIZ.kv("btn_type", "feedplay_auth");
            c473260IaP.LIZ.kv("btn_status", str);
            c473260IaP.LIZ();
        }
        return null;
    }

    public static final Object invoke$9(AObjectS302S0100000_11 aObjectS302S0100000_11, Object obj) {
        boolean z;
        String str;
        final PermissionSettingActivity permissionSettingActivity = (PermissionSettingActivity) aObjectS302S0100000_11.l0;
        MglServerPermissionModel mglServerPermissionModel = (MglServerPermissionModel) obj;
        AObjectS302S0100000_11 aObjectS302S0100000_112 = null;
        if (mglServerPermissionModel != null) {
            LinearLayout linearLayout = (LinearLayout) permissionSettingActivity.findViewById(R.id.nmt);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(permissionSettingActivity);
            if (mglServerPermissionModel.getAuthRecords() != null) {
                for (final MglServerPermission mglServerPermission : mglServerPermissionModel.getAuthRecords()) {
                    MglServerPermissionSettingConfig settingItemConfig = mglServerPermission.getSettingItemConfig();
                    if (settingItemConfig != null) {
                        if (mglServerPermission.getAuthStatus() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        PermissionSettingActivity.PermissionData permissionData = new PermissionSettingActivity.PermissionData(-1, settingItemConfig.getTitle(), z, settingItemConfig.getSubTitle(), settingItemConfig.isLongSubTitle(), settingItemConfig.isSingleGroup(), aObjectS302S0100000_112);
                        ((HashMap) permissionSettingActivity.h).put(mglServerPermission.getScope(), Boolean.valueOf(permissionData.isGranted));
                        final AppbrandSwitch appbrandSwitch = (AppbrandSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(permissionSettingActivity.W3(layoutInflaterFrom, linearLayout, permissionData, new C0JDJ(permissionSettingActivity)), R.id.qw__res_0x7f0a7000);
                        String scope = mglServerPermission.getScope();
                        String[] strArrSplit = mglServerPermission.getScope().split("\\.");
                        if (strArrSplit.length > 0) {
                            scope = strArrSplit[strArrSplit.length - 1];
                        }
                        final String str2 = scope;
                        final boolean z2 = z;
                        appbrandSwitch.setToggleInterceptor(new AppbrandSwitch.ToggleInterceptor() { // from class: X.0JDZ
                            /* JADX WARN: Removed duplicated region for block: B:12:0x007b  */
                            /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
                            /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
                            /* JADX WARN: Removed duplicated region for block: B:9:0x0075  */
                            @Override // com.tt.miniapp.view.AppbrandSwitch.ToggleInterceptor
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final boolean intercept() {
                                /*
                                    r17 = this;
                                    r0 = r17
                                    com.minigame.merge.miniapp.permission.PermissionSettingActivity r10 = r1
                                    com.tt.miniapp.view.AppbrandSwitch r3 = r2
                                    com.byted.mgl.merge.service.api.permission.MglServerPermission r2 = r3
                                    java.lang.String r1 = r4
                                    boolean r0 = r5
                                    r10.getClass()
                                    boolean r5 = r3.isChecked()
                                    r8 = 1
                                    if (r5 != 0) goto L87
                                    boolean r4 = r2.getSettingPopup()
                                    if (r4 == 0) goto L89
                                    java.util.HashMap r14 = new java.util.HashMap
                                    r14.<init>()
                                    com.bytedance.bdp.appbase.context.BdpAppContext r4 = r10.f
                                    com.bytedance.bdp.appbase.core.IAppInfo r6 = r4.getAppInfo()
                                    java.lang.String r5 = r6.getAppName()
                                    java.lang.String r4 = "mp_name"
                                    r14.put(r4, r5)
                                    java.lang.String r5 = "launch_from"
                                    java.lang.String r4 = r6.getLaunchFrom()
                                    r14.put(r5, r4)
                                    java.lang.String r5 = "location"
                                    java.lang.String r4 = r6.getLocation()
                                    r14.put(r5, r4)
                                    java.lang.String r5 = "scene"
                                    java.lang.String r4 = r6.getScene()
                                    r14.put(r5, r4)
                                    com.bytedance.bdp.bdpbase.manager.BdpManager r5 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
                                    java.lang.Class<com.byted.mgl.merge.service.api.aweme.BdpAwemeService> r4 = com.byted.mgl.merge.service.api.aweme.BdpAwemeService.class
                                    com.bytedance.bdp.bdpbase.service.IBdpService r9 = r5.getService(r4)
                                    com.byted.mgl.merge.service.api.aweme.BdpAwemeService r9 = (com.byted.mgl.merge.service.api.aweme.BdpAwemeService) r9
                                    com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig r11 = r2.getPopupConfig()
                                    com.bytedance.bdp.appbase.context.BdpAppContext r4 = r10.f
                                    com.bytedance.bdp.appbase.core.IAppInfo r4 = r4.getAppInfo()
                                    java.lang.String r12 = r4.getAppId()
                                    java.lang.String r13 = "setting"
                                    X.0JDa r15 = new X.0JDa
                                    r15.<init>(r10, r2, r3)
                                    r9.showAuthDialog(r10, r11, r12, r13, r14, r15)
                                L6f:
                                    boolean r2 = r3.isChecked()
                                    if (r2 != 0) goto L84
                                    java.lang.String r3 = "open"
                                L77:
                                    com.bytedance.bdp.appbase.context.BdpAppContext r2 = r10.f
                                    if (r0 == 0) goto L81
                                    java.lang.String r0 = "1"
                                L7d:
                                    X.C482310Ip0.LJJIJIIJI(r2, r1, r0, r3)
                                    return r8
                                L81:
                                    java.lang.String r0 = "0"
                                    goto L7d
                                L84:
                                    java.lang.String r3 = "close"
                                    goto L77
                                L87:
                                    r7 = 2
                                    goto L8a
                                L89:
                                    r7 = 1
                                L8a:
                                    java.util.HashSet r12 = new java.util.HashSet
                                    r12.<init>()
                                    com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel r6 = new com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel
                                    java.lang.String r4 = r2.getScope()
                                    r6.<init>(r4, r7)
                                    r12.add(r6)
                                    com.bytedance.bdp.bdpbase.manager.BdpManager r6 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
                                    java.lang.Class<com.byted.mgl.merge.service.api.aweme.BdpAwemeService> r4 = com.byted.mgl.merge.service.api.aweme.BdpAwemeService.class
                                    com.bytedance.bdp.bdpbase.service.IBdpService r11 = r6.getService(r4)
                                    com.byted.mgl.merge.service.api.aweme.BdpAwemeService r11 = (com.byted.mgl.merge.service.api.aweme.BdpAwemeService) r11
                                    com.bytedance.bdp.appbase.context.BdpAppContext r4 = r10.f
                                    com.bytedance.bdp.appbase.core.IAppInfo r4 = r4.getAppInfo()
                                    java.lang.String r13 = r4.getAppId()
                                    java.lang.String r14 = "setting"
                                    com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig r4 = r2.getPopupConfig()
                                    java.lang.String r15 = r4.getAuthEntity()
                                    X.0JDY r4 = new X.0JDY
                                    r4.<init>()
                                    r16 = r4
                                    r11.requestSubscribeServerPermissions(r12, r13, r14, r15, r16)
                                    goto L6f
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0JDZ.intercept():boolean");
                            }
                        });
                        if (z) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        BdpAppContext bdpAppContext = permissionSettingActivity.f;
                        int i = C482310Ip0.LIZIZ;
                        C473260IaP c473260IaP = new C473260IaP("mp_privacy_btn_show", bdpAppContext, null, null);
                        c473260IaP.LIZ.kv("btn_type", scope);
                        c473260IaP.LIZ.kv("btn_status", str);
                        c473260IaP.LIZ();
                    }
                }
            }
        } else {
            permissionSettingActivity.getClass();
        }
        return null;
    }
}
