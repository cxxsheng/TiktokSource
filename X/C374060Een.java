package X;

import X.InterfaceC374030Eek;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0Een, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374060Een<S extends InterfaceC374030Eek> {
    public final C374050Eem<S> LIZ;

    public C374060Een(S initialState, CoroutineScope coroutinesScope) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(coroutinesScope, "coroutinesScope");
        this.LIZ = new C374050Eem<>(initialState, coroutinesScope);
    }
}
