package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.103q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192267103q {
    public static C1DEZ LIZ;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final List<InterfaceC23449090q> LIZJ = new ArrayList();
    public static final CoroutineScope LIZLLL = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C192268103r(CoroutineExceptionHandler.Key)));

    public static long LIZ() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            return SpecActUtilImpl.LIZIZ().getServerTime();
        }
        return serverTime;
    }
}
