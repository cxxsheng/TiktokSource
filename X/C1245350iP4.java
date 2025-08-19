package X;

import android.os.Handler;
import com.bytedance.helios.statichook.api.ITraceTracker;
import com.bytedance.timon.log.TimonLogLifecycleService;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0iP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245350iP4 implements TimonSystem {
    public final C1245500iPJ LIZ;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "TimonLogTrace";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    public C1245350iP4(C1245500iPJ c1245500iPJ) {
        this.LIZ = c1245500iPJ;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        final List<Integer> listEmptyList;
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245170iOm.class);
        if (!(c0itfLIZIZ instanceof C1245170iOm)) {
            c0itfLIZIZ = null;
        }
        C1245170iOm c1245170iOm = (C1245170iOm) c0itfLIZIZ;
        if (c1245170iOm != null) {
            C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
            if (c0itfLIZLLL != null) {
                final C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                ITraceTracker iTraceTracker = C1245360iP5.LIZJ;
                if (iTraceTracker == null || (listEmptyList = iTraceTracker.getInvokeList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(listEmptyList);
                final int i = c1245170iOm.a;
                final int i2 = iSumOfInt + i;
                c1245170iOm.a = i2;
                c1245170iOm.b = C1245360iP5.LIZ;
                ((Handler) TimonLogLifecycleService.LIZJ.getValue()).post(new Runnable() { // from class: X.0iPI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3;
                        Object next;
                        C1245500iPJ c1245500iPJ = this.a.LIZ;
                        if (c1245500iPJ != null) {
                            int iLIZ = c1246130iQK.LIZ();
                            List list = listEmptyList;
                            int i4 = i;
                            int i5 = i2;
                            synchronized (c1245500iPJ) {
                                if (c1245500iPJ.LIZLLL.contains(Integer.valueOf(iLIZ))) {
                                    Iterator<T> it = c1245500iPJ.LIZ.LIZLLL.iterator();
                                    do {
                                        i3 = 0;
                                        next = null;
                                        if (!it.hasNext()) {
                                            break;
                                        } else {
                                            next = it.next();
                                        }
                                    } while (((C1245510iPK) next).LIZIZ != iLIZ);
                                    C1245510iPK c1245510iPKLIZ = (C1245510iPK) next;
                                    if (c1245510iPKLIZ != null) {
                                        Iterator it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            c1245510iPKLIZ = c1245510iPKLIZ.LIZ(((Number) it2.next()).intValue());
                                        }
                                        C1245510iPK c1245510iPKLIZ2 = c1245510iPKLIZ.LIZ(i4).LIZ(i5);
                                        while (c1245510iPKLIZ2 != null && c1245510iPKLIZ2.LIZJ != null) {
                                            C1245510iPK c1245510iPK = c1245510iPKLIZ2.LIZJ;
                                            if (c1245510iPK != null) {
                                                c1245510iPK.LJ += i3;
                                            }
                                            if (!c1245510iPKLIZ2.LIZ) {
                                                c1245510iPKLIZ2.LIZ = true;
                                                i3++;
                                            }
                                            c1245510iPKLIZ2 = c1245510iPK;
                                        }
                                        C1245510iPK c1245510iPK2 = c1245500iPJ.LIZ;
                                        if (c1245510iPK2.LJ > c1245500iPJ.LIZJ) {
                                            c1245500iPJ.LIZIZ(c1245510iPK2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                });
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
        }
        return false;
    }
}
