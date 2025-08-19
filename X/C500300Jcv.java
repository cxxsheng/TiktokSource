package X;

import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedPastMemoryExperiment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500300Jcv {
    public static final boolean LIZ(int i, String tag) {
        IExternalService.Companion companion;
        IExternalService orNull;
        IABTestService iABTestServiceAbTestService;
        IMemoriesService iMemoriesServiceMemoriesService;
        IMemoriesService iMemoriesServiceMemoriesService2;
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (i == 6) {
            if (!((C2019007on) CreationFeedPastMemoryExperiment.LIZIZ.getValue()).LIZ() || (orNull = (companion = IExternalService.Companion).getOrNull()) == null || (iABTestServiceAbTestService = orNull.abTestService()) == null || !iABTestServiceAbTestService.supportMemories()) {
                return true;
            }
            IExternalService orNull2 = companion.getOrNull();
            if (orNull2 != null && (iMemoriesServiceMemoriesService2 = orNull2.memoriesService()) != null && (iLocalMemoryHelperLocalMemoryHelper = iMemoriesServiceMemoriesService2.localMemoryHelper()) != null && !iLocalMemoryHelperLocalMemoryHelper.isMemoriesEntranceOpen()) {
                return true;
            }
            IExternalService orNull3 = companion.getOrNull();
            if ((orNull3 != null && (iMemoriesServiceMemoriesService = orNull3.memoriesService()) != null && iMemoriesServiceMemoriesService.hasEnterToday()) || (System.currentTimeMillis() % 86400000) + (((C2019007on) r7.getValue()).LIZIZ() * 60 * 1000) >= 86400000) {
                return true;
            }
        }
        return false;
    }
}
