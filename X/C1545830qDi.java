package X;

import Y.ACListenerS246S0200000_11;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.webkit.PermissionRequest;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545830qDi {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Activity activity, final PermissionRequest permissionRequest) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (permissionRequest != null) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            String[] resources = permissionRequest.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            for (String str : resources) {
                if (Intrinsics.areEqual(str, "android.webkit.resource.VIDEO_CAPTURE")) {
                    arrayList.add(str);
                    arrayList2.add("android.permission.CAMERA");
                }
                if (Intrinsics.areEqual(str, "android.webkit.resource.AUDIO_CAPTURE")) {
                    arrayList.add(str);
                    arrayList2.add("android.permission.RECORD_AUDIO");
                }
            }
            if ((!arrayList.isEmpty()) && arrayList.size() >= 2) {
                if (EzPermission.isAllGranted(activity, "android.permission.CAMERA", "android.permission.RECORD_AUDIO")) {
                    LIZIZ(activity, permissionRequest, arrayList, 1);
                    return;
                }
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity);
                ezPermissionRequestBuilderWith.permissions(arrayList2);
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0qDj
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        if (z) {
                            C1545830qDi.LIZIZ(activity, permissionRequest, arrayList, 1);
                        }
                    }
                });
                return;
            }
            if (!(!arrayList.isEmpty()) || arrayList.size() != 1) {
                return;
            }
            if (Intrinsics.areEqual(arrayList.get(0), "android.webkit.resource.VIDEO_CAPTURE")) {
                if (EzPermission.isAllGranted(activity, "android.permission.CAMERA")) {
                    LIZIZ(activity, permissionRequest, arrayList, 2);
                    return;
                }
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith2 = EzPermission.with(activity);
                ezPermissionRequestBuilderWith2.permissions(arrayList2);
                ezPermissionRequestBuilderWith2.request(new PermissionResultListener() { // from class: X.0qDk
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        if (z) {
                            C1545830qDi.LIZIZ(activity, permissionRequest, arrayList, 2);
                        }
                    }
                });
                return;
            }
            if (!Intrinsics.areEqual(arrayList.get(0), "android.webkit.resource.AUDIO_CAPTURE")) {
                return;
            }
            if (EzPermission.isAllGranted(activity, "android.permission.RECORD_AUDIO")) {
                LIZIZ(activity, permissionRequest, arrayList, 3);
                return;
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith3 = EzPermission.with(activity);
            ezPermissionRequestBuilderWith3.permissions(arrayList2);
            ezPermissionRequestBuilderWith3.request(new PermissionResultListener() { // from class: X.0qDl
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    if (z) {
                        C1545830qDi.LIZIZ(activity, permissionRequest, arrayList, 3);
                    }
                }
            });
        }
    }

    public static void LIZIZ(Context context, PermissionRequest permissionRequest, List list, int i) {
        String string = context.getString(R.string.__res_0x7f11b88f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (i != 2) {
            if (i == 3) {
                string = context.getString(R.string.__res_0x7f11b88e);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        } else {
            string = context.getString(R.string.__res_0x7f11b88d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AlertDialog.Builder(context).setMessage(string).setPositiveButton(context.getString(R.string.__res_0x7f1186f3), new ACListenerS246S0200000_11(permissionRequest, (PermissionRequest) list, (List<String>) 1)).setNegativeButton(context.getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0qDm
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).create());
    }
}
