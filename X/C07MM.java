package X;

import com.bytedance.android.live.base.model.longpresspanel.ItemConfig;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07MM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07MM {
    @JvmStatic
    public static final ItemConfig LIZ(ItemIdentity identity, boolean z) {
        List<ItemConfig> listLIZIZ;
        Object next;
        Intrinsics.checkNotNullParameter(identity, "identity");
        if (z) {
            listLIZIZ = C07MK.LIZ();
        } else {
            listLIZIZ = C07MK.LIZIZ();
        }
        Iterator<T> it = listLIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                String identity2 = ((ItemConfig) next).getIdentity();
                String strName = identity.name();
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = strName.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(identity2, lowerCase)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ItemConfig itemConfig = (ItemConfig) next;
        if (itemConfig == null) {
            return new ItemConfig();
        }
        return itemConfig;
    }
}
