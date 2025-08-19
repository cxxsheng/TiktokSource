package X;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;

/* renamed from: X.15DP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15DP implements IBasePushPermissionLoadStrategy<IPushPermissionGuideData> {
    public final String LIZ;

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final PermissionType getPermissionType() {
        return PermissionType.PERMISSION_TYPE_CUSTOMIZED;
    }

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
        return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DO
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadFailed(FailedType failedType) {
                EventBusWrapper.post(new C20526815Dr(this.LIZ.LIZ, 1, failedType.getReason()));
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                FragmentManager supportFragmentManager;
                IPushPermissionGuideData iPushPermissionGuideData2 = iPushPermissionGuideData;
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity instanceof FragmentActivity) {
                    supportFragmentManager = ((FragmentActivity) validTopActivity).getSupportFragmentManager();
                } else {
                    supportFragmentManager = null;
                }
                if (supportFragmentManager == null) {
                    PushService.createIPushApibyMonsterPlugin(false).reportDialogShowFailedEvent(iPushPermissionGuideData2.getEnterFrom(), iPushPermissionGuideData2, "fragmentManager error");
                    return;
                }
                DialogFragment dialogFragmentMakeDefaultPushPermissionGuideDialog = PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(iPushPermissionGuideData2, (C15GR) null);
                if (dialogFragmentMakeDefaultPushPermissionGuideDialog == null) {
                    return;
                }
                dialogFragmentMakeDefaultPushPermissionGuideDialog.showNow(supportFragmentManager, "PushPermissionGuideDialog");
                EventBusWrapper.post(new C20526815Dr(this.LIZ.LIZ, 0, "success"));
            }
        };
    }

    public C15DP(String str) {
        this.LIZ = str;
    }
}
