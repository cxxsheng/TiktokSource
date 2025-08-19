package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0jLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1281830jLu {
    public final File LIZ;

    public C1281830jLu() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("proc/self/task/");
        sb.append(C1281840jLv.LIZLLL);
        sb.append("/stat");
        this.LIZ = new File(StringBuilderCache.release(sb));
    }
}
