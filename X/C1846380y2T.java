package X;

import android.app.Activity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.service.SingleBizServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.single.api.ISingleBizService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y2T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846380y2T implements ISingleBizService {
    public static final C1846380y2T LIZIZ = new C1846380y2T();
    public final /* synthetic */ ISingleBizService LIZ;

    @Override // com.ss.android.ugc.aweme.im.single.api.ISingleBizService
    public final InterfaceC399080Fe3 LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.single.api.ISingleBizService
    public final InterfaceC530110Kju LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.single.api.ISingleBizService
    public final void LIZJ(Activity context, IMUser user, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.LIZJ(context, user, z, z2, z3, z4, z5);
    }

    public C1846380y2T() {
        ISingleBizService iSingleBizServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISingleBizService.class, false);
        if (serviceFromMap != null) {
            iSingleBizServiceLIZLLL = (ISingleBizService) serviceFromMap;
        } else {
            iSingleBizServiceLIZLLL = SingleBizServiceImpl.LIZLLL();
        }
        this.LIZ = iSingleBizServiceLIZLLL;
    }
}
