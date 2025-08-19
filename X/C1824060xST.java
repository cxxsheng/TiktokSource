package X;

import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xST, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824060xST {
    public final IXRLiveCore LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1824060xST(XrCallingCoreImpl liveCore, String userId, String roomId) {
        Intrinsics.checkNotNullParameter(liveCore, "liveCore");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = liveCore;
        this.LIZIZ = userId;
        this.LIZJ = roomId;
    }
}
