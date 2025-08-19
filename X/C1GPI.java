package X;

import android.view.Choreographer;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1GPI, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPI {
    public static boolean LIZIZ;
    public static final ConcurrentLinkedQueue<C2029107qQ> LIZ = new ConcurrentLinkedQueue<>();
    public static int LIZJ = 10;

    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.jvm.internal.ALambdaS935S0100000_51] */
    public static void LIZ() {
        boolean z;
        if (LIZIZ && LIZJ > 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LIZJ = 10;
            LIZIZ = true;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new ALambdaS935S0100000_51(objectRef, (Ref.ObjectRef<Function1<Long, Unit>>) 171);
            Choreographer.getInstance().postFrameCallback(new C1GPH((Function1) objectRef.element));
            return;
        }
        LIZJ = 10;
    }
}
