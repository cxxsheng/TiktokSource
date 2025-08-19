package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360000DxD {
    public final C360930Dyi LIZ;
    public final AtomicReference<Pair<Long, DownLinkDataResponse>> LIZIZ;
    public final AtomicReference<YataProtocol> LIZJ;

    public final long LIZ() {
        long jLongValue;
        Pair<Long, DownLinkDataResponse> pair = this.LIZIZ.get();
        if (pair != null) {
            jLongValue = pair.getFirst().longValue();
        } else {
            jLongValue = Long.MIN_VALUE;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("RollBackImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRollBackVersion: ");
        sb.append(jLongValue);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        return jLongValue;
    }

    public C360000DxD(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = new AtomicReference<>(new Pair(Long.MIN_VALUE, null));
        this.LIZJ = new AtomicReference<>(null);
    }
}
