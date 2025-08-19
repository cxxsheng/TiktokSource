package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1A17, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A17 {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"18", "08"});
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"01", "03", "1901", "1905", "0501", "0502", "0503", "0505", "0520", "0521", "0701", "0201", "0402", "0403", "1701"});

    @JvmStatic
    public static final String LIZ(String str) {
        if (str == null) {
            return "";
        }
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, (String) it.next(), false, 2, null)) {
                return ProfileManager.VERSION;
            }
        }
        Iterator<T> it2 = LIZIZ.iterator();
        while (it2.hasNext()) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, (String) it2.next(), false, 2, null)) {
                return "2";
            }
        }
        return "0";
    }
}
