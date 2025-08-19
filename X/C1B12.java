package X;

import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.playlet.cinema.common.OperatorType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B12, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B12 implements C1B16 {
    public final List<C2Model> LIZ;
    public final OperatorType LIZIZ;
    public final boolean LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1B12(List<? extends C2Model> list, OperatorType operatorType, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(operatorType, "operatorType");
        this.LIZ = list;
        this.LIZIZ = operatorType;
        this.LIZJ = z;
    }
}
