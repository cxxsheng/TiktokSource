package X;

import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryReleaser;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567890M8y implements C0M9D {
    public final InterfaceC567630M7y LIZ;
    public final C0M9B LIZIZ;
    public final C0M97 LIZJ;
    public final Function1<C0GRD, C0M9W> LIZLLL;

    @Override // X.C0M9D
    public final C0M8V<IFolderItem, Map<InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>>> LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.C0M9D
    public final Observable<List<C0M99>> LIZIZ() {
        return this.LIZJ.request();
    }

    public C567890M8y(C567860M8v listIterableSource, C0M91 publisherSource, C0M97 categoryFetcher, Function1 iteratorIndexerProvider, DefaultMaterialRepositoryReleaser repositoryReleaser) {
        Intrinsics.checkNotNullParameter(listIterableSource, "listIterableSource");
        Intrinsics.checkNotNullParameter(publisherSource, "publisherSource");
        Intrinsics.checkNotNullParameter(categoryFetcher, "categoryFetcher");
        Intrinsics.checkNotNullParameter(iteratorIndexerProvider, "iteratorIndexerProvider");
        Intrinsics.checkNotNullParameter(repositoryReleaser, "repositoryReleaser");
        this.LIZ = listIterableSource;
        this.LIZIZ = publisherSource;
        this.LIZJ = categoryFetcher;
        this.LIZLLL = iteratorIndexerProvider;
        C568030M9m c568030M9m = C0M9X.LIZJ;
        if ((c568030M9m == null ? new C568030M9m(0) : c568030M9m).LIZ.invoke().booleanValue() && iteratorIndexerProvider.invoke(null) == iteratorIndexerProvider.invoke(null)) {
            "iterator indexer cannot share between different instances".toString();
            throw new IllegalArgumentException("iterator indexer cannot share between different instances");
        }
    }
}
