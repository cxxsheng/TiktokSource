package X;

import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.utils.FrameLabelBuildHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.03X9, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03X9 implements Runnable {
    public CallbackRunnable _d_p;
    public int a = -1;
    public boolean b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.b) {
            BlockCheckServiceImpl.LJI().LIZJ(this.a);
        }
        FrameLabelBuildHelper.LIZ();
    }
}
