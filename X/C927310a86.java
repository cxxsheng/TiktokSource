package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a86, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927310a86 implements InterfaceC927440a8J {
    public static final Map<Integer, C927310a86> LJ = new LinkedHashMap();
    public final C282550Ava LIZ;
    public InterfaceC927350a8A LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC927440a8J
    public final String LIZIZ() {
        InterfaceC927350a8A interfaceC927350a8A = this.LIZIZ;
        if (interfaceC927350a8A != null) {
            return interfaceC927350a8A.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC927440a8J
    public final boolean LJJJJL() {
        InterfaceC927350a8A interfaceC927350a8A = this.LIZIZ;
        if (interfaceC927350a8A != null) {
            return interfaceC927350a8A.LJJJJL();
        }
        return false;
    }

    @Override // X.InterfaceC927440a8J
    public final void release() {
        InterfaceC927350a8A interfaceC927350a8A = this.LIZIZ;
        if (interfaceC927350a8A != null) {
            interfaceC927350a8A.release();
        }
        this.LIZIZ = null;
        LJ.remove(Integer.valueOf(this.LIZJ));
    }

    @Override // X.InterfaceC927440a8J
    public final void LJJJJZ(boolean z) {
        InterfaceC927350a8A interfaceC927350a8A = this.LIZIZ;
        if (interfaceC927350a8A != null) {
            interfaceC927350a8A.LJJJJZ(z);
        }
    }

    public C927310a86(C778450UYu initParamsBuilder) {
        Intrinsics.checkNotNullParameter(initParamsBuilder, "initParamsBuilder");
        this.LIZ = initParamsBuilder.LIZ;
        this.LIZJ = -1;
    }

    @Override // X.InterfaceC927440a8J
    public final boolean LJJJJLI(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        InterfaceC927350a8A interfaceC927350a8A = this.LIZIZ;
        if (interfaceC927350a8A != null) {
            return interfaceC927350a8A.LJJJJLI(uniqueKey);
        }
        return false;
    }

    @Override // X.InterfaceC927440a8J
    public final void LJJJJLL(C281670AuA enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        InterfaceC927350a8A interfaceC927350a8A = this.LIZIZ;
        if (interfaceC927350a8A != null) {
            interfaceC927350a8A.LJJJJLL(enterParams);
        }
    }
}
