package X;

import com.google.common.base.Function;
import java.util.Iterator;

/* renamed from: X.185W, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C185W extends AbstractC212693185g<Object, Object> {
    public final /* synthetic */ Function b;

    @Override // X.AbstractC212693185g
    public final Object LIZ(Object obj) {
        return this.b.apply(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C185W(Iterator it, Function function) {
        super(it);
        this.b = function;
    }
}
