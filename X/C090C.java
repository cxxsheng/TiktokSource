package X;

import com.ss.android.ugc.aweme.longervideo.landscape.utils.ApplicationMainScopeKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.090C, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C090C implements CoroutineScope {
    public static final C090C b = new C090C();
    public final /* synthetic */ CoroutineScope a = (CoroutineScope) ApplicationMainScopeKt.LIZ.getValue();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }
}
