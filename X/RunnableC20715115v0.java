package X;

import android.app.Activity;
import com.bytedance.android.ug.legacy.api.ILiveWallPaperService;
import com.bytedance.android.ug.legacy.wallpaper.LiveWallPaperServiceImpl;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15v0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20715115v0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2222091BrI a;

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a.LIZIZ;
        if (activity != null && !activity.isFinishing()) {
            this.a.LIZ();
            ILiveWallPaperService iLiveWallPaperServiceLIZLLL = LiveWallPaperServiceImpl.LIZLLL();
            if (iLiveWallPaperServiceLIZLLL != null && !Boolean.valueOf(iLiveWallPaperServiceLIZLLL.LIZ()).booleanValue()) {
                DmtToast.makeNegativeToast(this.a.LIZIZ, R.string.__res_0x7f112620).show();
            }
        }
    }

    public RunnableC20715115v0(C2222091BrI c2222091BrI) {
        this.a = c2222091BrI;
    }
}
