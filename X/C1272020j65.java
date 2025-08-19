package X;

import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "请使用普通Action, 并使用IActionFactory完成通过接口创建")
/* renamed from: X.0j65, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272020j65 extends AbstractC1268410j0G {
    public final List<Runnable> LIZ = new ArrayList();

    public final void LIZIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((ArrayList) this.LIZ).add(runnable);
    }

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        return 0;
    }
}
