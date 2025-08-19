package X;

import com.lynx.animax.base.bridge.JavaOnlyMap;
import com.lynx.animax.base.bridge.ReadableMap;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;

/* renamed from: X.0pVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518550pVi {
    public final String LIZ;
    public final ReadableMap LIZIZ;
    public final ReadableMap LIZJ;

    public final String toString() {
        StringBuilder sb = new StringBuilder("PerfMetrics{");
        for (Map.Entry<String, Object> entry : this.LIZIZ.asHashMap().entrySet()) {
            if (entry.getValue() != null) {
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        for (Map.Entry<String, Object> entry2 : this.LIZJ.asHashMap().entrySet()) {
            if (entry2.getValue() != null) {
                sb.append(entry2.getKey());
                sb.append("=");
                sb.append(entry2.getValue());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public C1518550pVi(ReadableMap readableMap, ReadableMap readableMap2, String str) {
        this.LIZ = str;
        this.LIZIZ = readableMap == null ? new JavaOnlyMap() : readableMap;
        this.LIZJ = readableMap2 == null ? new JavaOnlyMap() : readableMap2;
    }
}
