package X;

import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1664000tIJ {
    public final HorizonParams LIZ;
    public final List<InterfaceC1664060tIP> LIZIZ;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public abstract void LIZLLL(int i);

    public abstract void LJ(List<? extends HorizonStruct> list);

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1664000tIJ(HorizonParams horizonParams, List<? extends InterfaceC1664060tIP> providers) {
        Intrinsics.checkNotNullParameter(horizonParams, "horizonParams");
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.LIZ = horizonParams;
        this.LIZIZ = providers;
    }
}
