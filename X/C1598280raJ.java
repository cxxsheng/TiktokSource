package X;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1598280raJ extends AbstractC1599010rbU<C1598170ra8> {
    public final Deque<C1598170ra8> LIZJ;

    @Override // X.AbstractC1599010rbU
    public final Queue<C1598170ra8> LJII() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ra8, java.lang.Object] */
    @Override // X.AbstractC1599010rbU
    public final C1598170ra8 LJIIIZ() {
        return ((LinkedList) this.LIZJ).pollFirst();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1598280raJ(InterfaceC1599000rbT<C1598170ra8> danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = new LinkedList();
    }

    @Override // X.AbstractC1599010rbU
    public final void LJ(C1598170ra8 danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (((LinkedList) this.LIZJ).size() >= 10) {
            ((LinkedList) this.LIZJ).removeFirst();
        }
        ((LinkedList) this.LIZJ).add(danmaku);
        LJIIJ();
    }
}
