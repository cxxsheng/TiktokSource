package X;

import com.bytedance.locallife.poi.poidetail.container.ability.common.CommonPoiDetailUIProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ze9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908180ze9 {
    public static final Map<String, Class<? extends InterfaceC1913920znP>> LIZ = new LinkedHashMap();

    public static InterfaceC1913920znP LIZ(String str) {
        Class cls = (Class) ((LinkedHashMap) LIZ).get(str);
        if (cls != null) {
            Object objNewInstance = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n            providerCl…).newInstance()\n        }");
            return (InterfaceC1913920znP) objNewInstance;
        }
        return new InterfaceC1913920znP() { // from class: X.0znQ
            public final C1907340zcn LIZ = new C1907340zcn();
            public final C16PW LIZIZ = new C16PW();

            @Override // X.InterfaceC1913920znP
            public final C1907340zcn LIZIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1913920znP
            public final C16PW LJI() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1913920znP
            public final C1913890znM LIZ() {
                return new C1913890znM();
            }

            @Override // X.InterfaceC1913920znP
            public final CommonPoiDetailUIProvider LIZJ() {
                return new CommonPoiDetailUIProvider();
            }

            @Override // X.InterfaceC1913920znP
            public final C412040Fyx LIZLLL() {
                return new C412040Fyx();
            }

            @Override // X.InterfaceC1913920znP
            public final C1913970znU LJ() {
                return new C1913970znU();
            }

            @Override // X.InterfaceC1913920znP
            public final C1908440zeZ LJFF() {
                return new C1908440zeZ();
            }
        };
    }
}
