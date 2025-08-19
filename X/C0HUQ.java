package X;

import android.app.Activity;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.download.component_api.activity.DownloadDelegateActivity;
import java.lang.ref.WeakReference;

/* renamed from: X.0HUQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUQ implements C0HUS {
    public final WeakReference<Activity> LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ DownloadDelegateActivity LIZJ;

    public final void LIZ() {
        C0HUR c0hurRemove;
        String str = this.LIZIZ;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str) && (c0hurRemove = C0HUO.LIZ.remove(str)) != null) {
            c0hurRemove.onGranted();
        }
        Activity activity = this.LIZ.get();
        if (activity != null && !activity.isFinishing()) {
            activity.finish();
        }
    }

    public C0HUQ(DownloadDelegateActivity downloadDelegateActivity, String str) {
        this.LIZJ = downloadDelegateActivity;
        this.LIZIZ = str;
        this.LIZ = new WeakReference<>(this.LIZJ);
    }
}
