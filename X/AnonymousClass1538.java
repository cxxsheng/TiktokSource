package X;

import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.callback.INotificationCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.window.INotificationRequest;
import com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationEventListener;
import com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.Map;

/* renamed from: X.1538, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1538 implements INotificationRequest {
    public final Bundle LIZ;
    public final long LIZIZ = SystemClock.elapsedRealtime();
    public final InAppNotificationEventListener LIZJ;
    public String LIZLLL;

    public final InAppNotificationModel LIZ() {
        Serializable serializable = this.LIZ.getSerializable("inapp_notification");
        if (serializable instanceof InAppNotificationModel) {
            return (InAppNotificationModel) serializable;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationRequest{, mData=");
        sb.append(this.LIZ);
        sb.append(", mEnqueueTime=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.window.INotificationRequest
    public final void show(final INotificationCallback iNotificationCallback) {
        Map<String, Object> map = C204990152z.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNotification: ");
        sb.append(this);
        LuckyDogLogger.i("NotificationActivityManager", StringBuilderCache.release(sb));
        C204990152z.LJFF.postDelayed(new Runnable(this, iNotificationCallback) { // from class: X.1531
            public CallbackRunnable _d_p;
            public final AnonymousClass1538 a;
            public final INotificationCallback b;

            /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 743
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1531.run():void");
            }

            {
                this.a = this;
                this.b = iNotificationCallback;
            }
        }, 100L);
    }

    public AnonymousClass1538(Bundle bundle, InAppNotificationEventListener inAppNotificationEventListener) {
        this.LIZ = bundle;
        this.LIZJ = inAppNotificationEventListener;
    }
}
