package X;

import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoActionManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916080zqt implements InterfaceC1912010zkK {
    public final DitoActionManager LIZ;
    public final Map<C1911940zkD, C1916120zqx> LIZIZ;

    public C1916080zqt(DitoActionManager ditoActionManager) {
        Intrinsics.checkNotNullParameter(ditoActionManager, "ditoActionManager");
        this.LIZ = ditoActionManager;
        this.LIZIZ = new LinkedHashMap();
        ditoActionManager.getClass();
        ditoActionManager.LIZJ.add(this);
    }

    @Override // X.InterfaceC1912010zkK
    public final void LIZJ(DitoViewModel ditoViewModel, C1911940zkD ditoAction) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        C1916120zqx c1916120zqx = (C1916120zqx) ((LinkedHashMap) this.LIZIZ).get(ditoAction);
        if (c1916120zqx != null) {
            c1916120zqx.LIZIZ = C1915790zqQ.LIZ(c1916120zqx.LIZ, Long.valueOf(System.currentTimeMillis()));
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<===onDitoActionFinished:");
            sb.append(ditoAction.LJFF);
            sb.append(",actionCost:");
            sb.append(c1916120zqx.LIZIZ);
            c1916670zrq.i("DitoPerformance", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1912010zkK
    public final void LIZLLL(DitoViewModel ditoViewModel, C1911940zkD ditoAction) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===>onDitoActionStart:");
        sb.append(ditoAction.LJFF);
        c1916670zrq.i("DitoPerformance", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZIZ;
        Object c1916120zqx = linkedHashMap.get(ditoAction);
        if (c1916120zqx == null) {
            c1916120zqx = new C1916120zqx(ditoAction);
            linkedHashMap.put(ditoAction, c1916120zqx);
        }
        ((C1916120zqx) c1916120zqx).LIZ = Long.valueOf(System.currentTimeMillis());
    }

    @Override // X.InterfaceC1912010zkK
    public final void LIZ(DitoViewModel ditoViewModel, C1911940zkD ditoAction, InterfaceC1912050zkO ditoActionHandler) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        Intrinsics.checkNotNullParameter(ditoActionHandler, "ditoActionHandler");
        C1916120zqx c1916120zqx = (C1916120zqx) ((LinkedHashMap) this.LIZIZ).get(ditoAction);
        if (c1916120zqx != null) {
            C1916260zrB c1916260zrBLIZ = c1916120zqx.LIZ(ditoActionHandler);
            c1916260zrBLIZ.LIZJ = C1915790zqQ.LIZ(c1916260zrBLIZ.LIZIZ, Long.valueOf(System.currentTimeMillis()));
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<===onHandleActionEnd,");
            sb.append(ditoAction.LJFF);
            sb.append(',');
            sb.append(ditoActionHandler.getName());
            sb.append(",handlerCost:");
            sb.append(c1916260zrBLIZ.LIZJ);
            c1916670zrq.i("DitoPerformance", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1912010zkK
    public final void LIZIZ(DitoViewModel ditoViewModel, C1911940zkD ditoAction, InterfaceC1912050zkO ditoActionHandler) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        Intrinsics.checkNotNullParameter(ditoActionHandler, "ditoActionHandler");
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===>onHandleActionStart:");
        sb.append(ditoAction.LJFF);
        sb.append(',');
        sb.append(ditoActionHandler.getName());
        c1916670zrq.i("DitoPerformance", StringBuilderCache.release(sb));
        C1916120zqx c1916120zqx = (C1916120zqx) ((LinkedHashMap) this.LIZIZ).get(ditoAction);
        if (c1916120zqx != null) {
            c1916120zqx.LIZ(ditoActionHandler).LIZIZ = Long.valueOf(System.currentTimeMillis());
        }
    }
}
