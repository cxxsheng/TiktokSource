package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C602402Gl {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    public final String LIZ(String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        if (this.LIZ.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(topic);
            sb.append("=[]");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(topic);
        sb3.append("=[");
        sb2.append(StringBuilderCache.release(sb3));
        Set<Map.Entry<String, String>> setEntrySet = this.LIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        int i = 0;
        for (Object obj : setEntrySet) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            if (i > 0) {
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append((String) entry.getKey());
            sb4.append('=');
            sb4.append((String) entry.getValue());
            sb2.append(StringBuilderCache.release(sb4));
            i = i2;
        }
        sb2.append("]");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }
}
