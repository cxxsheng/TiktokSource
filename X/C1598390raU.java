package X;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1598390raU extends AbstractC1599010rbU<InterfaceC1594020rTR> {
    public final Deque<InterfaceC1594020rTR> LIZJ;

    @Override // X.AbstractC1599010rbU
    public final Queue<InterfaceC1594020rTR> LJII() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1599010rbU
    /* renamed from: LJIIL, reason: merged with bridge method [inline-methods] */
    public InterfaceC1594020rTR LJIIIZ() {
        return (InterfaceC1594020rTR) ((LinkedList) this.LIZJ).pollFirst();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1598390raU(InterfaceC1599000rbT<InterfaceC1594020rTR> danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = new LinkedList();
    }

    @Override // X.AbstractC1599010rbU
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public void LJ(InterfaceC1594020rTR danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (((LinkedList) this.LIZJ).size() >= 200) {
            ((LinkedList) this.LIZJ).removeFirst();
        }
        ((LinkedList) this.LIZJ).add(danmaku);
        LJIIJ();
    }
}
