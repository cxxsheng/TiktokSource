package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.runtime.VESafelyLibsLoader;
import java.util.List;

/* renamed from: X.0HPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C444730HPg {
    public final boolean LIZ(List<String> list) {
        System.currentTimeMillis();
        for (String str : list) {
            System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Start loadLibrary ");
            sb.append(str);
            C1765550vw6.LIZ(3, StringBuilderCache.release(sb));
            if (!VESafelyLibsLoader.loadLibrary(str, null)) {
                return false;
            }
            System.currentTimeMillis();
        }
        return true;
    }
}
