package X;

import com.bytedance.android.service.manager.permission.boot.IOriginSysDialogShowResultCallback;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hms.push.plugin.notification.NotificationStatus;
import com.hw.HWPushAdapter;
import java.util.Observable;
import java.util.Observer;

/* renamed from: X.0HlH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C454520HlH implements OnSuccessListener<NotificationStatus> {
    public final /* synthetic */ RunnableC454530HlI LIZ;

    public C454520HlH(RunnableC454530HlI runnableC454530HlI) {
        this.LIZ = runnableC454530HlI;
    }

    @Override // com.huawei.hmf.tasks.OnSuccessListener
    public final void onSuccess(NotificationStatus notificationStatus) {
        final int i;
        NotificationStatus notificationStatus2 = notificationStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[huaweiPushPermissionDialog] onSuccess ,notificationStatus.getStatus: ");
        sb.append(notificationStatus2.getStatus());
        C0HZA.LJI("HWPush", StringBuilderCache.release(sb));
        this.LIZ.g.hasShown = false;
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enable notification status success,topActivity:");
            sb2.append(this.LIZ.a);
            C0HZA.LJI("HWPush", StringBuilderCache.release(sb2));
            RunnableC454530HlI runnableC454530HlI = this.LIZ;
            HWPushAdapter hWPushAdapter = runnableC454530HlI.g;
            hWPushAdapter.mRequestResultCallback = runnableC454530HlI.b;
            hWPushAdapter.mCurScenes = runnableC454530HlI.c;
            IOriginSysDialogShowResultCallback iOriginSysDialogShowResultCallback = runnableC454530HlI.d;
            if (iOriginSysDialogShowResultCallback != null) {
                iOriginSysDialogShowResultCallback.onResult(true, "success");
            }
            if (this.LIZ.e == 0) {
                i = 61520;
            } else {
                i = 61521;
            }
            ActivityLifecycleObserver.getIns().addObserver(new Observer() { // from class: X.0HlK
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        C0HZA.LJI("HWPush", "enable notification status failed because app to background");
                        ActivityLifecycleObserver.getIns().deleteObserver(this);
                        RunnableC454530HlI runnableC454530HlI2 = this.b.LIZ;
                        runnableC454530HlI2.g.onUserClickResult(false, runnableC454530HlI2.e, i, runnableC454530HlI2.b);
                    }
                }
            });
            notificationStatus2.startResolutionForResult(this.LIZ.a, i);
            RunnableC454530HlI runnableC454530HlI2 = this.LIZ;
            runnableC454530HlI2.g.onGuideRequestResult(runnableC454530HlI2.c, runnableC454530HlI2.f, "hw", true, "success", runnableC454530HlI2.e, runnableC454530HlI2.b);
            ((LocalSettings) C0HTK.LIZ(C0HAY.LIZ, LocalSettings.class)).LLLLIILLL(System.currentTimeMillis());
        } catch (Throwable th) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("enable notification catch exception: ");
            sb3.append(th.getMessage());
            C0HZA.LJ("HWPush", StringBuilderCache.release(sb3));
            RunnableC454530HlI runnableC454530HlI3 = this.LIZ;
            HWPushAdapter hWPushAdapter2 = runnableC454530HlI3.g;
            String str = runnableC454530HlI3.c;
            int i2 = runnableC454530HlI3.f;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("error when startResolutionForResult:");
            sb4.append(th.getLocalizedMessage());
            String strRelease = StringBuilderCache.release(sb4);
            RunnableC454530HlI runnableC454530HlI4 = this.LIZ;
            hWPushAdapter2.onGuideRequestResult(str, i2, "hw", false, strRelease, runnableC454530HlI4.e, runnableC454530HlI4.b);
        }
    }
}
