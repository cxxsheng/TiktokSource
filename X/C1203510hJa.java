package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy;
import defpackage.d2;
import defpackage.e2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203510hJa implements ActionStrategy {
    public final FragmentActivity LIZ;

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
    public final ActionStrategy.ActionType getActionType() {
        return ActionStrategy.ActionType.SendQuery;
    }

    public C1203510hJa(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
    public final void LIZ(d2 agent) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(agent, "agent");
        C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(this.LIZ);
        if (c1201570hGSLIZ != null) {
            e2 e2VarLIZ = agent.LIZ();
            if (e2VarLIZ != null) {
                strLIZJ = e2VarLIZ.LIZJ();
            } else {
                strLIZJ = null;
            }
            String strLIZLLL = agent.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            c1201570hGSLIZ.Yk1(new C1197360h9f(strLIZJ, strLIZLLL, null, null, null, null, null, null, false, null, false, null, 4092), false, true);
        }
    }
}
