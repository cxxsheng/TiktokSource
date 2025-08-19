package X;

import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1304120jvr {
    public MobParams LIZ;

    public AbstractC1304120jvr() {
        this(0);
    }

    public abstract void LIZ(InterfaceC1304110jvq interfaceC1304110jvq);

    public abstract long LIZIZ();

    public abstract void LIZJ();

    public AbstractC1304120jvr(int i) {
        MobParams mobParams = MobParamsKt.getEMPTY_MOB_PARAMS();
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = mobParams;
    }
}
