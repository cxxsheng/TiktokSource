package X;

import com.bytedance.android.live.revlink.api.ILinkService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593050rRs {
    public static final void LIZ(InterfaceC1593060rRt builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        InterfaceC1460850o0e revenueLinkDataHolder = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getRevenueLinkDataHolder();
        builder.LIZJ(revenueLinkDataHolder.getChannelId());
        builder.LJIIJJI(revenueLinkDataHolder.LJJJJZ());
        builder.LJI((int) revenueLinkDataHolder.getDuration());
        builder.LIZIZ(revenueLinkDataHolder.sd());
        builder.LJIIJ(revenueLinkDataHolder.LJJJJLL());
        builder.LJIIIIZZ(revenueLinkDataHolder.td());
        builder.LIZ(revenueLinkDataHolder.getRequestId());
        builder.LJIIIZ(revenueLinkDataHolder.qd());
        builder.LJII(revenueLinkDataHolder.getTheme());
    }
}
