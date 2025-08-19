package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cKX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011900cKX {
    public String LIZ;
    public List<String> LIZIZ;

    public C1011900cKX() {
        List<String> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        this.LIZIZ = listEmptyList;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardFreqControlTestTarget(scene=");
        sb.append(this.LIZ);
        sb.append(", poiIds=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
