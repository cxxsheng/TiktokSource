package Y;

import X.C19578011bz;
import X.C19589911du;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AContinuationS315S0200000_35 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS315S0200000_35 aContinuationS315S0200000_35, Task task) {
        Context context = (Context) aContinuationS315S0200000_35.l0;
        DownloadInfo downloadInfo = (DownloadInfo) aContinuationS315S0200000_35.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(downloadInfo.getSavePath());
        sb.append(File.separator);
        sb.append(downloadInfo.getName());
        C19589911du.LIZIZ(context, StringBuilderCache.release(sb));
        return null;
    }

    public static final Object then$0(AContinuationS315S0200000_35 aContinuationS315S0200000_35, Task task) {
        Uri uriFromFile;
        Context context = ((C19578011bz) aContinuationS315S0200000_35.l0).LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "access$getContext$p$s297536014(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((DownloadInfo) aContinuationS315S0200000_35.l1).getSavePath());
        sb.append(File.separator);
        sb.append(((DownloadInfo) aContinuationS315S0200000_35.l1).getName());
        String filePath = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(1);
        File file = new File(filePath);
        if (Build.VERSION.SDK_INT >= 24) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(context.getPackageName());
            sb2.append(".fileprovider");
            String strRelease = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNull(file);
            uriFromFile = FileProvider.getUriForFile(context, strRelease, file);
        } else {
            uriFromFile = Uri.fromFile(file);
        }
        intent.setDataAndType(uriFromFile, "application/pdf");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, Intent.createChooser(intent, context.getResources().getString(R.string.__res_0x7f1164b7)));
            return null;
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.do.com45.ut.dow35", "oplocpdffi", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            DmtToast.makeNeutralToast(context, context.getResources().getString(R.string.__res_0x7f116590)).show();
            return null;
        }
    }

    public AContinuationS315S0200000_35(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
