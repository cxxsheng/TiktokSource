package X;

import android.os.Build;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0FJ0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJ0 {
    public static final InterfaceC392120FIx LIZ;

    static {
        InterfaceC392120FIx interfaceC392120FIx;
        if (Build.VERSION.SDK_INT >= 24) {
            interfaceC392120FIx = new InterfaceC392120FIx() { // from class: X.0FIz
                public LocaleList LIZ;
                public C0FIV LIZIZ;
                public final C02NG LIZJ = new C02NG();

                @Override // X.InterfaceC392120FIx
                public final C0FIV getCurrent() {
                    LocaleList localeList = LocaleList.getDefault();
                    synchronized (this.LIZJ) {
                        C0FIV c0fiv = this.LIZIZ;
                        if (c0fiv != null && localeList == this.LIZ) {
                            return c0fiv;
                        }
                        int size = localeList.size();
                        ArrayList arrayList = new ArrayList(size);
                        for (int i = 0; i < size; i++) {
                            arrayList.add(new C392010FIm(new C0FJ1(localeList.get(i))));
                        }
                        C0FIV c0fiv2 = new C0FIV(arrayList);
                        this.LIZ = localeList;
                        this.LIZIZ = c0fiv2;
                        return c0fiv2;
                    }
                }

                @Override // X.InterfaceC392120FIx
                public final C0FJ1 LIZ(String str) {
                    return new C0FJ1(Locale.forLanguageTag(str));
                }
            };
        } else {
            interfaceC392120FIx = new InterfaceC392120FIx() { // from class: X.0FIy
                @Override // X.InterfaceC392120FIx
                public final C0FIV getCurrent() {
                    return new C0FIV(CollectionsKt__CollectionsJVMKt.listOf(new C392010FIm(new C0FJ1(Locale.getDefault()))));
                }

                @Override // X.InterfaceC392120FIx
                public final C0FJ1 LIZ(String str) {
                    return new C0FJ1(Locale.forLanguageTag(str));
                }
            };
        }
        LIZ = interfaceC392120FIx;
    }
}
