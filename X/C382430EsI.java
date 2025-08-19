package X;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.security.SecureRandom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EsI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382430EsI {
    public static final SecureRandom LIZ = new SecureRandom();

    public static File LIZ(String str) {
        File file;
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        do {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append('-');
            sb.append(LIZ.nextInt(1000000));
            String strLIZIZ = C0HJ8.LIZIZ(StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getMD5String(...)");
            new StringBuilder();
            file = new File(O.C(str, "/", strLIZIZ, ".jpg"));
        } while (file.exists());
        return file;
    }
}
