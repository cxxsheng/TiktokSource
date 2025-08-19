package X;

import com.bytedance.news.common.service.manager.IService;
import com.ixigua.create.protocol.videomanage.input.IVideoManageInputService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345760l11 {
    public static InterfaceC1350180l89 LIZ() {
        IService iServiceLIZ = C1345750l10.LIZ(IVideoManageInputService.class);
        if (iServiceLIZ == null) {
            Intrinsics.throwNpe();
        }
        return ((IVideoManageInputService) iServiceLIZ).getVideoManageNavAdapter();
    }
}
