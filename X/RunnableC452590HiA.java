package X;

import com.bytedance.android.push.permission.boot.component.GoogleTstSysActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC452590HiA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GoogleTstSysActivity a;

    @Override // java.lang.Runnable
    public final void run() {
        C0HZA.LJI("GoogleTstSysActivity", "[onResume]showCustomDialogView");
        this.a.LJIIJJI(new C452550Hi6(this));
    }

    public RunnableC452590HiA(GoogleTstSysActivity googleTstSysActivity) {
        this.a = googleTstSysActivity;
    }
}
