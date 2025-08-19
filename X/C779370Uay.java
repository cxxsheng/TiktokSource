package X;

import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Uay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779370Uay {
    @JvmStatic
    public static final Object LIZ(Object obj) {
        if (obj instanceof Map) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                javaOnlyMap.put(String.valueOf(entry.getKey()), LIZ(entry.getValue()));
            }
            return javaOnlyMap;
        }
        if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(LIZ(it.next()));
            }
            return JavaOnlyArray.from(arrayList);
        }
        return obj;
    }
}
