package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarPopViewTrigger;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ImSocialSceneMobRepairV2;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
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
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15EB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15EB extends AbstractC19824012aZ<DialogFragment> {
    public DialogFragment e;
    public boolean f;

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public final void LJI() {
        if (!PushGuideTriggerModeExperiment.LIZ()) {
            return;
        }
        PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_ENTER_FRIEND_TAB);
    }

    public static C1BXO LJFF(LifecycleOwner lifecycleOwner) {
        C1BXO c1bxo;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        if (!(lifecycleOwner instanceof C1BXO) || (c1bxo = (C1BXO) lifecycleOwner) == null || !Intrinsics.areEqual(c1bxo.Gv(), "friend_moment")) {
            return null;
        }
        return c1bxo;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Object objLJFF;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.e == null || (objLJFF = LJFF(context.LIZIZ)) == null || !(objLJFF instanceof Fragment) || (fragment = (Fragment) objLJFF) == null) {
            return null;
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        DialogFragment dialogFragment = this.e;
        if (dialogFragment != null) {
            dialogFragment.showNow(childFragmentManager, "PushPermissionGuideDialog");
        }
        return this.e;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        IIMService iIMService;
        IExternalInnerPushService innerPushService;
        Intrinsics.checkNotNullParameter(context, "context");
        C1BXO c1bxoLJFF = LJFF(context.LIZIZ);
        if (c1bxoLJFF == null) {
            return false;
        }
        boolean zLJIJJLI = HomepageCommonService.LJII().LJIJJLI();
        boolean zIsEmpty = PopViewManager.LJI(FamiliarPopViewTrigger.LIZ).isEmpty();
        if (zLJIJJLI || c1bxoLJFF.getCurrentAweme() == null || (iIMService = IMProxy.get()) == null || (innerPushService = iIMService.getInnerPushService()) == null || !innerPushService.LJIJ() || !zIsEmpty) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        IIMService iIMService;
        IExternalInnerPushService innerPushService;
        Intrinsics.checkNotNullParameter(context, "context");
        C1BXO c1bxoLJFF = LJFF(context.LIZIZ);
        if (c1bxoLJFF == null) {
            return false;
        }
        boolean zLJIJJLI = HomepageCommonService.LJII().LJIJJLI();
        boolean zIsEmpty = PopViewManager.LJI(FamiliarPopViewTrigger.LIZ).isEmpty();
        if (!zLJIJJLI && c1bxoLJFF.getCurrentAweme() != null && (iIMService = IMProxy.get()) != null && (innerPushService = iIMService.getInnerPushService()) != null && innerPushService.LJJ() && zIsEmpty) {
            return true;
        }
        this.f = false;
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15Dv
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                final C15EB c15eb = this.LIZ;
                return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15Du
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadFailed(FailedType failedType) {
                        Intrinsics.checkNotNullParameter(failedType, "failedType");
                        C549160LYx.LIZ(c15eb, false);
                        c15eb.LJI();
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                        IExternalInnerPushService innerPushService;
                        IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                        IIMService iIMService = IMProxy.get();
                        if (iIMService != null && (innerPushService = iIMService.getInnerPushService()) != null) {
                            innerPushService.LJII();
                        }
                        c15eb.e = PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(uiComponent, new C15GR() { // from class: X.15Ds
                            @Override // X.InterfaceC20533815Gj
                            public final InterfaceC20534015Gl LIZ() {
                                return null;
                            }

                            @Override // X.InterfaceC20533815Gj
                            public final C15E7 LIZIZ() {
                                return null;
                            }

                            @Override // X.InterfaceC320030CZq
                            public final Map<String, Object> LIZLLL() {
                                return null;
                            }

                            @Override // X.InterfaceC20533815Gj
                            public final InterfaceC20534115Gm LIZJ() {
                                return new InterfaceC20534115Gm() { // from class: X.15Dt
                                    @Override // X.InterfaceC20534115Gm
                                    public final void LIZ(DialogFragment popupDialog) {
                                        IExternalInnerPushService innerPushService2;
                                        Intrinsics.checkNotNullParameter(popupDialog, "popupDialog");
                                        IIMService iIMService2 = IMProxy.get();
                                        if (iIMService2 != null && (innerPushService2 = iIMService2.getInnerPushService()) != null) {
                                            innerPushService2.LJJIFFI();
                                        }
                                    }

                                    @Override // X.InterfaceC20534115Gm
                                    public final void LIZIZ(DialogFragment popupDialog, Map map) {
                                        Intrinsics.checkNotNullParameter(popupDialog, "popupDialog");
                                    }
                                };
                            }
                        });
                        C549160LYx.LIZ(c15eb, true);
                        c15eb.LJI();
                    }
                };
            }
        };
        if (PushGuideTriggerModeExperiment.LIZ()) {
            if (!iPushApiCreateIPushApibyMonsterPlugin.isPitayaReady()) {
                C549160LYx.LIZ(this, false);
                return;
            }
            PermissionScene permissionScene = PermissionScene.SCENE_ENTER_FRIEND_TAB;
            iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(permissionScene, iBasePushPermissionLoadStrategy);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", permissionScene.getScene());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event_type", permissionScene.getScene());
            if (ImSocialSceneMobRepairV2.LIZ()) {
                jSONObject2.put("enter_from", "homepage_familiar");
            }
            jSONObject.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_friend_tab_show_push", jSONObject, "com.ss.android.ugc.aweme.familiar.pop.NoticePushGuideDialogAsyncTask", "com.ss.android.ugc.aweme.familiar.pop.NoticePushGuideDialogAsyncTask", "reportEnterFriendTab", "()V", "0");
            this.f = true;
            return;
        }
        iPushApiCreateIPushApibyMonsterPlugin.tryLoadPushPermissionGuideData(PermissionScene.SCENE_ENTER_FRIEND_TAB, PermissionType.PERMISSION_TYPE_CUSTOMIZED, iBasePushPermissionLoadStrategy, null);
        this.f = true;
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if (toState == PopViewState.ON_FAILED && this.f) {
            this.f = false;
            LJI();
        }
    }
}
