package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0343, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0343 {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        new AnonymousClass0343();
        LIZ = new ArrayList();
        LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("groot");
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (((ArrayList) LIZ).contains(str)) {
            return true;
        }
        Iterator<T> it = LIZIZ.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, (String) it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }
}
