package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor;
import com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy;
import defpackage.d2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203670hJq implements ActionStrategy {
    public final ShootExecutor LIZ;

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
    public final ActionStrategy.ActionType getActionType() {
        return ActionStrategy.ActionType.Question;
    }

    public C1203670hJq(ShootExecutor shootExecutor) {
        Intrinsics.checkNotNullParameter(shootExecutor, "shootExecutor");
        this.LIZ = shootExecutor;
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
    public final void LIZ(d2 agent) {
        Intrinsics.checkNotNullParameter(agent, "agent");
        this.LIZ.LIZLLL = agent.LIZLLL();
        this.LIZ.LIZ();
    }
}
