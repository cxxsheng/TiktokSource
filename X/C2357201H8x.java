package X;

import rx.internal.operators.OperatorReplay;

/* renamed from: X.1H8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357201H8x implements C1H48 {
    public final /* synthetic */ C1H8I a;

    /* JADX WARN: Type inference failed for: r0v7, types: [T[], java.lang.Object[]] */
    @Override // X.C1H48
    public final void call() {
        if (!this.a.c) {
            synchronized (this.a.d) {
                if (!this.a.c) {
                    C1H8I c1h8i = this.a;
                    C2357101H8n<OperatorReplay.InnerProducer<T>> c2357101H8n = c1h8i.d;
                    c2357101H8n.LIZIZ = 0;
                    c2357101H8n.LIZLLL = new Object[0];
                    c1h8i.f++;
                    this.a.c = true;
                }
            }
        }
    }

    public C2357201H8x(C1H8I c1h8i) {
        this.a = c1h8i;
    }
}
