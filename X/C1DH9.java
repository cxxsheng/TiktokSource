package X;

import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.utils.WSUtils;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DH9, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DH9 implements C1DH4, C1DHA {
    public final C1777800wFr LIZ = new C1777800wFr("gzip");

    @Override // X.C1DHA
    public final List<C1602920rhn> getInfo() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.LIZ.LIZJ());
    }

    @Override // X.C1DH4
    public final Map<String, String> LIZIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("compress", "gzip"));
    }

    @Override // X.C1DH4
    public final byte[] LIZ(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        byte[] payload = payloadItem.getPayload();
        if (Intrinsics.areEqual(WSUtils.getCompressType(payloadItem), "gzip")) {
            return this.LIZ.LIZIZ(new GZIPInputStream(new ByteArrayInputStream(payloadItem.getPayload())), payloadItem.getPayload().length);
        }
        Intrinsics.checkNotNull(payload);
        return payload;
    }
}
