package X;

import com.lynx.jsbridge.LynxModule;
import com.lynx.tasm.behavior.Behavior;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21094017Zv extends C17ZN implements InterfaceC21092517Zg {
    public final List<C1534300pv7> LJ = new ArrayList();
    public final List<Behavior> LJFF = new ArrayList();

    @Override // X.InterfaceC21092517Zg
    public final void LIZLLL(Behavior behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        ((ArrayList) this.LJFF).add(behavior);
    }

    @Override // X.InterfaceC21092517Zg
    public final void LIZJ(final Class clz, final C21092617Zh c21092617Zh) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        ((ArrayList) this.LJ).add(new C1534300pv7() { // from class: X.17Zw
            public final /* synthetic */ String LIZLLL = "aiolink-message";

            @Override // X.C1534300pv7
            public final Class<? extends LynxModule> LIZ() {
                return clz;
            }

            @Override // X.C1534300pv7
            public final String LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.C1534300pv7
            public final Object LIZJ() {
                return c21092617Zh;
            }
        });
    }
}
