package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.experiment.ImSocialSceneMobRepairV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushapi.settings.PushGuideTriggerModeExperiment;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15ED, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ED extends AbstractC19824212ab<DialogFragment> {
    public DialogFragment e;
    public boolean f;

    public C15ED() {
        new JSONObject();
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        AbstractC1866010yY8 abstractC1866010yY8LIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.e == null || (abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context)) == null) {
            return null;
        }
        DialogFragment dialogFragment = this.e;
        if (dialogFragment != null) {
            dialogFragment.showNow(abstractC1866010yY8LIZJ.getChildFragmentManager(), "PushPermissionGuideDialog");
        }
        return this.e;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1865400yX9.LIZIZ(60000)) {
            return true;
        }
        DefaultFlavorService.LIZIZ().LJJJJZI();
        boolean zLJIJJLI = HomepageCommonService.LJII().LJIJJLI();
        if (ImEnterChatFragmentExp.LIZIZ()) {
            C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
            c1736950vByLIZJ.getClass();
            if (C1736950vBy.LJII(fragmentActivityLIZJ, false)) {
                IMLog.i("in chat room by fragment not show");
                return false;
            }
        }
        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
        if (abstractC1866010yY8LIZJ == null) {
            return false;
        }
        if (abstractC1866010yY8LIZJ.isViewValid() && !zLJIJJLI) {
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            PlatformAbility.LIZIZ.getSocialNotice().LJJLIIIJLJLI();
            if (pushGuideManager.LIZJ("message_tab")) {
                return true;
            }
        }
        this.f = false;
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15Dx
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                final C15ED c15ed = this.LIZ;
                return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15EE
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadFailed(FailedType failedType) {
                        Intrinsics.checkNotNullParameter(failedType, "failedType");
                        C549160LYx.LIZ(c15ed, false);
                        c15ed.getClass();
                        PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_ENTER_MESSAGE_TAB);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v15, types: [T, androidx.fragment.app.DialogFragment] */
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                        Object obj;
                        IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                        C15ED c15ed2 = c15ed;
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(uiComponent, new C15DS());
                        }
                        c15ed2.e = (DialogFragment) callScope.getCallResult().value;
                        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bonLoadSucceed ");
                        Map<String, Object> extraData = uiComponent.getExtraData();
                        if (extraData != null) {
                            obj = extraData.get("layout_type");
                        } else {
                            obj = null;
                        }
                        sb.append(obj);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        C549160LYx.LIZ(c15ed, true);
                        c15ed.getClass();
                        PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_ENTER_MESSAGE_TAB);
                    }
                };
            }
        };
        if (PushGuideTriggerModeExperiment.LIZ()) {
            if (!iPushApiCreateIPushApibyMonsterPlugin.isPitayaReady()) {
                C549160LYx.LIZ(this, false);
                return;
            }
            PermissionScene permissionScene = PermissionScene.SCENE_ENTER_MESSAGE_TAB;
            iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(permissionScene, iBasePushPermissionLoadStrategy);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", permissionScene.getScene());
            JSONObject jSONObject2 = new JSONObject();
            if (ImSocialSceneMobRepairV2.LIZ()) {
                jSONObject2.put("enter_from", "message");
            }
            jSONObject2.put("event_type", permissionScene.getScene());
            jSONObject.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_message_tab_show_push", jSONObject, "com.ss.android.ugc.aweme.message.widget.popview.NoticePushGuideDialogAsyncTask", "com.ss.android.ugc.aweme.message.widget.popview.NoticePushGuideDialogAsyncTask", "reportEnterMessageTab", "()V", "0");
            this.f = true;
            return;
        }
        iPushApiCreateIPushApibyMonsterPlugin.tryLoadPushPermissionGuideData(PermissionScene.SCENE_ENTER_MESSAGE_TAB, PermissionType.PERMISSION_TYPE_CUSTOMIZED, iBasePushPermissionLoadStrategy, null);
        this.f = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1022400cbT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canShowBySync(X.C112J r8) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.14UK r0 = X.C14UK.LIZ
            r1 = 60000(0xea60, float:8.4078E-41)
            boolean r0 = r0.LIZ(r8, r1)
            r6 = 0
            if (r0 != 0) goto L12
            return r6
        L12:
            boolean r1 = X.C1865400yX9.LIZIZ(r1)
            r0 = 1
            if (r1 == 0) goto L1a
            return r0
        L1a:
            com.ss.android.ugc.aweme.api.IHomepageService r0 = com.ss.android.ugc.aweme.service.HomepageCommonService.LJII()
            boolean r4 = r0.LJIJJLI()
            X.0yY8 r0 = X.C1865400yX9.LIZJ(r8)
            if (r0 == 0) goto L96
            boolean r3 = r0.isViewValid()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushBannerStructCache.LIZ
            if (r0 != 0) goto L97
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L51
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushBannerFrequencyControl.LIZ()
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.value = r0
        L51:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L97
            r5 = 1
        L60:
            if (r3 == 0) goto L96
            if (r4 != 0) goto L96
            com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager r1 = com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager.LIZ
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.157D r0 = r0.getSocialNotice()
            r0.LJJLIIIJLJLI()
            r1.getClass()
            java.lang.String r0 = "message_tab"
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager.LJFF(r0)
            if (r0 == 0) goto L96
            long r3 = java.lang.System.currentTimeMillis()
            X.15HL r0 = new X.15HL
            r0.<init>()
            com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide$NoticeGuideShowInfo r0 = r0.LJIIL()
            long r0 = r0.getLastShowTimeInDay()
            long r3 = r3 - r0
            r1 = 86400(0x15180, double:4.26873E-319)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L96
            if (r5 == 0) goto L96
            r6 = 1
        L96:
            return r6
        L97:
            r5 = 0
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15ED.canShowBySync(X.112J):boolean");
    }

    @Override // X.AbstractC19824212ab, X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if (toState == PopViewState.ON_FAILED && this.f) {
            this.f = false;
            PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_ENTER_MESSAGE_TAB);
        }
    }
}
