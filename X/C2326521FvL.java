package X;

import com.bytedance.keva.Keva;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326521FvL {
    public static C2326511FvK LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        HashMap<Keva, C2326511FvK> map = C2326511FvK.LJI;
        C2326511FvK c2326511FvK = map.get(keva);
        if (c2326511FvK != null) {
            return c2326511FvK;
        }
        if (keva.getLong("commerce_key_snow_flake", 0L) <= 0) {
            synchronized (C2326511FvK.LJFF) {
                if (keva.getLong("commerce_key_snow_flake", 0L) <= 0) {
                    keva.storeLong("commerce_key_snow_flake", System.currentTimeMillis());
                }
            }
        }
        C2326511FvK c2326511FvK2 = new C2326511FvK(keva);
        map.put(keva, c2326511FvK2);
        return c2326511FvK2;
    }
}
