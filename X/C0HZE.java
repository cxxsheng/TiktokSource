package X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HZE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0HZU a;
    public final /* synthetic */ Context b;

    @Override // java.lang.Runnable
    public final void run() {
        C0HZU c0hzu = this.a;
        String string = this.b.getString(R.string.__res_0x7f117287);
        if (c0hzu == null) {
            c0hzu = new C0HZU(string);
        } else if (TextUtils.isEmpty(c0hzu.LIZIZ) || TextUtils.isEmpty(c0hzu.LIZ)) {
            if (TextUtils.isEmpty(c0hzu.LIZIZ)) {
                c0hzu.LIZIZ = "push";
            }
            if (TextUtils.isEmpty(c0hzu.LIZ)) {
                c0hzu.LIZ = string;
            }
        }
        String str = c0hzu.LIZIZ;
        String str2 = c0hzu.LIZ;
        NotificationManager notificationManager = (NotificationManager) this.b.getSystemService("notification");
        if (notificationManager != null && notificationManager.getNotificationChannel(str) == null) {
            NotificationChannel notificationChannel = new NotificationChannel(str, str2, 4);
            notificationChannel.setShowBadge(true);
            notificationChannel.enableVibration(true);
            notificationChannel.enableLights(true);
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    public C0HZE(C0HZU c0hzu, Context context) {
        this.a = c0hzu;
        this.b = context;
    }
}
