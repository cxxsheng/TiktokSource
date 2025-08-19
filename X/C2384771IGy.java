package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384771IGy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final FragmentActivity fragmentActivity, final Function0 onCheckPermissionConfirm) {
        final AFLambdaS350S0000000_52 onPermissionsGranted = AFLambdaS350S0000000_52.get$arr$(389);
        final AFLambdaS350S0000000_52 onCheckPermissionCanceled = AFLambdaS350S0000000_52.get$arr$(390);
        Intrinsics.checkNotNullParameter(onPermissionsGranted, "onPermissionsGranted");
        Intrinsics.checkNotNullParameter(onCheckPermissionConfirm, "onCheckPermissionConfirm");
        Intrinsics.checkNotNullParameter(onCheckPermissionCanceled, "onCheckPermissionCanceled");
        if (fragmentActivity != null) {
            CreativePermissionManager.LJJIIJ();
            CreativePermissionManager.LJJI(fragmentActivity, new String[]{"android.permission.RECORD_AUDIO"}, 4, new PermissionResultListener() { // from class: X.07wl
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    if (grantedList.isEmpty() && deniedList.isEmpty()) {
                        return;
                    }
                    if (!deniedList.isEmpty()) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ECIMPermissionRequestUtil$requestAudioPermission$4_onResult");
                        final FragmentActivity fragmentActivity2 = fragmentActivity;
                        final Function0<Unit> function0 = onCheckPermissionConfirm;
                        final Function0<Unit> function02 = onCheckPermissionCanceled;
                        transmitHandler.post(new Runnable() { // from class: X.07wm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1DSH.LIZJ(fragmentActivity2, function0, function02);
                            }
                        });
                        return;
                    }
                    onPermissionsGranted.invoke();
                }
            });
        }
    }
}
