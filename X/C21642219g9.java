package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.staytime.FeedEntryStayTimeServiceImpl;
import com.ss.android.ugc.aweme.feed.core.event.EntryName;
import com.ss.android.ugc.aweme.feed.core.service.IFeedEntryStayTimeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19g9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21642219g9 implements IFeedEntryStayTimeService {
    public static final C21642219g9 LIZIZ = new C21642219g9();
    public final /* synthetic */ IFeedEntryStayTimeService LIZ;

    @Override // com.ss.android.ugc.aweme.feed.core.service.IFeedEntryStayTimeService
    public final void LIZ(C21642419gB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.feed.core.service.IFeedEntryStayTimeService
    public final InterfaceC21642119g8 LIZIZ(EntryName enterName, InterfaceC21638619fZ delegate) {
        Intrinsics.checkNotNullParameter(enterName, "enterName");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return this.LIZ.LIZIZ(enterName, delegate);
    }

    public C21642219g9() {
        IFeedEntryStayTimeService iFeedEntryStayTimeServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedEntryStayTimeService.class, false);
        if (serviceFromMap != null) {
            iFeedEntryStayTimeServiceLIZJ = (IFeedEntryStayTimeService) serviceFromMap;
        } else {
            iFeedEntryStayTimeServiceLIZJ = FeedEntryStayTimeServiceImpl.LIZJ();
        }
        this.LIZ = iFeedEntryStayTimeServiceLIZJ;
    }
}
