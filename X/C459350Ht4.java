package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* renamed from: X.0Ht4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459350Ht4 {
    public static final void LIZ(C459340Ht3 c459340Ht3, int i) throws IOException {
        int iLIZ = c459340Ht3.LIZ();
        if (iLIZ == i) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected chunk of type 0x");
        sb.append(Integer.toHexString(i));
        sb.append(", read 0x");
        sb.append(Integer.toHexString(iLIZ));
        sb.append(".");
        throw new IOException(StringBuilderCache.release(sb));
    }
}
