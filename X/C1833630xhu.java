package X;

import Y.ACListenerS539S0100000_10;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0xhu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833630xhu {
    public static boolean LIZIZ(Context context) {
        return PlatformAbility.LIZIZ.getPermission().LJ(context, "android.permission.RECORD_AUDIO");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.12Jm] */
    public static void LIZ(final Activity activity, String str, final Callback<Boolean> callback) {
        PlatformAbility.LIZIZ.getPermission().LJFF(activity, str, new Function3() { // from class: X.12Jm
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
                String string;
                Callback callback2 = callback;
                Activity activity2 = activity;
                if (((Boolean) obj).booleanValue()) {
                    if (callback2 != null) {
                        callback2.run(Boolean.TRUE);
                    }
                } else {
                    AlertDialog.Builder builder = new AlertDialog.Builder(activity2, R.style.Theme_AppCompat_Light_Dialog_Alert);
                    builder.setTitle(R.string.__res_0x7f113bfc);
                    String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b44);
                    Object[] objArr = new Object[1];
                    try {
                        string = activity2.getResources().getString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(activity2.getPackageManager(), activity2.getPackageName(), 0).applicationInfo.labelRes);
                    } catch (PackageManager.NameNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.app71", "gappna", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        string = null;
                    }
                    objArr[0] = string;
                    builder.setMessage(String.format(string2, objArr));
                    builder.setPositiveButton(R.string.__res_0x7f11459e, new ACListenerS539S0100000_10(activity2, 4));
                    builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0dcV
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.cancel();
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.create());
                    if (callback2 != null) {
                        callback2.run(Boolean.FALSE);
                        return null;
                    }
                }
                return null;
            }
        });
    }
}
