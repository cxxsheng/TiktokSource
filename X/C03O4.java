package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.03O4, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03O4 extends C03O3 {
    public final String LIZ;
    public final Set<String> LIZIZ;

    @Override // X.C03O3
    public final String LIZ(Map<String, String> param) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.containsKey(this.LIZ)) {
            String str = (String) ((LinkedHashMap) param).get(this.LIZ);
            if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty()) {
                Set setSubtract = CollectionsKt___CollectionsKt.subtract(listSplit$default, this.LIZIZ);
                if (setSubtract.isEmpty()) {
                    return "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key ");
                sb.append(this.LIZ);
                sb.append(" has wrong value(s): ");
                sb.append(setSubtract);
                return StringBuilderCache.release(sb);
            }
            if (this.LIZIZ.contains("null")) {
                return "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key ");
            sb2.append(this.LIZ);
            sb2.append(" has wrong value: null");
            return StringBuilderCache.release(sb2);
        }
        if (this.LIZIZ.contains("null")) {
            return "";
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key ");
        sb3.append(this.LIZ);
        sb3.append(" has wrong value: null");
        return StringBuilderCache.release(sb3);
    }

    public C03O4(String key, Set<String> enumValues) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(enumValues, "enumValues");
        this.LIZ = key;
        this.LIZIZ = enumValues;
    }
}
