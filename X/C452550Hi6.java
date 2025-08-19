package X;

import O.O;
import com.bytedance.android.push.permission.boot.component.GoogleTstSysActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0Hi6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C452550Hi6 implements InterfaceC452670HiI {
    public final /* synthetic */ RunnableC452590HiA LIZ;

    @Override // X.InterfaceC452670HiI
    public final void LIZ() {
        C0HZA.LJI("GoogleTstSysActivity", "[onResume]showToastDialog");
        GoogleTstSysActivity googleTstSysActivity = this.LIZ.a;
        TimonTransmit.android_view_View_postDelayed(googleTstSysActivity.q, new Runnable() { // from class: X.0Hi4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.a.LIZ.a.LJIIL();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.com3.GoogleTstSysActivity$2$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C0HZA.LJ("GoogleTstSysActivity", O.C("[onPause]exception:", e.getLocalizedMessage()));
                    this.a.LIZ.a.finish();
                    this.a.LIZ.a.LJII(false, O.C("exception:", e.getLocalizedMessage()));
                }
            }
        }, googleTstSysActivity.i.LJII);
    }

    public C452550Hi6(RunnableC452590HiA runnableC452590HiA) {
        this.LIZ = runnableC452590HiA;
    }
}
