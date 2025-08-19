package X;

import com.ss.android.ugc.aweme.recuser.config.RecUserExitConfig;
import com.ss.android.ugc.aweme.recuser.config.RecUserModelConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10bU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19320110bU {
    public AbstractC192281104e LIZ = C192280104d.LIZ;
    public AnonymousClass1051 LIZIZ = C192290104n.LIZ;
    public C102Y LIZJ = C102X.LIZ;
    public RelationItemViewMobParams LIZLLL;
    public RelationAdapterConfig LJ;
    public RecUserModelConfig LJFF;
    public RecUserExitConfig LJI;

    public final C104P LIZ() {
        AbstractC192281104e abstractC192281104e = this.LIZ;
        AnonymousClass1051 anonymousClass1051 = this.LIZIZ;
        C102Y c102y = this.LIZJ;
        RelationItemViewMobParams relationItemViewMobParams = this.LIZLLL;
        if (relationItemViewMobParams == null) {
            relationItemViewMobParams = new RelationItemViewMobParams(new RelationItemViewMobParams.Builder());
        }
        RelationAdapterConfig relationAdapterConfig = this.LJ;
        if (relationAdapterConfig == null) {
            relationAdapterConfig = new RelationAdapterConfig(new RelationAdapterConfig.Builder());
        }
        RecUserModelConfig recUserModelConfigLIZ = this.LJFF;
        if (recUserModelConfigLIZ == null) {
            recUserModelConfigLIZ = new RecUserModelConfig.Builder().LIZ();
        }
        RecUserExitConfig recUserExitConfigLIZ = this.LJI;
        if (recUserExitConfigLIZ == null) {
            recUserExitConfigLIZ = new RecUserExitConfig.Builder().LIZ();
        }
        return new C104P(abstractC192281104e, anonymousClass1051, c102y, relationItemViewMobParams, relationAdapterConfig, recUserModelConfigLIZ, recUserExitConfigLIZ);
    }

    public final void LIZIZ(C102Z c102z) {
        Intrinsics.checkNotNullParameter(c102z, "<set-?>");
        this.LIZJ = c102z;
    }
}
