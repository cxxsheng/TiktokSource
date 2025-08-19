package X;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: X.0cY6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1020310cY6<PARAM, MODEL> {
    boolean canHandle(InterfaceC1020340cY9<PARAM, MODEL> interfaceC1020340cY9);

    CoroutineDispatcher dispatcher();

    Object handle(InterfaceC1020340cY9<PARAM, MODEL> interfaceC1020340cY9, Continuation<? super Unit> continuation);
}
