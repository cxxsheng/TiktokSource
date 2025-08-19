package X;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FIW, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIW {
    public static final C0FIW LIZ = new C0FIW();

    public final Object LIZ(C0FIV c0fiv) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(c0fiv, 10));
        Iterator<C392010FIm> it = c0fiv.iterator();
        while (it.hasNext()) {
            C0FJI c0fji = it.next().LIZ;
            Intrinsics.checkNotNull(c0fji, "null cannot be cast to non-null type androidx.compose.ui.text.intl.AndroidLocale");
            arrayList.add(((C0FJ1) c0fji).LIZ);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void LIZIZ(C0FEE c0fee, C0FIV c0fiv) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(c0fiv, 10));
        Iterator<C392010FIm> it = c0fiv.iterator();
        while (it.hasNext()) {
            C0FJI c0fji = it.next().LIZ;
            Intrinsics.checkNotNull(c0fji, "null cannot be cast to non-null type androidx.compose.ui.text.intl.AndroidLocale");
            arrayList.add(((C0FJ1) c0fji).LIZ);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        c0fee.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
