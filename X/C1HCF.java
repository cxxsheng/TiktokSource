package X;

import rx.internal.util.atomic.LinkedQueueNode;

/* renamed from: X.1HCF, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HCF<E> extends C1HCH<E> {
    public static final long d = C2357711HAw.LIZ(C1HCF.class, "consumerNode");
    public LinkedQueueNode<E> c;

    public final LinkedQueueNode<E> LIZLLL() {
        return (LinkedQueueNode) C2357711HAw.LIZ.getObjectVolatile(this, d);
    }
}
