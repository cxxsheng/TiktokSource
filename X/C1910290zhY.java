package X;

import com.bytedance.locallife.dito.core.update.Op;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910290zhY extends C1910300zhZ {
    public final String LIZIZ;
    public final int LIZJ;
    public final List<BaseDitoModel<?>> LIZLLL;
    public final Object LJ;

    public C1910290zhY() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1910290zhY(Op op, String containerType, int i, List list) {
        super(op);
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        this.LIZIZ = containerType;
        this.LIZJ = i;
        this.LIZLLL = list;
        this.LJ = null;
    }
}
