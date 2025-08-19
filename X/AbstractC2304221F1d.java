package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2304221F1d {
    public abstract C2301771EwW LIZ(String str, HashMap<String, String> map);

    public static void LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detected error: ");
        sb.append(key);
        sb.append(", please contact with fengfan.forfun in lark");
        StringBuilderCache.release(sb);
    }
}
