package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: X.12bG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19828312bG {
    public int LIZ;
    public byte[] LIZIZ;
    public String LIZJ;
    public Map<String, List<String>> LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlResponse{statusCode=");
        sb.append(this.LIZ);
        sb.append(", originalData=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", errorMsg='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", headers=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
