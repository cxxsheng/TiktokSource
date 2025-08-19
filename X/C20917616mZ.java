package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20917616mZ extends AbstractC20916316mM {
    public final C20912516lk LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20917616mZ(C20912516lk pkInfo, PkBaseStateMachine.Source source) {
        super(source, "BattleFinishEvent");
        Intrinsics.checkNotNullParameter(pkInfo, "pkInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZJ = pkInfo;
    }
}
