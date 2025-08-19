package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAP, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0NAP {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Context LJ;
    public final String LJFF;
    public final ExecutorService LJI;
    public final boolean LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final ScheduledExecutorService LJIIIZ;
    public final String LJIIJ;
    public final List<InterfaceC584340MpB> LJIIJJI;
    public final BehaviorSubject<ECHybridConfigDTO> LJIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0NAP(Context context, String pageName, String cacheKey, boolean z, Context context2, String str, ExecutorService executorService, boolean z2, Function0<Boolean> checkLynxInit, ScheduledExecutorService scheduledExecutor, String str2, List<? extends InterfaceC584340MpB> list, BehaviorSubject<ECHybridConfigDTO> behaviorSubject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(checkLynxInit, "checkLynxInit");
        Intrinsics.checkNotNullParameter(scheduledExecutor, "scheduledExecutor");
        this.LIZ = context;
        this.LIZIZ = pageName;
        this.LIZJ = cacheKey;
        this.LIZLLL = z;
        this.LJ = context2;
        this.LJFF = str;
        this.LJI = executorService;
        this.LJII = z2;
        this.LJIIIIZZ = checkLynxInit;
        this.LJIIIZ = scheduledExecutor;
        this.LJIIJ = str2;
        this.LJIIJJI = list;
        this.LJIIL = behaviorSubject;
    }
}
