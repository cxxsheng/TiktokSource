package X;

import android.text.TextUtils;
import com.bytedance.sync.SyncSDK;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.legoImp.task.ByteSyncInitTask;

/* renamed from: X.156F, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C156F {
    public static void LIZ() {
        String serverDeviceId = TeaAgent.getServerDeviceId();
        String installId = TeaAgent.getInstallId();
        if (!TextUtils.isEmpty(serverDeviceId) && !TextUtils.isEmpty(installId) && ByteSyncInitTask.f.compareAndSet(false, true)) {
            SyncSDK.start(serverDeviceId, installId);
        }
    }
}
