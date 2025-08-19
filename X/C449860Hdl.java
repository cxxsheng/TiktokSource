package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.android.statistics.supporter.model.DataType;

/* renamed from: X.0Hdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449860Hdl {
    public static String LIZ(String str, DataType dataType) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(dataType.name());
        sb.append("_");
        sb.append(jCurrentTimeMillis);
        return StringBuilderCache.release(sb);
    }
}
