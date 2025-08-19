package X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.view.WindowManager;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.notification.extra.PushNotificationExtra;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;

/* renamed from: X.0HhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451990HhC extends AbstractViewOnTouchListenerC452020HhF {
    public Toast n;
    public boolean o;

    @Override // X.InterfaceC451530HgS
    public final PendingIntent LJIIL(Context context) {
        return null;
    }

    public final boolean LJJIIJZLJL() {
        try {
            this.n.setGravity(49, 0, this.h);
            this.n.setView(this.e);
            try {
                Toast toast = this.n;
                Field declaredField = toast.getClass().getDeclaredField("mTN");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(toast);
                if (obj != null) {
                    Field declaredField2 = obj.getClass().getDeclaredField("mParams");
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(obj);
                    if (obj2 instanceof WindowManager.LayoutParams) {
                        ((WindowManager.LayoutParams) obj2).flags = 136;
                        return true;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.no.ban.ToastBannerNotification", "intoa", "java/lang/Throwable", ProfileManager.VERSION);
                C451470HgM.LIZ("ToastBannerNotification", "initToast: reflection failure");
            }
            return true;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.no.ban.ToastBannerNotification", "intoa", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractViewOnTouchListenerC452020HhF
    public final void LJJI(Message message) {
        Toast toast;
        if (message.what == 3111802 && (toast = this.n) != null) {
            toast.cancel();
        }
    }

    @Override // X.AbstractViewOnTouchListenerC452020HhF
    public final void LJJ(int i, boolean z) {
        Toast toast = this.n;
        if (toast != null) {
            toast.cancel();
        }
    }

    @Override // X.AbstractViewOnTouchListenerC452020HhF
    public final void LJJIII(int i, String str) {
        this.f = str;
        this.g = i;
        if (this.e == null) {
            return;
        }
        post(new Runnable() { // from class: X.0HhD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.a.n = new Toast(this.a.a);
                    C451990HhC c451990HhC = this.a;
                    c451990HhC.o = c451990HhC.LJJIIJZLJL();
                    C451990HhC c451990HhC2 = this.a;
                    if (c451990HhC2.o && c451990HhC2.c.v > 0.0d) {
                        c451990HhC2.n.setDuration(1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(this.a.n);
                        C451990HhC c451990HhC3 = this.a;
                        c451990HhC3.f1594m.sendEmptyMessageDelayed(3111802, (long) (c451990HhC3.c.v * 1000.0d));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.no.ban.ToastBannerNotification$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public C451990HhC(Context context, Notification.Builder builder, Intent intent, PushNotificationExtra pushNotificationExtra, NotificationBody notificationBody) {
        super(context, builder, intent, pushNotificationExtra, notificationBody);
    }
}
