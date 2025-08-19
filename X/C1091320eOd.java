package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService;
import com.ss.android.ugc.aweme.feed.service.LongPressPanelServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091320eOd {
    public static final ILongPressPanelService LIZ;

    static {
        ILongPressPanelService iLongPressPanelServiceLJIIIIZZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILongPressPanelService.class, false);
        if (serviceFromMap != null) {
            iLongPressPanelServiceLJIIIIZZ = (ILongPressPanelService) serviceFromMap;
        } else {
            iLongPressPanelServiceLJIIIIZZ = LongPressPanelServiceImpl.LJIIIIZZ();
        }
        Intrinsics.checkNotNullExpressionValue(iLongPressPanelServiceLJIIIIZZ, "getService(...)");
        LIZ = iLongPressPanelServiceLJIIIIZZ;
    }
}
