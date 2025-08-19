package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;

/* renamed from: X.0LYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549160LYx {
    public static final void LIZ(InterfaceC549150LYw interfaceC549150LYw, boolean z) {
        Intrinsics.checkNotNullParameter(interfaceC549150LYw, "<this>");
        interfaceC549150LYw.getAsyncResult().set(z);
        interfaceC549150LYw.isAsyncTaskRunning().set(false);
        ChannelResult.m3534isSuccessimpl(interfaceC549150LYw.getAsyncChannel().mo3514trySendJP2dKIU(Boolean.valueOf(z)));
        Function1<Boolean, Unit> asyncResultCallBack = interfaceC549150LYw.getAsyncResultCallBack();
        if (asyncResultCallBack != null) {
            asyncResultCallBack.invoke(Boolean.valueOf(z));
        }
    }
}
