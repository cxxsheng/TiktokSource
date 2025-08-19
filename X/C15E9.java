package X;

import android.os.BaseBundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.goldbooster_api.popup.GoldBoosterTrigger;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15E9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15E9 extends AbstractC19824012aZ<DialogFragment> {
    public DialogFragment e;

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        DialogFragment dialogFragment = this.e;
        if (dialogFragment != null && fragmentActivityLIZJ != null) {
            dialogFragment.showNow(fragmentActivityLIZJ.getSupportFragmentManager(), "PushPermissionGuideDialog");
            return this.e;
        }
        return null;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.LIZJ() != null) {
            return !r0.isFinishing();
        }
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        String string;
        MainActivityTabService mainActivityTabServiceLJI;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            ALog.i("GoldBoosterPushGuide", "is teen_mode");
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            ALog.i("GoldBoosterPushGuide", "not login");
            return false;
        }
        GoldBoosterTrigger goldBoosterTrigger = GoldBoosterTrigger.LIZ;
        goldBoosterTrigger.getClass();
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(goldBoosterTrigger));
        if (baseBundle == null || (string = baseBundle.getString(Scene.SCENE_SERVICE)) == null) {
            string = "";
        }
        if (!Intrinsics.areEqual(string, PermissionScene.SCENE_AFTER_SEND_GOLD_COIN.getScene()) || ((mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI()) != null && mainActivityTabServiceLJI.LLIIL(context.LIZJ()))) {
            if (C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
                ALog.i("GoldBoosterPushGuide", "has open notification");
                return false;
            }
            if (context.LIZJ() == null) {
                return false;
            }
            return !r0.isFinishing();
        }
        ALog.i("GoldBoosterPushGuide", "not in familiar tab");
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) throws JSONException, NumberFormatException {
        String string;
        int i;
        String string2;
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        GoldBoosterTrigger goldBoosterTrigger = GoldBoosterTrigger.LIZ;
        goldBoosterTrigger.getClass();
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(goldBoosterTrigger));
        if (baseBundle == null || (string = baseBundle.getString(Scene.SCENE_SERVICE)) == null) {
            string = "";
        }
        if (baseBundle != null) {
            i = baseBundle.getInt("coin_amount");
        } else {
            i = -1;
        }
        if (baseBundle == null || (string2 = baseBundle.getString("event_author_id")) == null) {
            string2 = "";
        }
        final PermissionScene permissionSceneLIZ = C15ER.LIZ(string);
        final IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(permissionSceneLIZ, new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15D4
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                final C15E9 c15e9 = this.LIZ;
                final IPushApi iPushApi = iPushApiCreateIPushApibyMonsterPlugin;
                final PermissionScene permissionScene = permissionSceneLIZ;
                return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DE
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadFailed(FailedType failedType) {
                        Intrinsics.checkNotNullParameter(failedType, "failedType");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("strategy has onLoadFailed: ");
                        sb.append(failedType.getReason());
                        ALog.i("GoldBoosterPushGuide", StringBuilderCache.release(sb));
                        C15E9 c15e92 = c15e9;
                        IPushApi iPushApi2 = iPushApi;
                        Intrinsics.checkNotNull(iPushApi2);
                        PermissionScene permissionScene2 = permissionScene;
                        c15e92.getClass();
                        if (permissionScene2 != null) {
                            iPushApi2.unregisterPitayaPushPermissionGuideTriggerListener(permissionScene2);
                        }
                        C549160LYx.LIZ(c15e9, false);
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                        IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                        c15e9.e = PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(uiComponent, new C15DS());
                        C15E9 c15e92 = c15e9;
                        IPushApi iPushApi2 = iPushApi;
                        Intrinsics.checkNotNull(iPushApi2);
                        PermissionScene permissionScene2 = permissionScene;
                        c15e92.getClass();
                        if (permissionScene2 != null) {
                            iPushApi2.unregisterPitayaPushPermissionGuideTriggerListener(permissionScene2);
                        }
                        C549160LYx.LIZ(c15e9, true);
                    }
                };
            }
        });
        try {
            if (HostSetupWatcher.INSTANCE.isHostSetup()) {
                JSONObject jSONObject = new JSONObject();
                if (!Intrinsics.areEqual(string2, "")) {
                    j = Long.parseLong(string2);
                } else {
                    j = 0;
                }
                if (Intrinsics.areEqual(string, PermissionScene.SCENE_AFTER_SEND_GOLD_COIN.getScene()) && i > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("coin_amount", i);
                    jSONObject2.put("event_author_id", j);
                    jSONObject.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    jSONObject.put("enter_from", "homepage_familiar");
                    HashMap map = new HashMap();
                    map.put("__need_pass_other_fields__", String.valueOf(jSONObject));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(string, map, "com.ss.android.ugc.aweme.goldbooster.popup.GoldBoosterPushGuideDialogAsyncTask", "com.ss.android.ugc.aweme.goldbooster.popup.GoldBoosterPushGuideDialogAsyncTask", "reportPushGuideDialogEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                    return;
                }
                ALog.i("GoldBoosterPushGuide", "goldNum should > 0");
                Intrinsics.checkNotNull(iPushApiCreateIPushApibyMonsterPlugin);
                iPushApiCreateIPushApibyMonsterPlugin.unregisterPitayaPushPermissionGuideTriggerListener(permissionSceneLIZ);
                C549160LYx.LIZ(this, false);
                return;
            }
            ALog.i("GoldBoosterPushGuide", "pitaya is not ready ");
            Intrinsics.checkNotNull(iPushApiCreateIPushApibyMonsterPlugin);
            iPushApiCreateIPushApibyMonsterPlugin.unregisterPitayaPushPermissionGuideTriggerListener(permissionSceneLIZ);
            C549160LYx.LIZ(this, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.po.gol14", "ruasta", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception: ");
            sb.append(e.getMessage());
            ALog.e("GoldBoosterPushGuide", StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(iPushApiCreateIPushApibyMonsterPlugin);
            iPushApiCreateIPushApibyMonsterPlugin.unregisterPitayaPushPermissionGuideTriggerListener(permissionSceneLIZ);
            C549160LYx.LIZ(this, false);
        }
    }
}
