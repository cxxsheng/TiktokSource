package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.keva.PzKevaManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.01aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C403001aj {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str, String str2, String str3) {
        boolean z;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append('_');
        sb2.append(str2);
        sb2.append('_');
        sb2.append(str3);
        return StringBuilderCache.release(sb2);
    }

    public static List LIZ(String componentId, String domain, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(domain, "domain");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(componentId);
            sb.append('_');
            sb.append(domain);
            String strRelease = StringBuilderCache.release(sb);
            ArrayList arrayList = new ArrayList();
            Map<String, ?> all = PzKevaManager.LIZ().getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                if (StringsKt__StringsJVMKt.startsWith$default(key, strRelease, false, 2, null)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if ((value instanceof String) && value != null) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }
        String string = PzKevaManager.LIZ().getString(LIZIZ(componentId, domain, str), null);
        if (string == null) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(string);
    }

    public static void LIZJ(String componentId, String domain, String uid, String str) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(uid, "uid");
        PzKevaManager.LIZ().storeString(LIZIZ(componentId, domain, uid), str);
    }
}
