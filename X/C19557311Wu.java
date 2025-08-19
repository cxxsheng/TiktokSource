package X;

import android.content.Context;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder;

/* renamed from: X.11Wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19557311Wu extends AbsAppDownloadDepend {
    public static final String a = C19557311Wu.class.getSimpleName();

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend, com.ss.android.socialbase.appdownloader.depend.IAppDownloadDepend
    public final boolean getAllowBootReceiver() {
        return true;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend, com.ss.android.socialbase.appdownloader.depend.IAppDownloadDepend
    public final boolean getAllowNetwork(Context context) {
        return true;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend, com.ss.android.socialbase.downloader.depend.IBizCallback
    public final String getMonitorScene() {
        return "game_promote_download";
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend
    public final boolean needClearWhenTaskReset() {
        return false;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend, com.ss.android.socialbase.appdownloader.depend.IAppDownloadDepend
    public final IDownloadAlertDialogBuilder getThemedAlertDlgBuilder(Context context) {
        return new C19565011Zt(context);
    }
}
