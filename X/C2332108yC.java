package X;

import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.08yC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2332108yC {
    public final Map<String, Boolean> LIZ = new LinkedHashMap();
    public final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(new CoroutineName("TopTabAntiBurnManager")).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C2332008yB(CoroutineExceptionHandler.Key)));
}
