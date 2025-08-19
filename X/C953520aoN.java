package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.platform.ILiveProfilePlatformService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953520aoN {
    public static final ILiveProfilePlatformService LIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveProfilePlatformService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (ILiveProfilePlatformService) iServiceLJIIJ;
    }
}
