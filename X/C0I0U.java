package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.unionview.GoogleDialogGuideLoadStrategy$requestPushPermissionByGoogleAlert$1;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0I0U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I0U implements IBasePushPermissionLoadStrategy<IPushPermissionGuideData> {
    public final WeakReference<Activity> LIZ;
    public final IPushPermissionRequestCallback LIZIZ;
    public volatile boolean LIZJ;
    public final TransmitHandler LIZLLL;

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final PermissionType getPermissionType() {
        return PermissionType.PERMISSION_TYPE_CUSTOMIZED;
    }

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
        return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.0I0V
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadFailed(FailedType failedType) {
                Intrinsics.checkNotNullParameter(failedType, "failedType");
                this.LIZ.getClass();
                CrashlyticsWrapper.log(4, "GoogleDialogGuideLoadStrategy", "load failed, try load origin dialog");
                this.LIZ.LIZIZ();
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                this.LIZ.getClass();
                CrashlyticsWrapper.log(4, "GoogleDialogGuideLoadStrategy", "load success, try load google dialog");
                C0I0U c0i0u = this.LIZ;
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new GoogleDialogGuideLoadStrategy$requestPushPermissionByGoogleAlert$1(uiComponent, c0i0u.LIZ(), c0i0u, null), 3, null);
            }
        };
    }

    public final Activity LIZ() {
        Activity activity;
        WeakReference<Activity> weakReference = this.LIZ;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
            return validTopActivity;
        }
        return activity;
    }

    public final void LIZIZ() {
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
        final Activity activityLIZ = LIZ();
        TimonTransmit.android_app_Activity_runOnUiThread(activityLIZ, new Runnable() { // from class: X.0I0W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PushService.createIPushApibyMonsterPlugin(false).requestPushPermission(activityLIZ, this.LIZIZ);
            }
        });
    }

    public C0I0U(Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GoogleDialogGuideLoadStrategy_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZLLL = transmitHandler2;
        this.LIZ = new WeakReference<>(activity);
        this.LIZIZ = iPushPermissionRequestCallback;
        transmitHandler2.postDelayed(new Runnable() { // from class: X.0I0T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                HashMap map = new HashMap();
                PermissionScene permissionScene = PermissionScene.SCENE_NEW_DEVICE_COLD_LAUNCH;
                map.put("show_reason", permissionScene.getScene());
                C15GE.LIZIZ(permissionScene.getScene(), "time_out", map);
                this.a.LIZIZ();
            }
        }, 4000L);
    }
}
