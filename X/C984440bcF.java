package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984440bcF {
    public static final boolean LIZIZ(Aweme aweme, List<? extends InterfaceC779410Ub2> conditions) {
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        if (aweme == null) {
            return false;
        }
        Iterator<T> it = conditions.iterator();
        while (it.hasNext()) {
            if (((InterfaceC779410Ub2) it.next()).LIZ(aweme)) {
                return true;
            }
        }
        return false;
    }

    public static final void LIZ(NearbyC2CardData nearbyC2CardData, List<? extends InterfaceC984500bcL> conditions, Function1<? super RemoveType, Unit> function) {
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        Intrinsics.checkNotNullParameter(function, "function");
        if (nearbyC2CardData == null) {
            return;
        }
        Iterator<T> it = conditions.iterator();
        while (it.hasNext()) {
            RemoveType removeTypeLIZ = ((InterfaceC984500bcL) it.next()).LIZ(nearbyC2CardData);
            if (removeTypeLIZ != RemoveType.NOT_REMOVE) {
                function.invoke(removeTypeLIZ);
                return;
            }
        }
    }
}
