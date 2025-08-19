package X;

import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.popview.AfterSharePopViewTrigger;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15EA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15EA extends AbstractC19824212ab<DialogFragment> {
    public DialogFragment e;
    public boolean f;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1865400yX9.LIZIZ(1);
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1865400yX9.LIZIZ(1);
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentActivity fragmentActivityLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.e != null && (fragmentActivityLIZJ = context.LIZJ()) != null) {
            DialogFragment dialogFragment = this.e;
            if (dialogFragment != null) {
                dialogFragment.showNow(fragmentActivityLIZJ.getSupportFragmentManager(), "PushPermissionGuideDialog");
            }
            return this.e;
        }
        return null;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15DI
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                final C15EA c15ea = this.LIZ;
                return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DH
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadFailed(FailedType failedType) {
                        Intrinsics.checkNotNullParameter(failedType, "failedType");
                        C549160LYx.LIZ(c15ea, false);
                        c15ea.getClass();
                        PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_SHARE_IM);
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                        IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                        c15ea.e = PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(uiComponent, new C15DS());
                        C549160LYx.LIZ(c15ea, true);
                        c15ea.getClass();
                        PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_SHARE_IM);
                    }
                };
            }
        };
        if (!iPushApiCreateIPushApibyMonsterPlugin.isPitayaReady()) {
            C549160LYx.LIZ(this, false);
            return;
        }
        iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_SHARE_IM, iBasePushPermissionLoadStrategy);
        AfterSharePopViewTrigger afterSharePopViewTrigger = AfterSharePopViewTrigger.LIZ;
        afterSharePopViewTrigger.getClass();
        BaseBundle bundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(afterSharePopViewTrigger));
        if (bundle == null) {
            bundle = new Bundle();
        }
        String string = bundle.getString("__need_pass_other_fields__");
        if (string == null) {
            string = "";
        }
        if (!TextUtils.isEmpty(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.w.pop1.AfterSharePushGuideDialogAsyncTask", "reportAfterShareIm", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put("event_type", PermissionScene.SCENE_AFTER_SHARE_IM.getScene());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("enter_from", "message");
        jSONObject2.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_after_share_im", jSONObject2, "com.ss.android.ugc.aweme.message.widget.popview.AfterSharePushGuideDialogAsyncTask", "com.ss.android.ugc.aweme.message.widget.popview.AfterSharePushGuideDialogAsyncTask", "reportAfterShareIm", "()V", "0");
        this.f = true;
    }

    @Override // X.AbstractC19824212ab, X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if (toState == PopViewState.ON_FAILED && this.f) {
            this.f = false;
            PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_SHARE_IM);
        }
    }
}
