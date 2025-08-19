package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.absettings.SearchItemSurplusParamsWeakMapOpt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184410gom {
    public static void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1184430goo.LIZIZ.LIZ.remove(view);
        if (!((Boolean) SearchItemSurplusParamsWeakMapOpt.LIZ.getValue()).booleanValue()) {
            C1184420gon.LIZ.remove(Integer.valueOf(view.hashCode()));
        }
    }

    public static ItemMobParam LIZ(View view) {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        C1184430goo c1184430goo = C1184430goo.LIZIZ;
        Reference reference = (Reference) c1184430goo.LIZ.get(view);
        Object obj2 = null;
        if (reference != null) {
            obj = reference.get();
        } else {
            obj = null;
        }
        int i = 0;
        while (view.getId() != 16908290) {
            if (i <= 30) {
                Reference reference2 = (Reference) c1184430goo.LIZ.get(view);
                if (reference2 != null) {
                    obj = reference2.get();
                    if (obj == null) {
                        break;
                        break;
                    }
                    break;
                }
                obj = null;
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
                i++;
            } else {
                break;
            }
        }
        obj2 = obj;
        ItemMobParam itemMobParam = (ItemMobParam) obj2;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    public static void LIZIZ(View view, ItemMobParam param) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(param, "param");
        C1184430goo.LIZIZ.LIZ.put(view, new WeakReference(param));
        if (!((Boolean) SearchItemSurplusParamsWeakMapOpt.LIZ.getValue()).booleanValue()) {
            C1184420gon.LIZ.put(Integer.valueOf(view.hashCode()), param);
        }
    }
}
