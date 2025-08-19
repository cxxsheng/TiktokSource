package X;

import com.bytedance.android.push.permission.boot.component.GoogleTstSysActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0Hi8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC452570Hi8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RunnableC452520Hi3 a;

    @Override // java.lang.Runnable
    public final void run() {
        GoogleTstSysActivity googleTstSysActivity = this.a.c;
        if (googleTstSysActivity.h.LJIIL(googleTstSysActivity.r)) {
            TimonTransmit.android_view_View_post(this.a.c.q, new Runnable() { // from class: X.0HiF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.b.LIZ();
                }
            });
        } else {
            this.a.b.LIZ();
        }
    }

    public RunnableC452570Hi8(RunnableC452520Hi3 runnableC452520Hi3) {
        this.a = runnableC452520Hi3;
    }
}
