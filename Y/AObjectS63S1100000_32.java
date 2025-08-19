package Y;

import X.C1642800sk7;
import X.C1642810sk8;
import X.C1649380suj;
import X.C17RU;
import X.C17ZX;
import X.C21198317qk;
import X.InterfaceC1628180sMX;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class AObjectS63S1100000_32 implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS63S1100000_32 aObjectS63S1100000_32, Object obj) throws JSONException {
        C1642800sk7.LIZ(aObjectS63S1100000_32.s0, (C1642810sk8) aObjectS63S1100000_32.l1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS63S1100000_32 aObjectS63S1100000_32, Object obj) {
        String str = aObjectS63S1100000_32.s0;
        OnMessageListener onMessageListener = (OnMessageListener) aObjectS63S1100000_32.l1;
        InterfaceC1628180sMX it = (InterfaceC1628180sMX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener(str, onMessageListener);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS63S1100000_32 aObjectS63S1100000_32, Object obj) {
        String str = aObjectS63S1100000_32.s0;
        OnMessageListener onMessageListener = (OnMessageListener) aObjectS63S1100000_32.l1;
        InterfaceC1628180sMX it = (InterfaceC1628180sMX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.removeMessageListener(str, onMessageListener);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS63S1100000_32 aObjectS63S1100000_32, Object obj) {
        String str = aObjectS63S1100000_32.s0;
        OnMessageListener onMessageListener = (OnMessageListener) aObjectS63S1100000_32.l1;
        InterfaceC1628180sMX it = (InterfaceC1628180sMX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.removeMessageListener(str, onMessageListener);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS63S1100000_32 aObjectS63S1100000_32, Object obj) {
        HashMap map = (HashMap) aObjectS63S1100000_32.l1;
        String str = aObjectS63S1100000_32.s0;
        C21198317qk.LIZIZ((String) map.get(str), 0);
        map.put(str, "");
        KProperty<Object>[] kPropertyArr = C1649380suj.LIZ;
        C1649380suj.LIZIZ.setValue(null, C1649380suj.LIZ[0], map);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$5(AObjectS63S1100000_32 aObjectS63S1100000_32, Object obj) {
        C17ZX c17zx = (C17ZX) aObjectS63S1100000_32.l1;
        String str = aObjectS63S1100000_32.s0;
        C17RU sharer = (C17RU) obj;
        Intrinsics.checkNotNullParameter(sharer, "sharer");
        Observable observableCreate = (Observable) ((LinkedHashMap) c17zx.b).get(str);
        if (observableCreate == null) {
            observableCreate = BehaviorSubject.create();
            c17zx.b.put(str, observableCreate);
        }
        final AObjectS125S0000000_32 aObjectS125S0000000_32 = new AObjectS125S0000000_32(12);
        Observable map = observableCreate.filter(new Predicate() { // from class: X.0rYn
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object p0) {
                Function1 function1 = aObjectS125S0000000_32;
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((Boolean) function1.invoke(p0)).booleanValue();
            }
        }).map(new AFunctionS464S0100000_32((Object) new AObjectS102S0000000_3(7), 63));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map.doOnDispose(new AActionS73S1200000_32(sharer, c17zx, str, 3));
    }

    public AObjectS63S1100000_32(String str, Object obj, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
