package X;

import android.app.Activity;
import com.bytedance.android.service.manager.permission.boot.IOriginSysDialogShowResultCallback;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.push.plugin.notification.HmsNotificationManagerEx;
import com.huawei.hms.push.plugin.notification.NotificationStatus;
import com.hw.HWPushAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC454530HlI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ RequestResultCallback b;
    public final /* synthetic */ String c;
    public final /* synthetic */ IOriginSysDialogShowResultCallback d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ HWPushAdapter g;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task<NotificationStatus> taskEnableNotification = HmsNotificationManagerEx.getInstance(this.a).enableNotification();
            taskEnableNotification.addOnSuccessListener(new C454520HlH(this));
            taskEnableNotification.addOnFailureListener(new OnFailureListener() { // from class: X.0HlJ
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[huaweiPushPermissionDialog] onFailure:");
                    sb.append(exc.getLocalizedMessage());
                    C0HZA.LJ("HWPush", StringBuilderCache.release(sb));
                    RunnableC454530HlI runnableC454530HlI = this.LIZ;
                    HWPushAdapter hWPushAdapter = runnableC454530HlI.g;
                    hWPushAdapter.hasShown = false;
                    String str = runnableC454530HlI.c;
                    int i = runnableC454530HlI.f;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onError:");
                    sb2.append(exc.getLocalizedMessage());
                    String strRelease = StringBuilderCache.release(sb2);
                    RunnableC454530HlI runnableC454530HlI2 = this.LIZ;
                    hWPushAdapter.onGuideRequestResult(str, i, "hw", false, strRelease, runnableC454530HlI2.e, runnableC454530HlI2.b);
                    IOriginSysDialogShowResultCallback iOriginSysDialogShowResultCallback = this.LIZ.d;
                    if (iOriginSysDialogShowResultCallback != null) {
                        iOriginSysDialogShowResultCallback.onResult(false, exc.getLocalizedMessage());
                    }
                }
            });
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[requestNotificationPermissionInternal] exception:");
            sb.append(th.getLocalizedMessage());
            C0HZA.LJ("HWPush", StringBuilderCache.release(sb));
            HWPushAdapter hWPushAdapter = this.g;
            hWPushAdapter.hasShown = false;
            String str = this.c;
            int i = this.f;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception:");
            sb2.append(th.getLocalizedMessage());
            hWPushAdapter.onGuideRequestResult(str, i, "hw", false, StringBuilderCache.release(sb2), this.e, this.b);
            IOriginSysDialogShowResultCallback iOriginSysDialogShowResultCallback = this.d;
            if (iOriginSysDialogShowResultCallback != null) {
                iOriginSysDialogShowResultCallback.onResult(false, th.getLocalizedMessage());
            }
        }
    }

    public RunnableC454530HlI(HWPushAdapter hWPushAdapter, Activity activity, RequestResultCallback requestResultCallback, String str, IOriginSysDialogShowResultCallback iOriginSysDialogShowResultCallback, int i, int i2) {
        this.g = hWPushAdapter;
        this.a = activity;
        this.b = requestResultCallback;
        this.c = str;
        this.d = iOriginSysDialogShowResultCallback;
        this.e = i;
        this.f = i2;
    }
}
