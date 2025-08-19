package X;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0UXX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UXX {
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("v.douyin.com");
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"amemv.com", "douyin.com"});

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        Iterator<T> it = LIZIZ.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
