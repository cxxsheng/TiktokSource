package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("search_fullscreen_card_list")
/* renamed from: X.017r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3248017r {
    public static final Set<String> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Set] */
    static {
        HashSet hashSet = new HashSet();
        ?? r0 = (Set) SettingsManager.getInstance().getValueSafely("search_fullscreen_card_list", HashSet.class, hashSet);
        if (r0 != 0) {
            hashSet = r0;
        }
        LIZ = hashSet;
    }

    public static boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "fullscreen_mode=1", false, 2, (Object) null)) {
            return true;
        }
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
