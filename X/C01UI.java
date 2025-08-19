package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01UI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01UI {
    public final Map<String, String> LIZ = new LinkedHashMap();

    public final String LIZ() {
        String strRelease = "";
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append((String) entry.getKey());
            sb.append('=');
            sb.append((String) entry.getValue());
            sb.append('&');
            strRelease = StringBuilderCache.release(sb);
        }
        return StringsKt__StringsKt.removeSuffix(strRelease, (CharSequence) "&");
    }

    public C01UI(String str) {
    }
}
