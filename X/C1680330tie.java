package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680330tie {
    public static String LIZ(String matchMod, Map requestParams, Set matchRule) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(matchMod, "matchMod");
        Intrinsics.checkNotNullParameter(matchRule, "matchRule");
        StringBuilder sb = new StringBuilder();
        if (Intrinsics.areEqual(matchMod, "EXCLUDE_MATCHES")) {
            TreeMap treeMap = (TreeMap) requestParams;
            for (String str : treeMap.keySet()) {
                if (!matchRule.contains(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append('=');
                    sb2.append(treeMap.get(str));
                    sb.append(StringBuilderCache.release(sb2));
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (Intrinsics.areEqual(matchMod, "PARTIAL_MATCHES")) {
            TreeMap treeMap2 = (TreeMap) requestParams;
            for (String str2 : treeMap2.keySet()) {
                if (matchRule.contains(str2)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str2);
                    sb3.append('=');
                    sb3.append(treeMap2.get(str2));
                    sb.append(StringBuilderCache.release(sb3));
                }
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        return requestParams.toString();
    }
}
