package X;

import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.102U, reason: invalid class name */
/* loaded from: classes33.dex */
public class C102U implements C100E {
    public final /* synthetic */ RecUserRepository LIZ;

    public C102U(RecUserRepository recUserRepository) {
        this.LIZ = recUserRepository;
    }

    @Override // X.C100E
    public void LIZ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        RecUserRepository recUserRepository = this.LIZ;
        C102W c102w = recUserRepository.LJIIIIZZ;
        if (c102w != null) {
            int i = recUserRepository.LJ;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            c102w.LIZIZ(throwable, z);
        }
    }

    @Override // X.C100E
    public void LIZIZ(List<? extends C100K> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        RecUserRepository recUserRepository = this.LIZ;
        C102W c102w = recUserRepository.LJIIIIZZ;
        if (c102w != null) {
            boolean zHasMore = false;
            boolean z = true;
            if (recUserRepository.LJ != 1) {
                z = false;
            }
            RecommendList recommendList = recUserRepository.LJIIIZ;
            if (recommendList != null) {
                zHasMore = recommendList.hasMore();
            }
            CollectionsKt__CollectionsJVMKt.listOf(this.LIZ.LJIIIZ);
            c102w.LIZ(z, list, zHasMore);
        }
    }
}
