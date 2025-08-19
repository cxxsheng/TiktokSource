package Y;

import X.C1043710d9q;
import X.InterfaceC1043720d9r;
import X.InterfaceC1043740d9t;
import io.reactivex.functions.Action;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class AActionS413S0200000_24 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$1(AActionS413S0200000_24 aActionS413S0200000_24) {
        if (((InterfaceC1043720d9r) ((Ref.ObjectRef) aActionS413S0200000_24.l0).element).LIZJ() == 1) {
            Class clazz = (Class) aActionS413S0200000_24.l1;
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            C1043710d9q.LIZIZ.remove(clazz);
        }
    }

    public static final void run$0(AActionS413S0200000_24 aActionS413S0200000_24) {
        if (((InterfaceC1043720d9r) ((Ref.ObjectRef) aActionS413S0200000_24.l0).element).LIZJ() == 1) {
            InterfaceC1043740d9t syncable = (InterfaceC1043740d9t) aActionS413S0200000_24.l1;
            Intrinsics.checkNotNullParameter(syncable, "syncable");
            Class<?> cls = syncable.getClass();
            Map<Class<?>, Map<String, InterfaceC1043720d9r<?>>> map = C1043710d9q.LIZ;
            Map map2 = (Map) ((LinkedHashMap) map).get(cls);
            if (map2 != null) {
                map2.remove(syncable.key());
                if (map2.isEmpty()) {
                    map.remove(cls);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS413S0200000_24(Object obj, Ref.ObjectRef<InterfaceC1043720d9r<Object>> objectRef, InterfaceC1043740d9t<Object> interfaceC1043740d9t) {
        this.$t = interfaceC1043740d9t;
        this.l0 = obj;
        this.l1 = objectRef;
    }
}
