package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionType;
import java.lang.ref.WeakReference;

/* renamed from: X.15DJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15DJ implements IBasePushPermissionLoadStrategy<IPushPermissionGuideData> {
    public final WeakReference<FragmentActivity> LIZ;
    public final WeakReference<Fragment> LIZIZ;
    public final C15DS LIZJ = new C15DS();

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final PermissionType getPermissionType() {
        return PermissionType.PERMISSION_TYPE_CUSTOMIZED;
    }

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
        return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DM
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadFailed(FailedType failedType) {
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onLoadSucceed(com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r6) {
                /*
                    r5 = this;
                    com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r6 = (com.ss.android.ugc.awemepushapi.IPushPermissionGuideData) r6
                    kotlin.Lazy r0 = com.ss.android.ugc.awemepushapi.settings.PushGuideFailedMigrateExperiment.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    r2 = 0
                    if (r0 == 0) goto L59
                    android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
                    boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
                    if (r0 == 0) goto L1f
                    androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
                    androidx.fragment.app.FragmentManager r2 = r1.getSupportFragmentManager()
                L1f:
                    r4 = 0
                    if (r2 != 0) goto L30
                    com.ss.android.ugc.awemepushapi.IPushApi r2 = com.ss.android.ugc.awemepushlib.interaction.PushService.createIPushApibyMonsterPlugin(r4)
                    java.lang.String r1 = r6.getEnterFrom()
                    java.lang.String r0 = "fragmentManager error"
                    r2.reportDialogShowFailedEvent(r1, r6, r0)
                L2f:
                    return
                L30:
                    java.lang.String r3 = "PushPermissionGuideDialog"
                    androidx.fragment.app.Fragment r1 = r2.findFragmentByTag(r3)
                    boolean r0 = r1 instanceof androidx.fragment.app.DialogFragment
                    if (r0 == 0) goto L4a
                    androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
                    android.app.Dialog r0 = r1.getDialog()
                    boolean r0 = r0.isShowing()
                    if (r0 == 0) goto L4a
                L46:
                    r1.showNow(r2, r3)
                    return
                L4a:
                    com.ss.android.ugc.awemepushapi.IPushApi r1 = com.ss.android.ugc.awemepushlib.interaction.PushService.createIPushApibyMonsterPlugin(r4)
                    X.15DJ r0 = r5.LIZ
                    X.15DS r0 = r0.LIZJ
                    androidx.fragment.app.DialogFragment r1 = r1.makeDefaultPushPermissionGuideDialog(r6, r0)
                    if (r1 == 0) goto L2f
                    goto L46
                L59:
                    X.15DJ r0 = r5.LIZ
                    java.lang.ref.WeakReference<androidx.fragment.app.FragmentActivity> r0 = r0.LIZ
                    if (r0 == 0) goto L71
                    java.lang.Object r1 = r0.get()
                    androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
                    if (r1 == 0) goto L71
                    boolean r0 = r1.isFinishing()
                    if (r0 != 0) goto L71
                    androidx.fragment.app.FragmentManager r2 = r1.getSupportFragmentManager()
                L71:
                    X.15DJ r0 = r5.LIZ
                    java.lang.ref.WeakReference<androidx.fragment.app.Fragment> r0 = r0.LIZIZ
                    if (r0 == 0) goto L1f
                    java.lang.Object r1 = r0.get()
                    androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
                    if (r1 == 0) goto L1f
                    boolean r0 = r1.isResumed()
                    if (r0 == 0) goto L1f
                    androidx.fragment.app.FragmentManager r2 = r1.getChildFragmentManager()
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C15DM.onLoadSucceed(java.lang.Object):void");
            }
        };
    }

    public C15DJ(Fragment fragment) {
        this.LIZIZ = new WeakReference<>(fragment);
    }

    public C15DJ(FragmentActivity fragmentActivity) {
        this.LIZ = new WeakReference<>(fragmentActivity);
    }
}
