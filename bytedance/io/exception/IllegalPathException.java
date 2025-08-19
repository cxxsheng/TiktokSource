package bytedance.io.exception;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* loaded from: classes3.dex */
public class IllegalPathException extends IOException {
    public IllegalPathException() {
    }

    public IllegalPathException(String str) {
        super(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalPathException(String str, String str2) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        if (str2 == null) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" (");
            sb2.append(str2);
            sb2.append(")");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        super(StringBuilderCache.release(sb));
    }
}
