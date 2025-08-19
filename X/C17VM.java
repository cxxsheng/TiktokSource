package X;

import com.bytedance.kmp.gamecp.live.api.GameCpInstanceScope;
import com.bytedance.kmp.gamecp.live.api.GameCpInstanceScopeExt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17VM, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17VM implements C17VG, C04N0 {
    public final InterfaceC1935207bH LIZ;
    public final GameCpInstanceScopeExt LIZIZ;
    public final GameCpInstanceScope LIZJ;

    @Override // X.C04N0
    public final void start() {
        C21234017wV.LIZ(this.LIZIZ);
        C21234017wV.LIZ(this.LIZJ);
    }

    public C17VM(InterfaceC1935207bH roomInstance) {
        Intrinsics.checkNotNullParameter(roomInstance, "roomInstance");
        this.LIZ = roomInstance;
        GameCpInstanceScopeExt.__ScopeImpl __scopeimpl = new GameCpInstanceScopeExt.__ScopeImpl(roomInstance.LIZLLL());
        __scopeimpl.setGameCpInstanceExt(this);
        __scopeimpl.__buildScope();
        this.LIZIZ = __scopeimpl;
        GameCpInstanceScope.__ScopeImpl __scopeimpl2 = new GameCpInstanceScope.__ScopeImpl(__scopeimpl);
        __scopeimpl2.setGameCpInstance(this);
        __scopeimpl2.__buildScope();
        this.LIZJ = __scopeimpl2;
        new HashMap();
    }
}
