package X;

import com.bytedance.locallife.dito.core.manager.DitoActionManager;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916070zqs implements InterfaceC1912020zkL {
    public final DitoActionManager LIZ;
    public final Map<C1911960zkF, C1916110zqw> LIZIZ;

    public C1916070zqs(DitoActionManager ditoActionManager) {
        Intrinsics.checkNotNullParameter(ditoActionManager, "ditoActionManager");
        this.LIZ = ditoActionManager;
        this.LIZIZ = new LinkedHashMap();
        ditoActionManager.getClass();
        ditoActionManager.LIZJ.add(this);
    }

    @Override // X.InterfaceC1912020zkL
    public final void LIZIZ(DitoViewModel ditoViewModel, C1911960zkF ditoAction) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===>onDitoActionStart:");
        sb.append(ditoAction.LJFF);
        c1916390zrO.i("DitoPerformance", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZIZ;
        Object c1916110zqw = linkedHashMap.get(ditoAction);
        if (c1916110zqw == null) {
            c1916110zqw = new C1916110zqw(ditoAction);
            linkedHashMap.put(ditoAction, c1916110zqw);
        }
        ((C1916110zqw) c1916110zqw).LIZ = Long.valueOf(System.currentTimeMillis());
    }

    @Override // X.InterfaceC1912020zkL
    public final void LIZJ(DitoViewModel ditoViewModel, C1911960zkF ditoAction) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        C1916110zqw c1916110zqw = (C1916110zqw) ((LinkedHashMap) this.LIZIZ).get(ditoAction);
        if (c1916110zqw != null) {
            c1916110zqw.LIZIZ = C1915800zqR.LIZ(c1916110zqw.LIZ, Long.valueOf(System.currentTimeMillis()));
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<===onDitoActionFinished:");
            sb.append(ditoAction.LJFF);
            sb.append(",actionCost:");
            sb.append(c1916110zqw.LIZIZ);
            c1916390zrO.i("DitoPerformance", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1912020zkL
    public final void LIZ(DitoViewModel ditoViewModel, C1911960zkF ditoAction, InterfaceC1912060zkP ditoActionHandler) {
        C1916250zrA c1916250zrALIZ;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        Intrinsics.checkNotNullParameter(ditoActionHandler, "ditoActionHandler");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===>onHandleActionStart:");
        sb.append(ditoAction.LJFF);
        sb.append(',');
        sb.append(ditoActionHandler.getName());
        c1916390zrO.i("DitoPerformance", StringBuilderCache.release(sb));
        C1916110zqw c1916110zqw = (C1916110zqw) ((LinkedHashMap) this.LIZIZ).get(ditoAction);
        if (c1916110zqw != null && (c1916250zrALIZ = c1916110zqw.LIZ(ditoActionHandler)) != null) {
            c1916250zrALIZ.LIZIZ = Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // X.InterfaceC1912020zkL
    public final void LIZLLL(DitoViewModel ditoViewModel, C1911960zkF ditoAction, InterfaceC1912060zkP ditoActionHandler) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        Intrinsics.checkNotNullParameter(ditoActionHandler, "ditoActionHandler");
        C1916110zqw c1916110zqw = (C1916110zqw) ((LinkedHashMap) this.LIZIZ).get(ditoAction);
        if (c1916110zqw != null) {
            C1916250zrA c1916250zrALIZ = c1916110zqw.LIZ(ditoActionHandler);
            c1916250zrALIZ.LIZJ = C1915800zqR.LIZ(c1916250zrALIZ.LIZIZ, Long.valueOf(System.currentTimeMillis()));
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<===onHandleActionEnd,");
            sb.append(ditoAction.LJFF);
            sb.append(',');
            sb.append(ditoActionHandler.getName());
            sb.append(",handlerCost:");
            sb.append(c1916250zrALIZ.LIZJ);
            c1916390zrO.i("DitoPerformance", StringBuilderCache.release(sb));
        }
    }
}
