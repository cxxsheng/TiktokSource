package X;

import com.ss.android.socialbase.downloader.common.AppStatusManager;

/* renamed from: X.11XV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XV implements AppStatusManager.AppStatusChangeListener {
    public long a;

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public final void onAppBackground() {
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public final void onAppForeground() {
        this.a = System.currentTimeMillis();
    }

    public C11XV() {
        AppStatusManager.getInstance().registerAppSwitchListener(this);
    }
}
