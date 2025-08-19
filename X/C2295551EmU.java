package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.async.IPreloadResultListener;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295551EmU<T> {
    public final CachalotAsyncConfig<T> LIZ;
    public final RecyclerView LIZIZ;
    public final ExecutorService LIZJ;
    public final Function4<RecyclerView.ViewHolder, Integer, T, Boolean, Unit> LIZLLL;
    public final InterfaceC2295641Emd<T> LJ;
    public final Function3<String, Integer, T, C892570YtA> LJFF;
    public final Function4<Integer, Integer, Integer, Boolean, Boolean> LJI;
    public final IAsyncPrefetchStrategy LJII;
    public final IPreloadResultListener LJIIIIZZ;
    public final boolean LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2295551EmU(CachalotAsyncConfig<T> asyncConfig, RecyclerView recyclerView, ExecutorService executor, Function4<? super RecyclerView.ViewHolder, ? super Integer, ? super T, ? super Boolean, Unit> bindViewHolder, InterfaceC2295641Emd<T> dataProvider, Function3<? super String, ? super Integer, ? super T, C892570YtA> cardPreloadConfigs, Function4<? super Integer, ? super Integer, ? super Integer, ? super Boolean, Boolean> skipAsyncBind, IAsyncPrefetchStrategy preloadStrategy, IPreloadResultListener iPreloadResultListener, boolean z) {
        Intrinsics.checkNotNullParameter(asyncConfig, "asyncConfig");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(bindViewHolder, "bindViewHolder");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(cardPreloadConfigs, "cardPreloadConfigs");
        Intrinsics.checkNotNullParameter(skipAsyncBind, "skipAsyncBind");
        Intrinsics.checkNotNullParameter(preloadStrategy, "preloadStrategy");
        this.LIZ = asyncConfig;
        this.LIZIZ = recyclerView;
        this.LIZJ = executor;
        this.LIZLLL = bindViewHolder;
        this.LJ = dataProvider;
        this.LJFF = cardPreloadConfigs;
        this.LJI = skipAsyncBind;
        this.LJII = preloadStrategy;
        this.LJIIIIZZ = iPreloadResultListener;
        this.LJIIIZ = z;
    }
}
