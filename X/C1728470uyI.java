package X;

import android.content.Context;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728470uyI {
    public static void LIZIZ(InterfaceC1721500un3 interfaceC1721500un3, Context context, List<? extends AbstractC1733740v6n> tasks) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        InterfaceC1728110uxi ripsContext = interfaceC1721500un3.getRipsContext();
        if (!(ripsContext instanceof C2279871E5m)) {
            ripsContext = null;
        }
        C2279871E5m c2279871E5m = (C2279871E5m) ripsContext;
        if (c2279871E5m != null) {
            Iterator<T> it = tasks.iterator();
            while (it.hasNext()) {
                ((AbstractC1733740v6n) it.next()).LIZ(context, c2279871E5m.LIZ.LIZLLL);
            }
        }
    }

    public static <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void LIZ(InterfaceC1721500un3 interfaceC1721500un3, T ui, int i, Class<T> uiClazz, Class<L> logicClazz, Class<S> stateClazz) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(logicClazz, "logicClazz");
        Intrinsics.checkNotNullParameter(stateClazz, "stateClazz");
        interfaceC1721500un3.getRipsContext().bindInternal(ui, i, uiClazz, logicClazz, stateClazz);
    }
}
