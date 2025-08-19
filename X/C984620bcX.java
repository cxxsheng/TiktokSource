package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984620bcX {
    public InterfaceC983740bb7 LIZ;
    public InterfaceC982860bZh LIZIZ;
    public InterfaceC983730bb6 LIZJ;
    public InterfaceC982730bZU LIZLLL;
    public InterfaceC983750bb8 LJ;
    public final ConcurrentHashMap<Class<? extends InterfaceC983600bat>, C984940bd3<? extends InterfaceC983600bat>> LJFF = new ConcurrentHashMap<>();

    public final <T extends InterfaceC983600bat> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C984940bd3<? extends InterfaceC983600bat> c984940bd3 = this.LJFF.get(clazz);
        if (c984940bd3 != null) {
            t2 = c984940bd3.LIZ;
        } else {
            t2 = null;
        }
        if (!(t2 instanceof InterfaceC983600bat)) {
            return null;
        }
        return t2;
    }

    public final <T extends InterfaceC983600bat> void LIZJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.LJFF.contains(clazz)) {
            this.LJFF.remove(clazz);
        }
    }

    public final <T extends InterfaceC983600bat> void LIZIZ(Class<T> clazz, T ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LJFF.put(clazz, new C984940bd3<>(ability));
    }
}
