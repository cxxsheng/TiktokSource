package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMIncentiveShareTaskService;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveShareTaskServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855790yHe implements IIMIncentiveShareTaskService {
    public static final C1855790yHe LIZIZ = new C1855790yHe();
    public final /* synthetic */ IIMIncentiveShareTaskService LIZ;

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMIncentiveShareTaskService
    public final void LIZ(List<? extends IMContact> contacts, IncentiveFeedShareTask task) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ.LIZ(contacts, task);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMIncentiveShareTaskService
    public final C1855810yHg LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMIncentiveShareTaskService
    public final void LIZJ(C1855880yHn c1855880yHn, boolean z) {
        this.LIZ.LIZJ(c1855880yHn, z);
    }

    public C1855790yHe() {
        IIMIncentiveShareTaskService iIMIncentiveShareTaskServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMIncentiveShareTaskService.class, false);
        if (serviceFromMap != null) {
            iIMIncentiveShareTaskServiceLIZLLL = (IIMIncentiveShareTaskService) serviceFromMap;
        } else {
            iIMIncentiveShareTaskServiceLIZLLL = IMIncentiveShareTaskServiceImpl.LIZLLL();
        }
        this.LIZ = iIMIncentiveShareTaskServiceLIZLLL;
    }
}
