package X;

import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GIZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GIZ {
    public final String LIZ;
    public final Long LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final C417380GIb LJ;
    public final C417370GIa LJFF;
    public final C0GPW LJI;
    public final UnifyAIGCLoadingSceneDisplay LJII;
    public final Function1<C416630GFe, Unit> LJIIIIZZ;
    public final Function1<C416630GFe, Unit> LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0GIZ(String taskId, Long l, Boolean bool, Boolean bool2, C417380GIb c417380GIb, C417370GIa c417370GIa, C0GPW c0gpw, UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay, Function1<? super C416630GFe, Unit> queryCallback, Function1<? super C416630GFe, Unit> wsCallback) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(queryCallback, "queryCallback");
        Intrinsics.checkNotNullParameter(wsCallback, "wsCallback");
        this.LIZ = taskId;
        this.LIZIZ = l;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
        this.LJ = c417380GIb;
        this.LJFF = c417370GIa;
        this.LJI = c0gpw;
        this.LJII = unifyAIGCLoadingSceneDisplay;
        this.LJIIIIZZ = queryCallback;
        this.LJIIIZ = wsCallback;
    }
}
