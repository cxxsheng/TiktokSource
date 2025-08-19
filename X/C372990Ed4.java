package X;

import androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Ed4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372990Ed4 {
    public static final Object LIZ(ContinuationImpl continuationImpl, Function1 function1) {
        InterfaceC373010Ed6 interfaceC373010Ed6 = (InterfaceC373010Ed6) continuationImpl.getContext().get(InterfaceC373010Ed6.LJII);
        if (interfaceC373010Ed6 == null) {
            return C0FO3.LIZ(continuationImpl, function1);
        }
        new InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2(function1, null);
        return interfaceC373010Ed6.LIZIZ();
    }
}
