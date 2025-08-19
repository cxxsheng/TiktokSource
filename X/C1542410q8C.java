package X;

import com.bytedance.android.sif.Sif;
import com.bytedance.android.sif.initializer.SifBuilder;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0q8C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542410q8C {
    @JvmStatic
    public static InterfaceC1553110qPS LIZIZ(SifLoaderBuilder sifLoaderBuilder) {
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        Sif value = Sif.LIZIZ.getValue();
        value.getClass();
        InterfaceC1542420q8D interfaceC1542420q8D = value.LIZ;
        if (interfaceC1542420q8D != null) {
            return interfaceC1542420q8D.load(sifLoaderBuilder);
        }
        return null;
    }

    @JvmStatic
    public static void LIZ(SifBuilder sifBuilder) {
        Intrinsics.checkNotNullParameter(sifBuilder, "sifBuilder");
        Sif value = Sif.LIZIZ.getValue();
        value.getClass();
        C1542390q8A.LIZ.getClass();
        C1542400q8B c1542400q8B = C1542390q8A.LIZLLL;
        KProperty<Object> property = C1542390q8A.LIZIZ[0];
        c1542400q8B.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (c1542400q8B) {
            c1542400q8B.a = sifBuilder;
            c1542400q8B.b = true;
        }
        InterfaceC1542420q8D interfaceC1542420q8D = value.LIZ;
        if (interfaceC1542420q8D != null) {
            interfaceC1542420q8D.init(sifBuilder);
        }
    }
}
