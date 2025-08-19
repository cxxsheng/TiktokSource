package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1708, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1708 {
    public static final boolean LIZ(IRegion iRegion, IRegion iRegion2) {
        if (iRegion == null || iRegion2 == null || !Intrinsics.areEqual(iRegion.getInteractId(), iRegion2.getInteractId()) || iRegion.getStatus() != iRegion2.getStatus() || iRegion.LLILZLL() != iRegion2.LLILZLL()) {
            return false;
        }
        C20956516sq c20956516sq = C20956516sq.LIZ;
        c20956516sq.getClass();
        if (((Boolean) C20956516sq.LJ.getValue(c20956516sq, C20956516sq.LIZIZ[2])).booleanValue() && (iRegion.getX() != iRegion2.getX() || iRegion.getY() != iRegion2.getY() || iRegion.getWidth() != iRegion2.getWidth() || iRegion.getHeight() != iRegion2.getHeight())) {
            return false;
        }
        return true;
    }
}
