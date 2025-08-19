package X;

import com.GlobalProxyLancet;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0KnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532170KnE implements CoroutineScope {
    public static final C532170KnE b = new C532170KnE();
    public final /* synthetic */ CoroutineScope a = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }
}
