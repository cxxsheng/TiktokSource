package X;

import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08FO, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08FO {
    public static final HashMap<String, WeakReference<View>> LIZ = new HashMap<>();
    public static final HashMap<String, HashSet<String>> LIZIZ = new HashMap<>();

    public static void LIZ(String pageTag) {
        Intrinsics.checkNotNullParameter(pageTag, "pageTag");
        HashSet<String> hashSet = LIZIZ.get(pageTag);
        if (hashSet != null) {
            Iterator<String> it = hashSet.iterator();
            while (it.hasNext()) {
                LIZ.remove(it.next());
            }
        }
        LIZIZ.remove(pageTag);
    }

    public static void LIZIZ(View view, String str, String str2) {
        ViewExtensionsKt.LJIIIZ(view);
        LIZ.put(str, new WeakReference<>(view));
        HashMap<String, HashSet<String>> map = LIZIZ;
        HashSet<String> hashSetHashSetOf = map.get(str2);
        if (hashSetHashSetOf != null) {
            hashSetHashSetOf.add(str);
        } else {
            hashSetHashSetOf = SetsKt__SetsKt.hashSetOf(str);
        }
        map.put(str2, hashSetHashSetOf);
    }
}
