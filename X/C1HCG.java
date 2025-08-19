package X;

import rx.internal.util.atomic.LinkedQueueNode;

/* renamed from: X.1HCG, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HCG<E> extends AbstractC1281670jLe<E> {
    public static final long b = C2357711HAw.LIZ(C1HCG.class, "producerNode");
    public LinkedQueueNode<E> a;

    public final LinkedQueueNode<E> LIZ() {
        return (LinkedQueueNode) C2357711HAw.LIZ.getObjectVolatile(this, b);
    }
}
