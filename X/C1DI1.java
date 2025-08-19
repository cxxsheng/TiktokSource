package X;

import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DI1, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DI1 {
    public C19867812hd LIZ;
    public PayloadItem LIZIZ;
    public final SdkResponse LIZJ;
    public final List<C1DHG> LIZLLL;
    public final C2257341DGv LJ;

    public final String LIZ() {
        C19867812hd c19867812hd = this.LIZ;
        List<C1603020rhx> headers = null;
        if (c19867812hd != null) {
            headers = c19867812hd.LIZJ;
        } else {
            PayloadItem payloadItem = this.LIZIZ;
            if (payloadItem != null) {
                headers = payloadItem.getHeaders();
            }
        }
        String strLIZIZ = C2257601DHv.LIZIZ(headers);
        if (strLIZIZ == null) {
            return this.LIZJ.internal_ext;
        }
        return strLIZIZ;
    }

    public C1DI1(SdkResponse sdkResponse, List<C1DHG> decodePackets, C2257341DGv sdkStat) {
        Intrinsics.checkNotNullParameter(sdkResponse, "sdkResponse");
        Intrinsics.checkNotNullParameter(decodePackets, "decodePackets");
        Intrinsics.checkNotNullParameter(sdkStat, "sdkStat");
        this.LIZJ = sdkResponse;
        this.LIZLLL = decodePackets;
        this.LJ = sdkStat;
    }
}
