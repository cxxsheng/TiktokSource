package X;

import com.ss.android.ugc.aweme.util.ApplicationMainScopeKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.090E, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C090E implements CoroutineScope {
    public static final C090E b = new C090E();
    public final /* synthetic */ CoroutineScope a = (CoroutineScope) ApplicationMainScopeKt.LIZ.getValue();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }
}
