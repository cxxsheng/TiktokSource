package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.incentive.balance.UpdateReason;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Completable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17no, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21180117no implements C07VH, InterfaceC21181217nz {
    public final HashMap<AbstractC21185717oi, InterfaceC21180817nv> a = new HashMap<>();

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        if (C21178417nX.LIZIZ) {
            C21189417pJ c21189417pJ = C21189417pJ.LIZ;
            UpdateReason reason = UpdateReason.EnterRoom;
            C21075617St ttl = C21075517Ss.LIZ(((Number) C0Q67.LIZIZ.getValue(null, C0Q67.LIZ[0])).longValue());
            Intrinsics.checkNotNullParameter(c21189417pJ, "<this>");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(ttl, "ttl");
            LIZ(new C21180317nq(ttl, new AObjectS332S0100000_43(reason, 211)));
            return;
        }
        if (C21178417nX.LIZJ) {
            LIZ(new AbstractC21180217np() { // from class: X.17nt
                public final C21188717pC LIZIZ = C21188717pC.LIZ;

                @Override // X.InterfaceC21180817nv
                public final AbstractC21185717oi LIZIZ() {
                    return this.LIZIZ;
                }

                @Override // X.AbstractC21180217np
                public final Long LJ(C17O8 incomeInfo) {
                    Intrinsics.checkNotNullParameter(incomeInfo, "incomeInfo");
                    C21174217mr c21174217mrLIZIZ = C21179717nk.LIZIZ(incomeInfo);
                    if (c21174217mrLIZIZ != null) {
                        return C21179717nk.LIZ(c21174217mrLIZIZ);
                    }
                    return null;
                }
            });
            LIZ(new AbstractC21180217np() { // from class: X.17nu
                public final C21189017pF LIZIZ = C21189017pF.LIZ;

                @Override // X.InterfaceC21180817nv
                public final AbstractC21185717oi LIZIZ() {
                    return this.LIZIZ;
                }

                @Override // X.AbstractC21180217np
                public final Long LJ(C17O8 incomeInfo) {
                    Intrinsics.checkNotNullParameter(incomeInfo, "incomeInfo");
                    C21174217mr c21174217mrLIZIZ = C21179717nk.LIZIZ(incomeInfo);
                    if (c21174217mrLIZIZ != null) {
                        return C21179717nk.LIZJ(c21174217mrLIZIZ);
                    }
                    return null;
                }
            });
            LIZ(new AbstractC21180217np() { // from class: X.17nm
                public final C21188817pD LIZIZ = C21188817pD.LIZ;

                @Override // X.InterfaceC21180817nv
                public final AbstractC21185717oi LIZIZ() {
                    return this.LIZIZ;
                }

                @Override // X.AbstractC21180217np
                public final Long LJ(C17O8 incomeInfo) {
                    long jLongValue;
                    long equivalentCashValue;
                    Intrinsics.checkNotNullParameter(incomeInfo, "incomeInfo");
                    C21174217mr c21174217mrLIZIZ = C21179717nk.LIZIZ(incomeInfo);
                    if (c21174217mrLIZIZ != null) {
                        long jLongValue2 = 0;
                        if (c21174217mrLIZIZ.LIZ.getEquivalentCashValue() >= 0) {
                            equivalentCashValue = c21174217mrLIZIZ.LIZ.getEquivalentCashValue();
                        } else {
                            Long lLIZ = C21179717nk.LIZ(c21174217mrLIZIZ);
                            if (lLIZ != null) {
                                jLongValue = lLIZ.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            long j = jLongValue + 0;
                            Long lLIZJ = C21179717nk.LIZJ(c21174217mrLIZIZ);
                            if (lLIZJ != null) {
                                jLongValue2 = lLIZJ.longValue();
                            }
                            equivalentCashValue = j + jLongValue2;
                        }
                        return Long.valueOf(equivalentCashValue);
                    }
                    return null;
                }
            });
            return;
        }
        LIZ(new AbstractC21180217np() { // from class: X.17nn
            public final C21189117pG LIZIZ = C21189117pG.LIZ;

            @Override // X.InterfaceC21180817nv
            public final AbstractC21185717oi LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC21180217np
            public final Long LJ(C17O8 incomeInfo) {
                Intrinsics.checkNotNullParameter(incomeInfo, "incomeInfo");
                Integer numValueOf = Integer.valueOf(incomeInfo.LIZ().getExchangeBalance());
                if (numValueOf.intValue() < 0 && 0 == 0) {
                    return null;
                }
                return Long.valueOf(numValueOf.intValue());
            }
        });
    }

    @Override // X.InterfaceC21181217nz
    public final Long LIZIZ(AbstractC21185717oi currencyType) {
        Intrinsics.checkNotNullParameter(currencyType, "currencyType");
        InterfaceC21180817nv interfaceC21180817nv = this.a.get(currencyType);
        if (interfaceC21180817nv != null) {
            return interfaceC21180817nv.LIZJ();
        }
        return null;
    }

    public final void LIZ(InterfaceC21180817nv provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        AbstractC21185717oi abstractC21185717oiLIZIZ = provider.LIZIZ();
        if (!this.a.containsKey(abstractC21185717oiLIZIZ)) {
            this.a.put(abstractC21185717oiLIZIZ, provider);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Re-register of currency type ");
        sb.append(abstractC21185717oiLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @Override // X.InterfaceC21181217nz
    public final Observable LIZJ(AbstractC21185717oi currencyType) {
        Intrinsics.checkNotNullParameter(currencyType, "currencyType");
        InterfaceC21180817nv interfaceC21180817nv = this.a.get(currencyType);
        if (interfaceC21180817nv == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown currency type ");
            sb.append(currencyType);
            Observable observableError = Observable.error(new IllegalArgumentException(StringBuilderCache.release(sb)));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return interfaceC21180817nv.LIZLLL();
    }

    @Override // X.InterfaceC21181217nz
    public final Completable LIZLLL(C21190417pT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        HashMap<AbstractC21185717oi, InterfaceC21180817nv> map = this.a;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<AbstractC21185717oi, InterfaceC21180817nv>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue().LIZ(request));
        }
        Completable completableOnErrorComplete = Observable.mergeDelayError(arrayList).ignoreElements().onErrorComplete();
        Intrinsics.checkNotNullExpressionValue(completableOnErrorComplete, "onErrorComplete(...)");
        return completableOnErrorComplete;
    }

    @Override // X.InterfaceC21181217nz
    public final Observable<Long> LJFF(AbstractC21185717oi currencyType, C21190417pT request) {
        Intrinsics.checkNotNullParameter(currencyType, "currencyType");
        Intrinsics.checkNotNullParameter(request, "request");
        InterfaceC21180817nv interfaceC21180817nv = this.a.get(currencyType);
        if (interfaceC21180817nv == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown currency type ");
            sb.append(currencyType);
            Observable<Long> observableError = Observable.error(new IllegalArgumentException(StringBuilderCache.release(sb)));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return interfaceC21180817nv.LIZ(request);
    }
}
