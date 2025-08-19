package X;

import Y.AFunctionS439S0100000_3;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07P9, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07P9 implements C07PH, C07VH {
    public final IPaidScope a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07PH
    public final Observable<Pair<PaidSceneEnum, PaidSceneState>> Pc() {
        Map<PaidSceneEnum, InterfaceC1910407Tn> mapOg = C07NN.LIZIZ(this.a).Og();
        ArrayList arrayList = new ArrayList(mapOg.size());
        for (Map.Entry<PaidSceneEnum, InterfaceC1910407Tn> entry : mapOg.entrySet()) {
            arrayList.add(entry.getValue().RL0().al1().onValueChanged().map(new AFunctionS439S0100000_3(entry, 40)));
        }
        Observable<Pair<PaidSceneEnum, PaidSceneState>> observableMerge = Observable.merge(arrayList);
        Intrinsics.checkNotNullExpressionValue(observableMerge, "merge(...)");
        return observableMerge;
    }

    public C07P9(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    @Override // X.C07PH
    public final void Tb(boolean z) {
        Map<PaidSceneEnum, InterfaceC1910407Tn> mapOg = C07NN.LIZIZ(this.a).Og();
        ArrayList arrayList = new ArrayList(mapOg.size());
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = mapOg.entrySet().iterator();
        while (it.hasNext()) {
            C07U5 c07u5RL0 = it.next().getValue().RL0();
            ((InterfaceC1162304Zu) c07u5RL0.w.LIZ(c07u5RL0, C07U5.y[17])).setValue(Boolean.valueOf(z));
            arrayList.add(Unit.INSTANCE);
        }
    }
}
