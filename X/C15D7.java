package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15D7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15D7 implements IBasePushPermissionLoadStrategy<IPushPermissionGuideData> {
    public final WeakReference<FragmentActivity> LIZ;
    public final C15DS LIZIZ;

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final PermissionType getPermissionType() {
        return PermissionType.PERMISSION_TYPE_CUSTOMIZED;
    }

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
        return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15D8
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadFailed(FailedType failedType) {
                Intrinsics.checkNotNullParameter(failedType, "failedType");
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                FragmentActivity fragmentActivity = this.LIZ.LIZ.get();
                if (fragmentActivity != null) {
                    PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushBottomNotice(fragmentActivity, uiComponent, this.LIZ.LIZIZ);
                }
            }
        };
    }

    public C15D7(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = new WeakReference<>(activity);
        this.LIZIZ = new C15DS();
    }
}
