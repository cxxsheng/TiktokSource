package X;

import X.C0M9A;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultBroadcastSource;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryFactory;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryReleaser;
import com.bytedance.creativex.mediaimport.repository.internal.strategy.DefaultCategoryStrategy;
import com.ss.android.ugc.aweme.album.repo.compat.DefaultAlbumModelIterator;
import com.ss.android.ugc.aweme.album.repo.compat.DefaultAlbumModelPublisher;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C567880M8x extends DefaultMaterialRepositoryFactory {
    public final DefaultAlbumModelPublisher LJI() {
        C567860M8v c567860M8vLIZLLL = LIZLLL();
        final InterfaceC567820M8r interfaceC567820M8rLIZIZ = LIZIZ();
        final DefaultCategoryStrategy defaultCategoryStrategy = this.LJIILIIL;
        if (defaultCategoryStrategy == null) {
            defaultCategoryStrategy = new DefaultCategoryStrategy();
            this.LJIILIIL = defaultCategoryStrategy;
        }
        Function1<C0GRD, C0M9W> function1LIZJ = LIZJ();
        ArrayList arrayList = new ArrayList();
        List<C0GRD> listLJ = LJ();
        for (C0GRD c0grd : ((C567530M7o) interfaceC567820M8rLIZIZ).LIZ) {
            if (c0grd == BuiltInMaterialType.ALL) {
                for (Object obj : listLJ) {
                    if (!arrayList.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
            } else if (!arrayList.contains(c0grd)) {
                arrayList.add(c0grd);
            }
        }
        final DefaultBroadcastSource defaultBroadcastSourceLIZLLL = c567860M8vLIZLLL.LIZLLL(arrayList);
        return new DefaultAlbumModelPublisher(new Function0<DefaultAlbumModelIterator>() { // from class: com.ss.android.ugc.aweme.album.repo.compat.CompatMaterialRepositoryFactory$createAlbumPublisher$albumModelIteratorProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ DefaultAlbumModelIterator invoke() {
                DefaultAlbumModelIterator defaultAlbumModelIterator = new DefaultAlbumModelIterator(defaultBroadcastSourceLIZLLL, defaultCategoryStrategy, interfaceC567820M8rLIZIZ, this.LJIILLIIL);
                C0M9A c0m9a = this.LJIILJJIL;
                if (c0m9a != null) {
                    defaultAlbumModelIterator.e = c0m9a;
                }
                return defaultAlbumModelIterator;
            }
        }, function1LIZJ.invoke(null), new DefaultMaterialRepositoryReleaser(this.LIZ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C567880M8x(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }
}
