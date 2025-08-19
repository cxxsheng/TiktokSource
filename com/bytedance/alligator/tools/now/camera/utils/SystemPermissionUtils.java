package com.bytedance.alligator.tools.now.camera.utils;

import X.C1773040w8B;
import X.C1777830wFu;
import X.C1795780wir;
import X.C2260251DSa;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionMob;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS32S2300000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SystemPermissionUtils {
    public static final SystemPermissionUtils LIZ = new SystemPermissionUtils();

    public static boolean LIZLLL() {
        return LIZIZ(CukaieManifest.LIZ());
    }

    public static boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1795780wir.LIZ().LJII().LJIJJ(context);
    }

    public static boolean LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1795780wir.LIZ().LJII().LIZIZ(context);
    }

    public static boolean LIZJ(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return C1795780wir.LIZ().LJII().LJI(context, permission);
    }

    public final void LJII(final FragmentActivity activity, final Function0<Unit> onSuccess, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (Build.VERSION.SDK_INT >= 34) {
            final String str = "android.permission.READ_MEDIA_IMAGES";
            String[] strArr = (String[]) ArraysKt___ArraysKt.filterNotNull(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}).toArray(new String[0]);
            boolean zLJI = C1795780wir.LIZ().LJII().LJI(activity, "android.permission.READ_MEDIA_IMAGES");
            boolean zLJI2 = C1795780wir.LIZ().LJII().LJI(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            if (!zLJI && !zLJI2) {
                SystemPermissionMob.LJ("android.permission.READ_MEDIA_IMAGES");
                C1795780wir.LIZ().LJII().LJIIIIZZ(activity, strArr, IMomentPrivacyPermissionService.MomentPermissionScene.API_34_STORAGE_IMAGE, new Function3<Boolean, List<? extends String>, List<? extends String>, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils$requestReadImagePermissionFor34$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends String> list, List<? extends String> list2) {
                        boolean zBooleanValue = bool.booleanValue();
                        List<? extends String> grantedList = list;
                        List<? extends String> deniedList = list2;
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        if (!zBooleanValue && !grantedList.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !grantedList.contains("android.permission.READ_MEDIA_IMAGES")) {
                            FragmentActivity fragmentActivity = activity;
                            String str2 = str;
                            String string = fragmentActivity.getString(R.string.__res_0x7f112e60);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            SystemPermissionUtils.LIZ(fragmentActivity, str2, string, zBooleanValue, onSuccess, function0);
                        } else {
                            onSuccess.invoke();
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            } else {
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                onSuccess.invoke();
                return;
            }
        }
        if (C1773040w8B.LIZ(activity)) {
            String string = activity.getString(R.string.__res_0x7f112e60);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            getClass();
            LJFF(activity, "android.permission.READ_MEDIA_IMAGES", string, null, onSuccess, function0);
            return;
        }
        String string2 = activity.getString(R.string.__res_0x7f112e60);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        getClass();
        LJFF(activity, "android.permission.READ_EXTERNAL_STORAGE", string2, null, onSuccess, function0);
    }

    public static void LJIIIIZZ(FragmentActivity activity, IMomentPrivacyPermissionService.MomentPermissionScene momentPermissionScene, Function0 onSuccess, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (Build.VERSION.SDK_INT >= 30) {
            onSuccess.invoke();
            return;
        }
        String string = activity.getString(R.string.__res_0x7f112e60);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LJFF(activity, "android.permission.WRITE_EXTERNAL_STORAGE", string, momentPermissionScene, onSuccess, function0);
    }

    public static void LJFF(FragmentActivity fragmentActivity, String str, String str2, IMomentPrivacyPermissionService.MomentPermissionScene momentPermissionScene, Function0 function0, Function0 function02) {
        if (C1795780wir.LIZ().LJII().LJI(fragmentActivity, str)) {
            if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                function0.invoke();
                return;
            }
            return;
        }
        SystemPermissionMob.LJ(str);
        if (momentPermissionScene != null) {
            C1795780wir.LIZ().LJII().LJIJI(fragmentActivity, str, momentPermissionScene, new ALambdaS32S2300000_16(fragmentActivity, str, str2, function0, function02, 0));
        } else {
            C1795780wir.LIZ().LJII().LJIIL(fragmentActivity, str, new ALambdaS32S2300000_16(fragmentActivity, str, str2, function0, function02, 1));
        }
    }

    public static void LIZ(final FragmentActivity fragmentActivity, final String permission, String str, boolean z, Function0 function0, Function0 function02) {
        if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
            Lazy lazy = SystemPermissionMob.LIZ;
            Intrinsics.checkNotNullParameter(permission, "permission");
            Lazy lazy2 = SystemPermissionMob.LIZ;
            if (((Keva) lazy2.getValue()).getBoolean(permission, true)) {
                ((Keva) lazy2.getValue()).storeBoolean(permission, false);
            }
            if (z) {
                SystemPermissionMob.LIZJ(permission, "confirm");
                SystemPermissionMob.LIZLLL(permission, "confirm");
                function0.invoke();
                return;
            }
            SystemPermissionMob.LIZJ(permission, "deny");
            SystemPermissionMob.LIZLLL(permission, "deny");
            if (!C1795780wir.LIZ().LJII().LIZ(fragmentActivity, permission)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(C1795780wir.LIZ().getUiService().LIZ(new C2260251DSa(fragmentActivity, str, fragmentActivity.getString(R.string.__res_0x7f112e5a), fragmentActivity.getString(R.string.__res_0x7f112e5f), new DialogInterface.OnClickListener() { // from class: X.0w8E
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        Lazy lazy3 = SystemPermissionMob.LIZ;
                        SystemPermissionMob.LIZJ(permission, "unknown");
                        SystemPermissionMob.LIZLLL(permission, "unknown");
                        C1795780wir.LIZ().LJII().LJIIZILJ(fragmentActivity);
                    }
                }, C1777830wFu.LIZ)));
            }
            if (function02 == null) {
                return;
            }
            function02.invoke();
        }
    }
}
