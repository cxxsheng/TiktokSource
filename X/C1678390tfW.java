package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletPlayFailedService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678390tfW implements IPlayletPlayFailedService {
    public static final C1678390tfW LIZIZ = new C1678390tfW();
    public final /* synthetic */ IPlayletPlayFailedService LIZ;

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPlayFailedService
    public final boolean LIZ(long j, String str, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return this.LIZ.LIZ(j, str, from);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPlayFailedService
    public final boolean LIZIZ(Aweme aweme, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return this.LIZ.LIZIZ(aweme, from);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPlayFailedService
    public final boolean LIZJ(long j) {
        return this.LIZ.LIZJ(j);
    }

    public C1678390tfW() {
        IPlayletPlayFailedService iPlayletPlayFailedServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletPlayFailedService.class, false);
        if (serviceFromMap != null) {
            iPlayletPlayFailedServiceLIZLLL = (IPlayletPlayFailedService) serviceFromMap;
        } else {
            iPlayletPlayFailedServiceLIZLLL = PlayletPlayFailedService.LIZLLL();
        }
        this.LIZ = iPlayletPlayFailedServiceLIZLLL;
    }
}
