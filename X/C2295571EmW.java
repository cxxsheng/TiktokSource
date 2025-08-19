package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.core.async.Mode;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295571EmW {
    public final Function2<Integer, Boolean, RecyclerView.ViewHolder> LIZ;
    public final InterfaceC2295641Emd<?> LIZIZ;
    public final ExecutorService LIZJ;
    public final Set<Integer> LIZLLL;
    public final Function4<Integer, Integer, Integer, Boolean, Boolean> LJ;
    public final RecyclerView LJFF;
    public final Mode LJI;
    public final C2295531EmS<RecyclerView.ViewHolder> LJII;

    public C2295571EmW(C2295581EmX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config.LIZJ;
        this.LIZIZ = config.LIZIZ;
        ExecutorService executorService = config.LIZLLL;
        this.LIZJ = executorService;
        this.LIZLLL = config.LJ;
        Function4<Integer, Integer, Integer, Boolean, Boolean> function4 = config.LJFF;
        this.LJ = function4;
        this.LJFF = config.LIZ;
        this.LJI = config.LJII;
        this.LJII = new C2295531EmS<>(new C2295631Emc(function4, executorService, "async create"));
    }
}
