package X;

import com.bytedance.news.common.service.manager.IService;
import com.ixigua.create.protocol.common.ICreateCommonInputService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l13, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345780l13 {
    public static InterfaceC838690WoS LIZ() {
        IService iServiceLIZ = C1345750l10.LIZ(ICreateCommonInputService.class);
        if (iServiceLIZ == null) {
            Intrinsics.throwNpe();
        }
        return ((ICreateCommonInputService) iServiceLIZ).getNavAdapter();
    }

    public static InterfaceC1902580zV7 LIZIZ() {
        IService iServiceLIZ = C1345750l10.LIZ(ICreateCommonInputService.class);
        if (iServiceLIZ == null) {
            Intrinsics.throwNpe();
        }
        return ((ICreateCommonInputService) iServiceLIZ).getNetworkAdapter();
    }
}
