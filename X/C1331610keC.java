package X;

import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0keC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331610keC {
    public static final /* synthetic */ C1331610keC LIZ = new C1331610keC();
    public static final IHotSpotFeedService LIZIZ;
    public static final InterfaceC898180Z5h LIZJ;

    public static InterfaceC898180Z5h LIZ() {
        return LIZJ;
    }

    static {
        IHotSpotFeedService iHotSpotFeedServiceLIZ = HotSpotFeedService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iHotSpotFeedServiceLIZ, "getService(...)");
        LIZIZ = iHotSpotFeedServiceLIZ;
        LIZJ = iHotSpotFeedServiceLIZ.getHotSpotLabelHelper();
    }
}
