package Y;

import X.AbstractC284170AyC;
import X.C21040717Fi;
import X.C21040817Fj;
import X.C21097217aR;
import X.C21223317um;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* loaded from: classes39.dex */
public class AObjectS279S0000000_43 implements Function2 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS279S0000000_43(int i) {
        this.$t = i;
    }

    public static final Object invoke$2(AObjectS279S0000000_43 aObjectS279S0000000_43, Object obj, Object newValue) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return newValue;
    }

    public static final Object invoke$3(AObjectS279S0000000_43 aObjectS279S0000000_43, Object obj, Object obj2) {
        List list = (List) obj;
        Sequence next = (Sequence) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(next, "next");
        CollectionsKt__MutableCollectionsKt.addAll(list, next);
        return list;
    }

    public static final Object invoke$0(AObjectS279S0000000_43 aObjectS279S0000000_43, Object obj, Object obj2) {
        Object next;
        String strLIZ;
        C21040717Fi entrance = (C21040717Fi) obj;
        AbstractC284170AyC routerKey = (AbstractC284170AyC) obj2;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(routerKey, "routerKey");
        Iterator<T> it = entrance.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C21040817Fj) next).LIZIZ() == routerKey.LIZJ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C21040817Fj c21040817Fj = (C21040817Fj) next;
        if (c21040817Fj == null || (strLIZ = c21040817Fj.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    public static final Object invoke$1(AObjectS279S0000000_43 aObjectS279S0000000_43, Object obj, Object obj2) {
        String pbVersion = (String) obj;
        String jsonVersion = (String) obj2;
        Intrinsics.checkNotNullParameter(pbVersion, "pbVersion");
        Intrinsics.checkNotNullParameter(jsonVersion, "jsonVersion");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current version pb=");
        sb.append(pbVersion);
        sb.append(", json=");
        sb.append(jsonVersion);
        C21223317um.LJ("DressKevaUtils", StringBuilderCache.release(sb), null);
        if (pbVersion.length() > 0) {
            C21097217aR.LIZJ = pbVersion;
            return C21097217aR.LIZ;
        }
        if (jsonVersion.length() > 0) {
            C21097217aR.LIZJ = jsonVersion;
            return C21097217aR.LIZIZ;
        }
        return Unit.INSTANCE;
    }
}
