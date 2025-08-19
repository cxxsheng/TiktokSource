package X;

import Y.ACListenerS543S0100000_16;
import Y.ACListenerS5S0310000_16;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qkz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683660Qkz {
    public static InterfaceC428000Gjb LIZ;

    public static void LIZIZ(final FragmentActivity activity, final Function0 onPermissionsGranted, final Function0 onPermissionCanceled, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onPermissionsGranted, "onPermissionsGranted");
        Intrinsics.checkNotNullParameter(onPermissionCanceled, "onPermissionCanceled");
        final String[] strArr = new String[1];
        if (z) {
            str = "android.permission.WRITE_EXTERNAL_STORAGE";
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        strArr[0] = str;
        CreativePermissionManager.LJJIIJ();
        CreativePermissionManager.LJJI(activity, strArr, 4, new PermissionResultListener() { // from class: X.07wh
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z2, List<String> grantedList, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (grantedList.isEmpty() && deniedList.isEmpty()) {
                    return;
                }
                if (!deniedList.isEmpty()) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "EcommerceIMPermissionUtils$requestStoragePermission$1_onResult");
                    final FragmentActivity fragmentActivity = activity;
                    final String[] strArr2 = strArr;
                    final Function0<Unit> function0 = onPermissionsGranted;
                    final Function0<Unit> function02 = onPermissionCanceled;
                    transmitHandler.post(new Runnable() { // from class: X.07wi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C683660Qkz.LIZ(fragmentActivity, function0, function02, strArr2);
                        }
                    });
                    return;
                }
                onPermissionsGranted.invoke();
            }
        });
    }

    public static void LIZ(FragmentActivity activity, Function0 function0, final Function0 function02, String[] strArr) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (CreativePermissionManager.LJIIJJI(10, activity)) {
            function0.invoke();
            return;
        }
        boolean zLJIJI = CreativePermissionManager.LJIJI(activity, strArr);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = activity.getResources().getString(R.string.__res_0x7f110662);
        c1drd.LIZ(activity.getResources().getString(R.string.__res_0x7f110cca), new ACListenerS543S0100000_16(function02, 28));
        c1drd.LIZIZ(activity.getResources().getString(R.string.__res_0x7f111e64), new ACListenerS5S0310000_16(activity, function0, function02, zLJIJI, 2));
        c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0Ql0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                function02.invoke();
            }
        };
        CreativeStyleDialogFactory.LIZ(activity, 1601, c1drd).show();
    }
}
