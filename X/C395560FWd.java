package X;

import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0FWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395560FWd {
    public static final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from((ExecutorService) ImThreadManager.LJI()).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C395570FWe(CoroutineExceptionHandler.Key)));
}
