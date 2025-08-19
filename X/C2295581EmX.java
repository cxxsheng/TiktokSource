package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.core.async.IPreloadResultListener;
import com.ss.ugc.android.cachalot.core.async.Mode;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295581EmX {
    public final RecyclerView LIZ;
    public final InterfaceC2295641Emd<?> LIZIZ;
    public final Function2<Integer, Boolean, RecyclerView.ViewHolder> LIZJ;
    public final ExecutorService LIZLLL;
    public final Set<Integer> LJ;
    public final Function4<Integer, Integer, Integer, Boolean, Boolean> LJFF;
    public final IPreloadResultListener LJI;
    public final Mode LJII;

    public C2295581EmX(RecyclerView recyclerView, InterfaceC2295641Emd loader, Function2 createViewHolder, ExecutorService executor, Function4 skipCreateVHAsync, C2295651Eme c2295651Eme, Mode viewHolderCreateMode) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(createViewHolder, "createViewHolder");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(skipCreateVHAsync, "skipCreateVHAsync");
        Intrinsics.checkNotNullParameter(viewHolderCreateMode, "viewHolderCreateMode");
        this.LIZ = recyclerView;
        this.LIZIZ = loader;
        this.LIZJ = createViewHolder;
        this.LIZLLL = executor;
        this.LJ = null;
        this.LJFF = skipCreateVHAsync;
        this.LJI = c2295651Eme;
        this.LJII = viewHolderCreateMode;
    }
}
