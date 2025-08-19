package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.test.TestRootScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S5P, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S5P implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TestRootScene a;

    public C0S5P(TestRootScene testRootScene) {
        this.a = testRootScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.LLJJJ().getCurrentScene() != null) {
            ((InterfaceC719780S5d) this.a.d.getValue()).I90(this.a.LLJJJIL().B6(), false);
            InterfaceC719780S5d interfaceC719780S5d = (InterfaceC719780S5d) this.a.d.getValue();
            C732490ShY c732490ShY = this.a.D;
            if (c732490ShY == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gestureService");
                c732490ShY = null;
            }
            interfaceC719780S5d.n11(c732490ShY);
            return;
        }
        TestRootScene testRootScene = this.a;
        testRootScene.getClass();
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(testRootScene);
        QmiHandler.setName2(handlerC285110Azi, "TestRootScene_initTagGesture");
        handlerC285110Azi.postDelayed(new C0S5P(testRootScene), 300L);
    }
}
