package X;

import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xSR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824040xSR {
    public final IXRLiveCore LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1824040xSR(XrCallingCoreImpl liveCore, String userId, String roomId) {
        Intrinsics.checkNotNullParameter(liveCore, "liveCore");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = liveCore;
        this.LIZIZ = userId;
        this.LIZJ = roomId;
    }
}
