package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0eef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101260eef {
    public final String LIZ;

    public final String LIZ() {
        File file = new File(this.LIZ, "audio");
        if (!file.exists() && !file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mkdirs failed, workspace path: ");
            sb.append(this.LIZ);
            C1765120vvP.LIZJ("VEResManager", StringBuilderCache.release(sb));
            return "";
        }
        return file.getAbsolutePath();
    }

    public C1101260eef(String str) {
        this.LIZ = str;
    }

    public static String LIZIZ(String str, String str2) {
        File file = new File(str, str2);
        if (!file.exists() && !file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mkdirs failed, workspace path: ");
            sb.append(str);
            C1765120vvP.LIZJ("VEResManager", StringBuilderCache.release(sb));
            return "";
        }
        return file.getAbsolutePath();
    }
}
