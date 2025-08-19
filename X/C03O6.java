package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03O6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03O6 extends C03O3 {
    public final String LIZ;
    public final boolean LIZIZ;

    @Override // X.C03O3
    public final String LIZ(Map<String, String> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.LIZIZ) {
            if (param.containsKey(this.LIZ)) {
                CharSequence charSequence = (CharSequence) ((LinkedHashMap) param).get(this.LIZ);
                if (charSequence != null && charSequence.length() != 0) {
                    return "";
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key ");
            sb.append(this.LIZ);
            sb.append(" is missing");
            return StringBuilderCache.release(sb);
        }
        if (param.containsKey(this.LIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key ");
            sb2.append(this.LIZ);
            sb2.append(" should not exist");
            return StringBuilderCache.release(sb2);
        }
        return "";
    }

    public C03O6(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = z;
    }
}
