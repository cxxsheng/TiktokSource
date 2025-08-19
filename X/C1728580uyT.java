package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728580uyT {
    public static final Map<String, C1730550v1e> LIZ;

    static {
        Map<String, C1730550v1e> mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        LIZ = mapSynchronizedMap;
    }

    public static void LIZ(Intent intent, String str) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (str == null) {
            return;
        }
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3}).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1730550v1e c1730550v1e = new C1730550v1e(str, iIntValue);
            LIZ.put(string, c1730550v1e);
            c1730550v1e.LJFF = true;
            c1730550v1e.LIZIZ.LJIIIIZZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local_media_preload_id_");
            sb.append(iIntValue);
            intent.putExtra(StringBuilderCache.release(sb), string);
        }
    }
}
