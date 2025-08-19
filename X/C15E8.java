package X;

import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager;
import com.ss.android.ugc.push.permission_dialog.popview.AfterCommentPushGuideTrigger;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15E8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15E8 extends AbstractC19824012aZ<DialogFragment> {
    public DialogFragment e;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentActivity fragmentActivityLIZJ;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.e != null && (fragmentActivityLIZJ = context.LIZJ()) != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
            DialogFragment dialogFragment = this.e;
            if (dialogFragment != null) {
                dialogFragment.showNow(supportFragmentManager, "PushPermissionGuideDialog");
            }
            return this.e;
        }
        return null;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        AfterCommentPushGuideTrigger afterCommentPushGuideTrigger = AfterCommentPushGuideTrigger.LIZ;
        afterCommentPushGuideTrigger.getClass();
        BaseBundle bundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(afterCommentPushGuideTrigger));
        if (bundle == null) {
            bundle = new Bundle();
        }
        String string = bundle.getString("extra_data");
        if (string == null) {
            string = "";
        }
        if (!TextUtils.isEmpty(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pop1.AfterCommentPushGuideDialogAsyncTask", "ruasta", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else {
            jSONObject = null;
        }
        IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15DG
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                final C15E8 c15e8 = this.LIZ;
                return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DF
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadFailed(FailedType failedType) {
                        Intrinsics.checkNotNullParameter(failedType, "failedType");
                        C549160LYx.LIZ(c15e8, false);
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                        IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                        c15e8.e = PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(uiComponent, new C15DS());
                        C549160LYx.LIZ(c15e8, true);
                    }
                };
            }
        };
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        PushPermissionDialogManager.LIZLLL(PermissionScene.SCENE_AFTER_COMMENT, PermissionType.PERMISSION_TYPE_CUSTOMIZED, iBasePushPermissionLoadStrategy, jSONObject);
    }
}
