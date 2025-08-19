package X;

import androidx.lifecycle.LifecycleObserver;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* renamed from: X.0FEJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FEJ {
    public final List<InterfaceC390660FDh> LIZ;
    public final C390640FDf LIZIZ;
    public final C375960Ehr LIZJ;
    public final C375930Eho LIZLLL;
    public final LifecycleObserver LJ;
    public final StateFlow<Boolean> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C0FEJ(C0FEK builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        List list = builder.LIZ;
        List list2 = list;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pages");
            list2 = null;
        }
        this.LIZ = list2;
        C390640FDf c390640FDf = builder.LIZIZ;
        this.LIZIZ = c390640FDf == null ? new C390640FDf(null, null, null, 7) : c390640FDf;
        C375960Ehr c375960Ehr = builder.LIZJ;
        if (c375960Ehr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchConfig");
            c375960Ehr = null;
        }
        this.LIZJ = c375960Ehr;
        C375930Eho c375930Eho = builder.LIZLLL;
        this.LIZLLL = c375930Eho == null ? new C375930Eho(null, 3) : c375930Eho;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
    }
}
