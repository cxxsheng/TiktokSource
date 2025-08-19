package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;

/* renamed from: X.12I1, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12I1 {
    public static final C12I2 LIZ = new C12I1() { // from class: X.12I2
        @Override // X.C12I1
        public final void i(String str) {
            if (str != null && str.length() != 0) {
                PrintStream printStream = System.out;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DiffFilePatcher");
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(str);
                printStream.println(StringBuilderCache.release(sb));
            }
        }
    };

    void i(String str);
}
