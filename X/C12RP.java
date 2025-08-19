package X;

import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.12RP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ WorldActivity b;

    public C12RP(boolean z, WorldActivity worldActivity) {
        this.a = z;
        this.b = worldActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.a;
        if (z == WorldActivityManager.LJFF) {
            return;
        }
        WorldActivityManager.LJFF = z;
        if (WorldActivityManager.LJIIIZ) {
            LogUtil.LIZ("WorldActivity", "showLoadingDialog, in background, wait");
            return;
        }
        if (z) {
            WorldActivity worldActivity = this.b;
            if (worldActivity.i == null) {
                worldActivity.i = DuxToastV2.LJ(DuxToastV2.INSTANCE, worldActivity, null, true, true, null, 50);
                return;
            }
            return;
        }
        this.b.Y3();
    }
}
