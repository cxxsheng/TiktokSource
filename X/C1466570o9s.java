package X;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0o9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466570o9s implements InterfaceC1458490nwq {
    public final ArrayDeque<C1389905Pi> LIZ = new ArrayDeque<>();
    public final ArrayList<C1389905Pi> LIZIZ = new ArrayList<>();

    @Override // X.InterfaceC1458490nwq
    public final List<C1389905Pi> getAll() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1458490nwq
    public final C1389905Pi poll() {
        return this.LIZ.poll();
    }
}
