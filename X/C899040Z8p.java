package X;

import com.ss.android.ugc.aweme.search.settings.SearchLynxRecycledDebug;
import com.ss.android.ugc.aweme.search.settings.SearchLynxRecycledSwitchCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Z8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899040Z8p {
    public static final Map<String, Integer> LIZ;
    public static final ConcurrentHashMap<String, Boolean> LIZIZ;

    static {
        new LinkedHashMap();
        LIZ = new LinkedHashMap();
        LIZIZ = new ConcurrentHashMap<>();
    }

    @JvmStatic
    public static final int LIZIZ(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Map<String, Integer> map = LIZ;
        Integer num = (Integer) ((LinkedHashMap) map).get(identifier);
        if (num != null) {
            map.put(identifier, Integer.valueOf(num.intValue() + 1));
            return 1 + num.intValue();
        }
        map.put(identifier, 1);
        return 1;
    }

    @JvmStatic
    public static final boolean LIZJ(String containerName, String str) {
        Object obj;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        if (((Boolean) SearchLynxRecycledDebug.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (!Intrinsics.areEqual(containerName, "general_search")) {
            return true;
        }
        if (str == null) {
            return false;
        }
        if (((Boolean) SearchLynxRecycledSwitchCache.LIZ.getValue()).booleanValue()) {
            obj = null;
            strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.replaceAfter$default(str, "template.js", "", (String) null, 4, (Object) null), "%2F", "/", false, 4, (Object) null);
            ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZIZ;
            if (concurrentHashMap.containsKey(strReplace$default)) {
                Boolean bool = concurrentHashMap.get(strReplace$default);
                Intrinsics.checkNotNull(bool);
                return bool.booleanValue();
            }
        } else {
            obj = null;
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "%2F", "/", false, 4, (Object) null);
        }
        Iterator<String> it = C015C.LIZIZ.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) String.valueOf(it.next()), false, 2, obj)) {
                LIZIZ.put(strReplace$default, Boolean.FALSE);
                return false;
            }
        }
        LIZIZ.put(strReplace$default, Boolean.TRUE);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LIZ(boolean r10, boolean r11, java.lang.String r12, java.lang.Integer r13, int r14, boolean r15, int r16) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C899040Z8p.LIZ(boolean, boolean, java.lang.String, java.lang.Integer, int, boolean, int):android.os.Bundle");
    }
}
