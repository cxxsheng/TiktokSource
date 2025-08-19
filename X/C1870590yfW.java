package X;

import android.graphics.Typeface;
import androidx.collection.RenamedLruCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870590yfW {
    public static Typeface LIZ(int i, Function0 orPut) {
        Intrinsics.checkNotNullParameter(orPut, "orPut");
        RenamedLruCache<Integer, Typeface> renamedLruCache = C1869840yeJ.LJI;
        Typeface typeface = renamedLruCache.get(Integer.valueOf(i));
        if (typeface == null) {
            Typeface typeface2 = (Typeface) orPut.invoke();
            renamedLruCache.put(Integer.valueOf(i), typeface2);
            return typeface2;
        }
        return typeface;
    }
}
