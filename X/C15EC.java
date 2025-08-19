package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.abtest.AbTestOpenPushPopupWindow;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.service.experiment.ImSocialSceneMobRepairV2;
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

/* renamed from: X.15EC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15EC extends AbstractC19824212ab<DialogFragment> {
    public DialogFragment e;
    public boolean g;
    public final JSONObject f = new JSONObject();
    public final PermissionScene h = PermissionScene.SCENE_DAILY_FIRST_ENTER_MESSAGE_TAB;

    public final void LJI() {
        if (!PushGuideTriggerModeExperiment.LIZ()) {
            return;
        }
        PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(this.h);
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
    public final boolean canShowByAppEnvironment(C112J context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1865400yX9.LIZIZ(50000)) {
            return true;
        }
        this.g = false;
        DefaultFlavorService.LIZIZ().LJJJZ();
        if (HomepageCommonService.LJII().LJIJJLI()) {
            LJFF(this, "Environment home dialog is showing");
            return false;
        }
        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
        if (abstractC1866010yY8LIZJ != null && abstractC1866010yY8LIZJ.isViewValid()) {
            if (ImEnterChatFragmentExp.LIZIZ()) {
                C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                c1736950vByLIZJ.getClass();
                if (C1736950vBy.LJII(fragmentActivityLIZJ, false)) {
                    LJFF(this, "Environment in chat room");
                    return false;
                }
            }
            this.g = true;
            LJFF(this, "Environment can show pass");
            return true;
        }
        LJFF(this, "Environment messageFragment is not valid");
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1865400yX9.LIZIZ(50000)) {
            return true;
        }
        if (!C14UK.LIZ.LIZ(context, 50000)) {
            LJFF(this, "Sync IM Frequency control not pass");
            return false;
        }
        if (HomepageCommonService.LJII().LJIJJLI()) {
            LJFF(this, "Sync home dialog is showing");
            return false;
        }
        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
        if (abstractC1866010yY8LIZJ != null && abstractC1866010yY8LIZJ.isViewValid()) {
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            boolean z = !((AbTestOpenPushPopupWindow.Data) AbTestOpenPushPopupWindow.LIZIZ.getValue()).getHasExitLogic();
            PushGuideScene pushGuideScene = PushGuideScene.FIRST_CHAT;
            pushGuideManager.getClass();
            if (!PushGuideManager.LIZLLL("enter_message_tab_center_dialog", z, pushGuideScene, false)) {
                LJFF(this, "Sync can show push guide not pass");
                return false;
            }
            LJFF(this, "Sync can show pass");
            return true;
        }
        LJFF(this, "Sync messageFragment is not valid");
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15Dw
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                final C15EC c15ec = this.LIZ;
                return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15Dz
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadFailed(FailedType failedType) {
                        Intrinsics.checkNotNullParameter(failedType, "failedType");
                        C549160LYx.LIZ(c15ec, false);
                        c15ec.LJI();
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                        IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                        PushGuideManager.LIZ.getClass();
                        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("enter_message_tab_center_dialog");
                        if (pushGuideLJIIJ != null) {
                            pushGuideLJIIJ.LJIILLIIL();
                        }
                        c15ec.e = PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(uiComponent, new C15GR() { // from class: X.15Dy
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
                                return new InterfaceC20534115Gm() { // from class: X.15E0
                                    @Override // X.InterfaceC20534115Gm
                                    public final void LIZ(DialogFragment popupDialog) {
                                        Intrinsics.checkNotNullParameter(popupDialog, "popupDialog");
                                        PushGuideManager.LIZ.getClass();
                                        PushGuide pushGuideLJIIJ2 = PushGuideManager.LJIIJ("enter_message_tab_center_dialog");
                                        if (pushGuideLJIIJ2 != null) {
                                            pushGuideLJIIJ2.LJ();
                                        }
                                    }

                                    @Override // X.InterfaceC20534115Gm
                                    public final void LIZIZ(DialogFragment popupDialog, Map map) {
                                        Intrinsics.checkNotNullParameter(popupDialog, "popupDialog");
                                    }
                                };
                            }
                        });
                        C549160LYx.LIZ(c15ec, true);
                        c15ec.LJI();
                    }
                };
            }
        };
        if (PushGuideTriggerModeExperiment.LIZ()) {
            IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
            if (!iPushApiCreateIPushApibyMonsterPlugin.isPitayaReady()) {
                C549160LYx.LIZ(this, false);
                return;
            }
            iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(this.h, iBasePushPermissionLoadStrategy);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", this.h.getScene());
            JSONObject jSONObject2 = new JSONObject();
            if (ImSocialSceneMobRepairV2.LIZ()) {
                jSONObject2.put("enter_from", "message");
            }
            jSONObject2.put("event_type", this.h.getScene());
            jSONObject.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("daily_first_enter_message_tab_show_push", jSONObject, "com.ss.android.ugc.aweme.message.widget.popview.NoticePushGuideCenterDialogAsyncTask", "com.ss.android.ugc.aweme.message.widget.popview.NoticePushGuideCenterDialogAsyncTask", "reportEnterMessageTab", "()V", "0");
            PushGuideManager.LIZ.getClass();
            C1754270vdu.LJII().LIZJ();
            this.g = true;
            return;
        }
        PushService.createIPushApibyMonsterPlugin(false).tryLoadPushPermissionGuideData(this.h, PermissionType.PERMISSION_TYPE_CUSTOMIZED, iBasePushPermissionLoadStrategy, null);
        this.g = true;
    }

    public static void LJFF(C15EC c15ec, String str) throws JSONException {
        c15ec.f.put("enter_from", c15ec.h.getScene());
        c15ec.f.put("event_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_guide_client_track", c15ec.f, "com.ss.android.ugc.aweme.message.widget.popview.NoticePushGuideCenterDialogAsyncTask", "com.ss.android.ugc.aweme.message.widget.popview.NoticePushGuideCenterDialogAsyncTask", "reportClientEventType", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // X.AbstractC19824212ab, X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (toState == PopViewState.ON_FAILED && this.g) {
            this.g = false;
            LJI();
        } else {
            C14UK.LIZ.LIZIZ(fromState, toState, 50000);
        }
    }
}
