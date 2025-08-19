package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingService;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;

/* renamed from: X.13UC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13UC<T> implements Lazy<T> {
    public static final Object g = new Object();
    public final String a;
    public final T b;
    public final Type c;
    public final boolean d;
    public final boolean e;
    public Object f;

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return true;
    }

    @Override // kotlin.Lazy
    public final T getValue() {
        if (this.f == g) {
            this.f = LIZ();
        }
        return (T) this.f;
    }

    public final T LIZ() {
        if (!C13R0.LIZ) {
            String str = this.a;
            InterfaceC1777920wG3 interfaceC1777920wG3 = new InterfaceC1777920wG3() { // from class: X.13UE
                @Override // X.InterfaceC1777920wG3
                public final Object get() {
                    this.LIZ.getClass();
                    Map<String, InterfaceC1777920wG3> map = C1760630voA.LIZ;
                    return null;
                }
            };
            InterfaceC1777920wG3 interfaceC1777920wG32 = new InterfaceC1777920wG3() { // from class: X.13UD
                @Override // X.InterfaceC1777920wG3
                public final Object get() {
                    C13UC c13uc = this.LIZ;
                    c13uc.getClass();
                    return PlayerSettingService.getInstance().get(c13uc.a, c13uc.c, c13uc.b, c13uc.d, c13uc.e);
                }
            };
            ((ConcurrentHashMap) C1760630voA.LIZ).put(str, interfaceC1777920wG3);
            ((ConcurrentHashMap) C1760630voA.LIZIZ).put(str, interfaceC1777920wG32);
        }
        if (PlayerSettingService.getInstance() != null) {
            T t2 = (T) PlayerSettingService.getInstance().get(this.a, this.c, this.b, this.d, this.e);
            PlayerSettingService.isDebug();
            return t2;
        }
        if (!PlayerSettingService.isDebug()) {
            return this.b;
        }
        throw new RuntimeException("Call getValue before PlayerSettingService init");
    }

    public C13UC(String str, T t2, boolean z) {
        Class<?> cls = t2.getClass();
        this.f = g;
        this.a = str;
        this.b = t2;
        this.c = cls;
        this.d = true;
        this.e = z;
    }
}
