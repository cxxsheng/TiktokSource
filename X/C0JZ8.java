package X;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService;

/* renamed from: X.0JZ8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0JZ8 {
    public static final ILocalMemoryHelper LIZ() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper();
    }

    public static final IMemoriesPrivateService LIZIZ() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().privateService();
    }
}
