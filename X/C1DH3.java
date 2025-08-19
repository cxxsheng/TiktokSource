package X;

import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.utils.WSUtils;
import java.io.IOException;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DH3, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DH3 implements C1DH4 {
    @Override // X.C1DH4
    public final Map<String, String> LIZIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("compress", "gzip"));
    }

    @Override // X.C1DH4
    public final byte[] LIZ(PayloadItem payloadItem) throws IOException {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        byte[] originPayload = payloadItem.getPayload();
        if (Intrinsics.areEqual(WSUtils.getCompressType(payloadItem), "gzip")) {
            byte[] bArrLIZ = C444460HOf.LIZ(originPayload);
            Intrinsics.checkNotNullExpressionValue(bArrLIZ, "GzipUtils.decompress(originPayload)");
            return bArrLIZ;
        }
        Intrinsics.checkNotNullExpressionValue(originPayload, "originPayload");
        return originPayload;
    }
}
