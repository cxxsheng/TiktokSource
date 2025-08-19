package X;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.SendChannel;

/* renamed from: X.0LWF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LWF extends C0LWH {
    public final SendChannel<C0LWG> LIZ;
    public final Function1<Continuation<Object>, Object> LIZIZ;

    public C0LWF(Channel replyTo, Function1 block) {
        Intrinsics.checkNotNullParameter(replyTo, "replyTo");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = replyTo;
        this.LIZIZ = block;
    }
}
