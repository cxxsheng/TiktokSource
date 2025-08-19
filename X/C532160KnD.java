package X;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0KnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532160KnD implements CoroutineScope {
    public static final C532160KnD b = new C532160KnD();
    public final /* synthetic */ CoroutineScope a = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }
}
