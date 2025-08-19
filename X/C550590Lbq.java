package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.following.qa.VideoQAServiceImpl;
import com.ss.android.ugc.aweme.following.videoqa.IVideoQAService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550590Lbq {
    public static final IVideoQAService LIZ;

    static {
        IVideoQAService iVideoQAServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVideoQAService.class, false);
        if (serviceFromMap != null) {
            iVideoQAServiceLJII = (IVideoQAService) serviceFromMap;
        } else {
            iVideoQAServiceLJII = VideoQAServiceImpl.LJII();
        }
        Intrinsics.checkNotNullExpressionValue(iVideoQAServiceLJII, "getService(...)");
        LIZ = iVideoQAServiceLJII;
    }
}
