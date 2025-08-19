package X;

import Y.AConsumerS99S0100000_12;
import com.bytedance.android.live.broadcastgame.opengame.panel.FullScreenOpenPanel;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS64S0201000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0JjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504360JjT {
    /* JADX WARN: Type inference failed for: r0v8, types: [T, io.reactivex.disposables.Disposable] */
    public static void LIZ(int i, Function0 function0, Function1 block) {
        FullScreenOpenPanel fullScreenOpenPanel;
        Intrinsics.checkNotNullParameter(block, "block");
        if (FullScreenOpenPanel.G.contains(Integer.valueOf(i))) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        WeakReference<FullScreenOpenPanel> weakReference = FullScreenOpenPanel.F.get(Integer.valueOf(i));
        if (weakReference != null && (fullScreenOpenPanel = weakReference.get()) != null) {
            if (!fullScreenOpenPanel.isDestroyed() && !fullScreenOpenPanel.isFinishing()) {
                block.invoke(fullScreenOpenPanel);
                return;
            } else {
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = FullScreenOpenPanel.H.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS64S0201000_12(i, (int) block, (Function1<? super InterfaceC1476330oPc, Unit>) objectRef, (Ref.ObjectRef<Disposable>) 0), 1));
    }
}
