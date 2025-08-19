package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0AqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279260AqH {
    public final String LIZ;
    public final Map<String, String> LIZIZ;

    static {
        new Object() { // from class: X.0AqJ
        };
    }

    public final String LIZ() {
        if (this.LIZ.length() == 0) {
            return this.LIZ;
        }
        String strReplace$default = this.LIZ;
        for (Map.Entry<String, String> entry : this.LIZIZ.entrySet()) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, entry.getKey(), entry.getValue(), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    public C279260AqH(String rawSchema, C279270AqI replaceArgument) {
        String string;
        Intrinsics.checkNotNullParameter(rawSchema, "rawSchema");
        Intrinsics.checkNotNullParameter(replaceArgument, "replaceArgument");
        this.LIZ = rawSchema;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("{indexPlaceholder}", String.valueOf(replaceArgument.LIZ)));
        Map<String, Object> map = replaceArgument.LIZIZ;
        if (map != null && (!map.isEmpty())) {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (obj != null && (string = obj.toString()) != null && string.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('{');
                    sb.append(str);
                    sb.append("Placeholder}");
                    String strRelease = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNull(string);
                    mapMutableMapOf.put(strRelease, string);
                }
            }
        }
        this.LIZIZ = mapMutableMapOf;
    }
}
