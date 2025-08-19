package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.14C9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14C9 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file");
        sb.append(": ");
        sb.append(this.LIZIZ);
        sb.append("  exists?");
        sb.append(this.LIZ);
        sb.append(" size: ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C14C9(String str) {
        this.LIZIZ = str;
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                this.LIZ = true;
                this.LIZJ = file.length();
                return;
            }
        }
        this.LIZ = false;
        this.LIZJ = 0L;
    }
}
