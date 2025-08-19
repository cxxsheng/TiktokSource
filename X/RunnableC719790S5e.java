package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.graphics.ScaleRectF;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemScene;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC719790S5e implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ImageEditingRootScene a;

    public RunnableC719790S5e(ImageEditingRootScene imageEditingRootScene) {
        this.a = imageEditingRootScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScaleRectF scaleRectFB6;
        if (this.a.LLJLLL() != null) {
            this.a.LLLILZLLLI().bV(this.a.LLJLLL());
            InterfaceC719780S5d interfaceC719780S5dLLLILZLLLI = this.a.LLLILZLLLI();
            ImageEditItemScene imageEditItemSceneLLJLLL = this.a.LLJLLL();
            C732490ShY c732490ShY = null;
            if (imageEditItemSceneLLJLLL != null) {
                scaleRectFB6 = imageEditItemSceneLLJLLL.B6();
            } else {
                scaleRectFB6 = null;
            }
            interfaceC719780S5dLLLILZLLLI.i21(scaleRectFB6);
            InterfaceC719780S5d interfaceC719780S5dLLLILZLLLI2 = this.a.LLLILZLLLI();
            C732490ShY c732490ShY2 = this.a.f;
            if (c732490ShY2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gestureService");
            } else {
                c732490ShY = c732490ShY2;
            }
            interfaceC719780S5dLLLILZLLLI2.n11(c732490ShY);
            return;
        }
        ImageEditingRootScene imageEditingRootScene = this.a;
        imageEditingRootScene.getClass();
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(imageEditingRootScene);
        QmiHandler.setName2(handlerC285110Azi, "ImageEditingRootScene_initTagGesture");
        handlerC285110Azi.postDelayed(new RunnableC719790S5e(imageEditingRootScene), 300L);
    }
}
