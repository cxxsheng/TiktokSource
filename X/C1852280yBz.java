package X;

import com.im.platform.aweme.moment.IMomentFlavorService;
import com.im.platform.aweme.moment.MomentFlavorDefaultServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852280yBz implements IMomentFlavorService {
    public static final C1852280yBz LIZIZ = new C1852280yBz();
    public final /* synthetic */ IMomentFlavorService LIZ;

    @Override // com.im.platform.aweme.moment.IMomentFlavorService
    public final String getCircleType(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.getCircleType(uid);
    }

    @Override // com.im.platform.aweme.moment.IMomentFlavorService
    public final boolean isSkylightBubbleHide() {
        return this.LIZ.isSkylightBubbleHide();
    }

    public C1852280yBz() {
        IMomentFlavorService iMomentFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMomentFlavorService.class, false);
        if (serviceFromMap != null) {
            iMomentFlavorServiceLIZ = (IMomentFlavorService) serviceFromMap;
        } else {
            iMomentFlavorServiceLIZ = MomentFlavorDefaultServiceImpl.LIZ();
        }
        this.LIZ = iMomentFlavorServiceLIZ;
    }
}
