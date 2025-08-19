package X;

import com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Hhw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC452450Hhw implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GoogleNotificationPermissionRequestActivity a;

    @Override // java.lang.Runnable
    public final void run() {
        GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity = this.a;
        if (googleNotificationPermissionRequestActivity.d > googleNotificationPermissionRequestActivity.c) {
            C0HZA.LIZIZ("GoogleNotificationPermissionRequestActivity", "[onPause]show sys dialog failed");
            GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity2 = this.a;
            InterfaceC452280Hhf interfaceC452280Hhf = googleNotificationPermissionRequestActivity2.j;
            if ((((GoogleCustomSysDialogServiceImpl) interfaceC452280Hhf).LJIILIIL & C452230Hha.LJJIJL) == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPause to onResume time cost too short:");
                GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity3 = this.a;
                sb.append(googleNotificationPermissionRequestActivity3.d - googleNotificationPermissionRequestActivity3.c);
                googleNotificationPermissionRequestActivity2.LJII(false, StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPause to onResume time cost too short:");
            GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity4 = this.a;
            sb2.append(googleNotificationPermissionRequestActivity4.d - googleNotificationPermissionRequestActivity4.c);
            ((GoogleCustomSysDialogServiceImpl) interfaceC452280Hhf).LJIIIIZZ(StringBuilderCache.release(sb2));
            return;
        }
        C0HZA.LIZIZ("GoogleNotificationPermissionRequestActivity", "[onPause]show dialog success");
        if (((GoogleCustomSysDialogServiceImpl) this.a.j).LJIILIIL != 2) {
            return;
        }
        C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HiG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.LJII(true, "success");
            }
        }, this.a.i.LJII);
    }

    public RunnableC452450Hhw(GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity) {
        this.a = googleNotificationPermissionRequestActivity;
    }
}
