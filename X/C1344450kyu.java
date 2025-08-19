package X;

import com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344450kyu extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "hotsearch";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        String result = data.getResult();
        if (result != null) {
            return Intrinsics.areEqual(Boolean.valueOf(HotSpotFeedService.LIZ().handleScannedHotSearchUri(result)), Boolean.TRUE);
        }
        return false;
    }
}
