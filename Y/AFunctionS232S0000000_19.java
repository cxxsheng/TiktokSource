package Y;

import X.C1430760nE7;
import X.C2284211EMe;
import X.C786450UmO;
import X.InterfaceC21097617aV;
import com.ss.android.ugc.aweme.live.response.BaseResponse;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AFunctionS232S0000000_19 implements Function {
    public final int $t;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            case 5:
                return apply$5(this, obj);
            case 6:
                return apply$6(this, obj);
            case 7:
                return apply$7(this, obj);
            case 8:
                return apply$8(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS232S0000000_19(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS232S0000000_19 aFunctionS232S0000000_19, Object obj) {
        return Integer.valueOf(((C1430760nE7) obj).statusCode);
    }

    public static final Object apply$4(AFunctionS232S0000000_19 aFunctionS232S0000000_19, Object obj) {
        return Long.valueOf(60 - ((Long) obj).longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object apply$5(AFunctionS232S0000000_19 aFunctionS232S0000000_19, Object obj) {
        return ((C786450UmO) ((BaseResponse) obj).data).LIZ();
    }

    public static final Object apply$6(AFunctionS232S0000000_19 aFunctionS232S0000000_19, Object obj) {
        return Integer.valueOf(obj.hashCode());
    }

    public static final Object apply$7(AFunctionS232S0000000_19 aFunctionS232S0000000_19, Object obj) {
        return Integer.valueOf(obj.hashCode());
    }

    public static final Object apply$8(AFunctionS232S0000000_19 aFunctionS232S0000000_19, Object obj) {
        return Integer.valueOf(((String) obj).hashCode());
    }

    public static final Object apply$2(AFunctionS232S0000000_19 aFunctionS232S0000000_19, Object obj) {
        ArrayList arrayList = new ArrayList();
        for (C2284211EMe c2284211EMe : (List) obj) {
            if (c2284211EMe != null && c2284211EMe.LJIIZILJ()) {
                arrayList.add(c2284211EMe);
            }
        }
        return arrayList;
    }

    public static final Object apply$3(AFunctionS232S0000000_19 aFunctionS232S0000000_19, Object obj) {
        ArrayList arrayList = new ArrayList();
        for (C2284211EMe c2284211EMe : (List) obj) {
            if (c2284211EMe != null && c2284211EMe.LJIIZILJ()) {
                arrayList.add(c2284211EMe);
            }
        }
        return arrayList;
    }

    public static final Object apply$1(AFunctionS232S0000000_19 aFunctionS232S0000000_19, Object keva) {
        InterfaceC21097617aV interfaceC21097617aV;
        Single<Map<String, ?>> all;
        SingleSource map;
        Intrinsics.checkNotNullParameter(keva, "keva");
        if (keva instanceof Unit) {
            Single singleJust = Single.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
            return singleJust;
        }
        if ((keva instanceof InterfaceC21097617aV) && (interfaceC21097617aV = (InterfaceC21097617aV) keva) != null && (all = interfaceC21097617aV.getAll()) != null && (map = all.map(new AFunctionS452S0100000_19((Object) new AObjectS113S0000000_19(0), 1))) != null) {
            return map;
        }
        Single singleJust2 = Single.just(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(singleJust2, "just(t)");
        return singleJust2;
    }
}
