package X;

import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gYH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174180gYH {
    public static final Map<Integer, C1174770gZE> LIZ = new LinkedHashMap();
    public static final LinkedList<WeakReference<Fragment>> LIZIZ = new LinkedList<>();

    @JvmStatic
    public static final Fragment LIZIZ() {
        LinkedList<WeakReference<Fragment>> linkedList = LIZIZ;
        linkedList.peekLast();
        WeakReference<Fragment> weakReferencePeekLast = linkedList.peekLast();
        if (weakReferencePeekLast != null) {
            return weakReferencePeekLast.get();
        }
        return null;
    }

    @JvmStatic
    public static final C1174770gZE LIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return (C1174770gZE) ((LinkedHashMap) LIZ).get(Integer.valueOf(fragment.hashCode()));
    }
}
