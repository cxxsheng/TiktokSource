package X;

import android.graphics.Typeface;
import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.evil.cache.CacheController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870600yfX {
    public static Typeface LIZ(int i, Function0 orPut) {
        Intrinsics.checkNotNullParameter(orPut, "orPut");
        RenamedLruCache<Integer, Typeface> renamedLruCache = CacheController.LJ;
        Typeface typeface = renamedLruCache.get(Integer.valueOf(i));
        if (typeface == null) {
            Typeface typeface2 = (Typeface) orPut.invoke();
            renamedLruCache.put(Integer.valueOf(i), typeface2);
            return typeface2;
        }
        return typeface;
    }
}
