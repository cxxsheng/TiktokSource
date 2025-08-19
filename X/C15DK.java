package X;

import android.app.Dialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15DK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15DK implements IBasePushPermissionLoadStrategy<IPushPermissionGuideData> {
    public final WeakReference<FragmentActivity> LIZ;
    public final C15GR LIZIZ;

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final PermissionType getPermissionType() {
        return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
    }

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
        return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DN
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadFailed(FailedType failedType) {
                Intrinsics.checkNotNullParameter(failedType, "failedType");
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                if (iGoldBoosterServiceLIZ != null) {
                    iGoldBoosterServiceLIZ.sendPushGuidePopupCallbackEvent(0, String.valueOf(failedType.getReason()));
                }
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                FragmentManager supportFragmentManager;
                FragmentActivity fragmentActivity;
                IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                WeakReference<FragmentActivity> weakReference = this.LIZ.LIZ;
                if (weakReference != null && (fragmentActivity = weakReference.get()) != null && !fragmentActivity.isFinishing()) {
                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                } else {
                    supportFragmentManager = null;
                }
                if (supportFragmentManager == null) {
                    if (iGoldBoosterServiceLIZ != null) {
                        iGoldBoosterServiceLIZ.sendPushGuidePopupCallbackEvent(0, "fragmentManager is null");
                    }
                    PushService.createIPushApibyMonsterPlugin(false).reportDialogShowFailedEvent(uiComponent.getEnterFrom(), uiComponent, "fragmentManager error");
                    return;
                }
                DialogFragment dialogFragmentMakeDefaultPushPermissionGuideDialog = PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(uiComponent, this.LIZ.LIZIZ);
                if (dialogFragmentMakeDefaultPushPermissionGuideDialog != null) {
                    dialogFragmentMakeDefaultPushPermissionGuideDialog.showNow(supportFragmentManager, "PushPermissionGuideDialog");
                    Dialog dialog = dialogFragmentMakeDefaultPushPermissionGuideDialog.getDialog();
                    if (dialog != null && dialog.isShowing()) {
                        if (iGoldBoosterServiceLIZ == null) {
                            return;
                        }
                        iGoldBoosterServiceLIZ.sendPushGuidePopupCallbackEvent(1, null);
                        return;
                    } else {
                        if (iGoldBoosterServiceLIZ == null) {
                            return;
                        }
                        iGoldBoosterServiceLIZ.sendPushGuidePopupCallbackEvent(0, "dialog show fail");
                        return;
                    }
                }
                if (iGoldBoosterServiceLIZ == null) {
                    return;
                }
                iGoldBoosterServiceLIZ.sendPushGuidePopupCallbackEvent(0, "dialog is null");
            }
        };
    }

    public C15DK(FragmentActivity activity, C15DT c15dt) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZIZ = new C15DS();
        this.LIZ = new WeakReference<>(activity);
        this.LIZIZ = c15dt;
    }
}
