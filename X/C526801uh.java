package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.01uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C526801uh extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Map<String, Set<String>> a = new LinkedHashMap();
    public final Map<String, Set<String>> b = new LinkedHashMap();

    public static String Yk1(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
