package X;

import androidx.compose.ui.platform.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Ed5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373000Ed5 {
    public static final Object LIZ(Continuation continuation, Function1 function1) {
        InterfaceC373010Ed6 interfaceC373010Ed6 = (InterfaceC373010Ed6) continuation.getContext().get(InterfaceC373010Ed6.LJII);
        if (interfaceC373010Ed6 == null) {
            return C0FO3.LIZ(continuation, function1);
        }
        new InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2(function1, null);
        return interfaceC373010Ed6.LIZIZ();
    }
}
