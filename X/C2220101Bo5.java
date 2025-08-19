package X;

import com.lynx.tasm.behavior.LynxContext;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bo5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220101Bo5 implements InterfaceC2220111Bo6 {
    public C2218111Bks LIZ;
    public final ConcurrentHashMap<String, C1CCV> LIZIZ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC2220111Bo6
    public final C1CCV LIZ(LynxContext context, String playerType) {
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(playerType, "default")) {
            if (this.LIZ == null) {
                this.LIZ = new C2218111Bks(context);
            }
            return this.LIZ;
        }
        return this.LIZIZ.get(playerType);
    }
}
