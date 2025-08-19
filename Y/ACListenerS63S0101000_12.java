package Y;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadedFragment;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.util.List;

/* loaded from: classes5.dex */
public class ACListenerS63S0101000_12 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS63S0101000_12(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }

    public static final void onClick$0(ACListenerS63S0101000_12 aCListenerS63S0101000_12, DialogInterface dialogInterface, int i) {
        File fileRemove;
        List<File> list = ((DownloadedFragment) aCListenerS63S0101000_12.l0).c;
        if (list != null && (fileRemove = list.remove(aCListenerS63S0101000_12.i1)) != null) {
            DownloadedFragment downloadedFragment = (DownloadedFragment) aCListenerS63S0101000_12.l0;
            downloadedFragment.getClass();
            if (fileRemove.isDirectory()) {
                FileHelper.LJIJ(fileRemove);
            } else {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileRemove);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.dow25", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            downloadedFragment.refreshView();
        }
    }

    public static final void onClick$1(ACListenerS63S0101000_12 aCListenerS63S0101000_12, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(((Activity) aCListenerS63S0101000_12.l0).getPackageName());
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intent intentLIZIZ = PermissionKeeperBusinessService.LIZ().LIZIZ();
        if (intentLIZIZ == null) {
            intentLIZIZ = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uri);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) aCListenerS63S0101000_12.l0, intentLIZIZ, aCListenerS63S0101000_12.i1);
        dialogInterface.dismiss();
    }
}
