package X;

import Y.ACListenerS260S0200000_39;
import Y.ACListenerS561S0100000_39;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11b4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19572311b4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DownloadInfo a;
    public final /* synthetic */ C19572211b3 b;

    @Override // java.lang.Runnable
    public final void run() {
        Activity currentActivity;
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(this.a);
        if (nativeModelByInfo != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null && !currentActivity.isFinishing()) {
            this.b.LIZIZ = true;
            String title = this.a.getTitle();
            DmtDialog.Builder builder = new DmtDialog.Builder(currentActivity);
            builder.setTitle(title);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(title);
            sb.append(currentActivity.getString(R.string.__res_0x7f11261f));
            builder.setMessage(StringBuilderCache.release(sb));
            builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS561S0100000_39(this, 1));
            builder.setPositiveButton(R.string.__res_0x7f118588, new ACListenerS260S0200000_39(this, nativeModelByInfo, 0));
            Dialog dialogShowDefaultDialog = builder.create().showDefaultDialog();
            dialogShowDefaultDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.11b2
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.b.LIZIZ = false;
                }
            });
            dialogShowDefaultDialog.setCancelable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogShowDefaultDialog);
        }
    }

    public RunnableC19572311b4(C19572211b3 c19572211b3, DownloadInfo downloadInfo) {
        this.b = c19572211b3;
        this.a = downloadInfo;
    }
}
