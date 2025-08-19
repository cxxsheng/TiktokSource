package X;

import android.content.Context;
import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622880OOl {
    public static InterfaceC622950OOs LIZ(InterfaceC622900OOn interfaceC622900OOn, Context context, LruCache<String, InterfaceC622950OOs> lruCache) {
        InterfaceC622950OOs interfaceC622950OOsLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (lruCache == null || (interfaceC622950OOsLIZJ = lruCache.get(interfaceC622900OOn.getType())) == null) {
            interfaceC622950OOsLIZJ = interfaceC622900OOn.LIZJ(context);
            if (lruCache != null) {
                lruCache.put(interfaceC622950OOsLIZJ.getType(), interfaceC622950OOsLIZJ);
            }
        }
        return interfaceC622950OOsLIZJ;
    }
}
