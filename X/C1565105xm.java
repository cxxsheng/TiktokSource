package X;

import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1565105xm {
    @JvmStatic
    public static C06ZT LIZ(GestureDetectLayout gestureDetectLayout) {
        C06VV c06vv;
        List<WeakReference<C06OH>> list;
        if (gestureDetectLayout == null || (c06vv = C06VV.LIZJ) == null || (list = gestureDetectLayout.j) == null || ((ArrayList) list).isEmpty()) {
            return null;
        }
        Iterator it = ((ArrayList) gestureDetectLayout.j).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference != null && reference.get() != null && ((C06OH) reference.get()).getConfig() == c06vv) {
                C06OH c06oh = (C06OH) reference.get();
                if (c06oh == null || !(c06oh instanceof C06ZT)) {
                    return null;
                }
                return (C06ZT) c06oh;
            }
        }
        return null;
    }
}
