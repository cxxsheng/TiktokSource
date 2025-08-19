package X;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesRepoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;

/* renamed from: X.0JZ5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0JZ5 {
    public static IMemoriesService LIZ;

    public static final IMemoriesRepoService LIZ() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().repoService();
    }

    public static final IMemoriesService LIZIZ() {
        IMemoriesService iMemoriesServiceMemoriesService;
        if (LIZ == null) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null) {
                iMemoriesServiceMemoriesService = orNull.memoriesService();
            } else {
                iMemoriesServiceMemoriesService = null;
            }
            LIZ = iMemoriesServiceMemoriesService;
        }
        return LIZ;
    }
}
