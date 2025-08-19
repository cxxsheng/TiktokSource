package X;

import com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1552800qOx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1552780qOv a;

    public RunnableC1552800qOx(C1552780qOv c1552780qOv) {
        this.a = c1552780qOv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IRifleContainerFragmentHandler iRifleContainerFragmentHandler;
        C1552780qOv c1552780qOv = this.a;
        if (c1552780qOv.LJIJI) {
            return;
        }
        IRifleContainerHandler iRifleContainerHandler = c1552780qOv.LJII;
        if ((iRifleContainerHandler instanceof IRifleContainerFragmentHandler) && (iRifleContainerFragmentHandler = (IRifleContainerFragmentHandler) iRifleContainerHandler) != null) {
            iRifleContainerFragmentHandler.load();
            C1552820qOz monitorModel = c1552780qOv.LJIJJ;
            Intrinsics.checkNotNullParameter(monitorModel, "monitorModel");
            monitorModel.LIZIZ = System.currentTimeMillis();
            monitorModel.LIZJ = "start";
            c1552780qOv.LJIJI = true;
        }
    }
}
