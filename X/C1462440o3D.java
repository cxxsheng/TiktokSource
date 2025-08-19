package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462440o3D extends AbstractC1462450o3E<C078W, InteractEntranceCell, C1462380o37> {
    public C1462380o37 LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462440o3D(Function2<? super InteractEntranceCell, ? super C1462380o37, ? extends C078W> behaviorFactory) {
        super(behaviorFactory);
        Intrinsics.checkNotNullParameter(behaviorFactory, "behaviorFactory");
    }

    public static void LIZJ(InteractEntranceCell data, C078W behavior) {
        InterfaceC1425010n4q interfaceC1425010n4q;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        if ((behavior instanceof InterfaceC1425010n4q) && (interfaceC1425010n4q = (InterfaceC1425010n4q) behavior) != null) {
            interfaceC1425010n4q.m7(data.LJII());
        }
    }

    @Override // X.AbstractC1462450o3E
    public final /* bridge */ /* synthetic */ C078W LIZIZ(InterfaceC1462510o3K interfaceC1462510o3K, C1462420o3B c1462420o3B, C078W c078w) {
        C078W c078w2 = c078w;
        LIZJ((InteractEntranceCell) interfaceC1462510o3K, c078w2);
        return c078w2;
    }
}
