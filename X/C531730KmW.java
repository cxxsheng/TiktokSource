package X;

import android.app.Activity;
import android.content.Intent;
import android.provider.MediaStore;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0KmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531730KmW {
    public static void LIZIZ(Activity activity) {
        if (!"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116708);
            return;
        }
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 2048);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.app50", "startGalleryActivityByPick", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116706);
        }
    }

    public static boolean LIZ(Activity activity, Fragment fragment, int i) {
        if (!"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116708);
            return false;
        }
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        try {
            if (fragment != null) {
                fragment.startActivityForResult(intent, i);
                return true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.app50", "stgalac", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116706);
            return false;
        }
    }
}
