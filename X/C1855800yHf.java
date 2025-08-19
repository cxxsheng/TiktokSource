package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.incentive.IIMFeedShareTaskServiceImpl;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855800yHf implements IIMFeedShareTaskService {
    public static final C1855800yHf LIZIZ = new C1855800yHf();
    public final /* synthetic */ IIMFeedShareTaskService LIZ;

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final List<IMContact> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final C1855810yHg LIZIZ(Aweme aweme, String str) {
        return this.LIZ.LIZIZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final void LIZLLL(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.LIZ.LIZLLL(contact);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMFeedShareTaskService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    public C1855800yHf() {
        IIMFeedShareTaskService iIMFeedShareTaskServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMFeedShareTaskService.class, false);
        if (serviceFromMap != null) {
            iIMFeedShareTaskServiceLJFF = (IIMFeedShareTaskService) serviceFromMap;
        } else {
            iIMFeedShareTaskServiceLJFF = IIMFeedShareTaskServiceImpl.LJFF();
        }
        this.LIZ = iIMFeedShareTaskServiceLJFF;
    }
}
