package X;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZL3, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZL3 {
    @JvmStatic
    public static C902180ZKr LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<Integer, C902180ZKr> map = C0ZL4.LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(Integer.valueOf(context.hashCode())) == null) {
            map.put(Integer.valueOf(context.hashCode()), new C902180ZKr());
        }
        Object obj = linkedHashMap.get(Integer.valueOf(context.hashCode()));
        Intrinsics.checkNotNull(obj);
        return (C902180ZKr) obj;
    }
}
