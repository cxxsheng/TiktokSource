package X;

import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jDD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276440jDD extends AbstractC1268410j0G {
    public final AbstractC1268410j0G LIZ;
    public final C1276530jDM LIZIZ;

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        if (this.LIZIZ.LIZ() && !this.LIZIZ.LIZJ()) {
            return -1;
        }
        return this.LIZ.LIZ(actionContext);
    }

    public C1276440jDD(AbstractC1268410j0G coreAction, C1276530jDM pythiaProfileConfig) {
        Intrinsics.checkNotNullParameter(coreAction, "coreAction");
        Intrinsics.checkNotNullParameter(pythiaProfileConfig, "pythiaProfileConfig");
        this.LIZ = coreAction;
        this.LIZIZ = pythiaProfileConfig;
    }
}
