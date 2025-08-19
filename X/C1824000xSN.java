package X;

import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xSN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824000xSN {
    public final IXRLiveCore LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C1824170xSe LIZLLL;

    public C1824000xSN(XrCallingCoreImpl liveCore, String userId, String roomId, C1824170xSe encoderParamsManager) {
        Intrinsics.checkNotNullParameter(liveCore, "liveCore");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(encoderParamsManager, "encoderParamsManager");
        this.LIZ = liveCore;
        this.LIZIZ = userId;
        this.LIZJ = roomId;
        this.LIZLLL = encoderParamsManager;
    }
}
