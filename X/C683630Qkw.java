package X;

import Y.ACListenerS543S0100000_16;
import Y.ACListenerS5S0310000_16;
import android.content.DialogInterface;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683630Qkw {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((Build.VERSION.SDK_INT >= 30 && AppContextManager.INSTANCE.getApplicationContext().getApplicationInfo().targetSdkVersion >= 30) || TargetSdkAdaptKt.needAdaptToTarget33() || CreativePermissionManager.LJIIJJI(10, activity)) {
            return true;
        }
        return false;
    }

    public static void LJ(final FragmentActivity activity, final Function0 onPermissionsGranted, final Function0 onPermissionCanceled) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onPermissionsGranted, "onPermissionsGranted");
        Intrinsics.checkNotNullParameter(onPermissionCanceled, "onPermissionCanceled");
        final String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE"};
        CreativePermissionManager.LJJIIJ();
        CreativePermissionManager.LJJI(activity, strArr, 6, new PermissionResultListener() { // from class: X.07wf
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (grantedList.isEmpty() && deniedList.isEmpty()) {
                    return;
                }
                if (!deniedList.isEmpty()) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "EcommercePermissionUtils$requestStoragePermission$1_onResult");
                    final FragmentActivity fragmentActivity = activity;
                    final String[] strArr2 = strArr;
                    final Function0<Unit> function0 = onPermissionsGranted;
                    final Function0<Unit> function02 = onPermissionCanceled;
                    transmitHandler.post(new Runnable() { // from class: X.07wg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C683630Qkw.LIZ(fragmentActivity, function0, function02, strArr2);
                        }
                    });
                    return;
                }
                onPermissionsGranted.invoke();
            }
        });
    }

    public static void LIZ(FragmentActivity fragmentActivity, Function0 function0, final Function0 function02, String[] strArr) {
        if (LIZJ(fragmentActivity)) {
            function0.invoke();
            return;
        }
        boolean zLJIJI = CreativePermissionManager.LJIJI(fragmentActivity, strArr);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = fragmentActivity.getResources().getString(R.string.__res_0x7f110662);
        c1drd.LIZ(fragmentActivity.getResources().getString(R.string.__res_0x7f110cca), new ACListenerS543S0100000_16(function02, 3));
        c1drd.LIZIZ(fragmentActivity.getResources().getString(R.string.__res_0x7f111e64), new ACListenerS5S0310000_16(fragmentActivity, function02, function0, zLJIJI, 1));
        c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0Qkx
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                function02.invoke();
            }
        };
        CreativeStyleDialogFactory.LIZ(fragmentActivity, 1601, c1drd).show();
    }

    public static void LIZIZ(final FragmentActivity activity, final Function0 function0, final Function0 function02, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final List listLJI = CreativePermissionManager.LJI(activity, 6, !z);
        if (Build.VERSION.SDK_INT >= 34 && !((ArrayList) listLJI).contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            function0.invoke();
            return;
        }
        ArrayList arrayList = (ArrayList) listLJI;
        if (arrayList.isEmpty()) {
            function0.invoke();
            return;
        }
        final boolean zLJIJI = CreativePermissionManager.LJIJI(activity, (String[]) arrayList.toArray(new String[0]));
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = activity.getResources().getString(R.string.__res_0x7f110662);
        c1drd.LIZ(activity.getResources().getString(R.string.__res_0x7f110cca), new ACListenerS543S0100000_16(function02, 4));
        c1drd.LIZIZ(activity.getResources().getString(R.string.__res_0x7f111e64), new DialogInterface.OnClickListener() { // from class: X.0QNL
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (zLJIJI) {
                    function02.invoke();
                    CreativePermissionManager.LJJ(activity, null);
                } else {
                    C683630Qkw.LIZLLL(activity, z, listLJI, function0, function02);
                }
            }
        });
        c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0Qky
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                function02.invoke();
            }
        };
        CreativeStyleDialogFactory.LIZ(activity, 1601, c1drd).show();
    }

    public static void LIZLLL(final FragmentActivity activity, final boolean z, List permissions, final Function0 onPermissionsGranted, final Function0 onPermissionCanceled) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(onPermissionsGranted, "onPermissionsGranted");
        Intrinsics.checkNotNullParameter(onPermissionCanceled, "onPermissionCanceled");
        CreativePermissionManager.LJJIIJ();
        CreativePermissionManager.LJJI(activity, (String[]) permissions.toArray(new String[0]), 4, new PermissionResultListener() { // from class: X.07wj
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z2, List<String> grantedList, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (grantedList.isEmpty() && deniedList.isEmpty()) {
                    return;
                }
                if (!deniedList.isEmpty()) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "EcommercePermissionUtils$requestRWPermissions$1_onResult");
                    final FragmentActivity fragmentActivity = activity;
                    final boolean z3 = z;
                    final Function0<Unit> function0 = onPermissionsGranted;
                    final Function0<Unit> function02 = onPermissionCanceled;
                    transmitHandler.post(new Runnable() { // from class: X.07wk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C683630Qkw.LIZIZ(fragmentActivity, function0, function02, z3);
                        }
                    });
                    return;
                }
                onPermissionsGranted.invoke();
            }
        });
    }
}
