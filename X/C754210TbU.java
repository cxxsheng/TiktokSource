package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bduploader.BDImageInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754210TbU extends AbstractC754200TbT {
    public final Map<String, BDImageInfo> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success response:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C754210TbU(Map<String, BDImageInfo> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = response;
    }
}
