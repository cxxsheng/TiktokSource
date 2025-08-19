package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20918216mf extends AbstractC20916316mM {
    public final C20912516lk LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20918216mf(C20912516lk pkInfo, PkBaseStateMachine.Source source, boolean z) {
        super(source, "GetBattleState");
        Intrinsics.checkNotNullParameter(pkInfo, "pkInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZJ = pkInfo;
        this.LIZLLL = z;
    }
}
