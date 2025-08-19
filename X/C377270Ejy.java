package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ejy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377270Ejy {
    public final Map<String, C377290Ek0> LIZ;
    public final List<Object> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{has_memory:");
        sb.append(!this.LIZIZ.isEmpty());
        sb.append(", ");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        sb2.append("[");
        Iterator<T> it = this.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb2.append("(");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("table:");
            sb3.append((String) entry.getKey());
            sb3.append(" -> ");
            sb2.append(StringBuilderCache.release(sb3));
            C377290Ek0 c377290Ek0 = (C377290Ek0) entry.getValue();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("update:");
            sb4.append(LocalizeUtils.LIZ(c377290Ek0.LIZIZ));
            sb4.append(", ");
            sb2.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("delete:");
            sb5.append(LocalizeUtils.LIZ(c377290Ek0.LIZ));
            sb5.append(", ");
            sb2.append(StringBuilderCache.release(sb5));
            sb2.append("),");
        }
        sb2.append("]}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C377270Ejy(Map<String, C377290Ek0> tableRowMap, List<? extends Object> memoryDataList) {
        Intrinsics.checkNotNullParameter(tableRowMap, "tableRowMap");
        Intrinsics.checkNotNullParameter(memoryDataList, "memoryDataList");
        this.LIZ = tableRowMap;
        this.LIZIZ = memoryDataList;
    }
}
