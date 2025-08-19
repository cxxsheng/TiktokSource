package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import java.io.File;

/* renamed from: X.0HLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443720HLj {
    public String LIZ;

    public C443720HLj() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ToolUtils.getFilesDirPath(C2317371Fga.LIZ));
        sb.append("/xg_publish/");
        this.LIZ = StringBuilderCache.release(sb);
        File file = new File(this.LIZ);
        String str = C0HLA.LIZIZ;
        if (!file.exists()) {
            try {
                file.mkdirs();
            } catch (Throwable unused) {
            }
        }
    }
}
