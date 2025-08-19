package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bduploader.BDImageInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881940yxp extends AbstractC1881930yxo {
    public final Map<String, BDImageInfo> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success response:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C1881940yxp(Map<String, BDImageInfo> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = response;
    }
}
