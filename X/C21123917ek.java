package X;

import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21123917ek implements InterfaceC21133317gG {
    public final Set<InterfaceC21124217en> LIZ = new LinkedHashSet();
    public final ConcurrentHashMap<String, InterfaceC21124217en> LIZIZ = new ConcurrentHashMap<>();
    public final PublishSubject<Pair<String, InterfaceC21124217en>> LIZJ;

    public C21123917ek() {
        PublishSubject<Pair<String, InterfaceC21124217en>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.LIZJ = publishSubjectCreate;
    }

    @Override // X.InterfaceC21133317gG
    public final InterfaceC21124217en LIZIZ(String interfaceId) {
        InterfaceC21124217en next;
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        InterfaceC21124217en interfaceC21124217en = this.LIZIZ.get(interfaceId);
        if (interfaceC21124217en != null) {
            return interfaceC21124217en;
        }
        Iterator<InterfaceC21124217en> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ(interfaceId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // X.InterfaceC21133317gG
    public final void LIZ(String interfaceId, InterfaceC21124217en driver) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(driver, "driver");
        if (this.LIZ.contains(driver)) {
            this.LIZIZ.put(interfaceId, driver);
            this.LIZJ.onNext(TuplesKt.to(interfaceId, driver));
        }
    }
}
