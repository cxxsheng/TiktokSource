package X;

import android.widget.EditText;
import com.bytedance.android.livesdk.chatroom.roommanage.blockword.BlockWordFlowController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0o0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class RunnableC1460870o0g implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BlockWordFlowController a;
    public final /* synthetic */ EditText b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public RunnableC1460870o0g(BlockWordFlowController blockWordFlowController, EditText editText, long j, int i, int i2) {
        this.a = blockWordFlowController;
        this.b = editText;
        this.c = j;
        this.d = i;
        this.e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BlockWordFlowController blockWordFlowController = this.a;
        if (blockWordFlowController.LJIILLIIL) {
            C1483580obJ c1483580obJ = blockWordFlowController.LJIILL;
            if (c1483580obJ != null && c1483580obJ.LIZIZ) {
                return;
            }
            C1303204wd.LIZIZ(blockWordFlowController.LIZLLL, this.b);
            BlockWordFlowController blockWordFlowController2 = this.a;
            EditText editText = this.b;
            long j = this.c;
            int i = this.d + 1;
            int i2 = this.e;
            blockWordFlowController2.getClass();
            if (editText == null || i > i2) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(editText, new RunnableC1460870o0g(blockWordFlowController2, editText, j, i, i2), j);
        }
    }
}
