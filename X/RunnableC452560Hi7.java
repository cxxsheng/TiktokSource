package X;

import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Hi7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC452560Hi7 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BinderC452500Hi1 a;

    @Override // java.lang.Runnable
    public final void run() {
        C0HZA.LIZIZ(this.a.b.LJFF(), "[onTransact]handle MSG_WHAT_TOAST_FINISH_SHOW");
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 8) {
            this.a.b.LJIIJ();
        } else {
            this.a.b.LJIIJJI(new InterfaceC452670HiI() { // from class: X.0HiD
                @Override // X.InterfaceC452670HiI
                public final void LIZ() {
                    this.LIZ.a.b.LJIIJ();
                    this.LIZ.a.b.LJIIIIZZ();
                }
            });
        }
    }

    public RunnableC452560Hi7(BinderC452500Hi1 binderC452500Hi1) {
        this.a = binderC452500Hi1;
    }
}
