package X;

import com.bytedance.ruler.base.interfaces.Operator;

/* renamed from: X.1F1M, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F1M extends C1F1Q {
    public final Operator LIZJ;

    @Override // X.C1F1Q
    public final int LIZ() {
        return this.LIZJ.getPriority();
    }

    public C1F1M(Operator operator, String str) {
        super(str, 0);
        this.LIZJ = operator;
    }
}
