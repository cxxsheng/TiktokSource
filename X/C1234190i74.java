package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService;
import com.ss.android.ugc.aweme.music.service.MusicInternalServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i74, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234190i74 {
    public static final IMusicInternalService LIZ;

    static {
        IMusicInternalService iMusicInternalServiceLJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicInternalService.class, false);
        if (serviceFromMap != null) {
            iMusicInternalServiceLJI = (IMusicInternalService) serviceFromMap;
        } else {
            iMusicInternalServiceLJI = MusicInternalServiceImpl.LJI();
        }
        Intrinsics.checkNotNullExpressionValue(iMusicInternalServiceLJI, "getService(...)");
        LIZ = iMusicInternalServiceLJI;
    }
}
