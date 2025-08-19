package X;

import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.bytedance.android.ec.hybrid.data.entity.ECPreloadConfigItemV3;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.common.utility.Logger;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Mwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC589180Mwz {
    public final ECHybridListAdapter LIZ;
    public boolean LIZIZ;
    public final C589190Mx0 LIZJ;
    public final Map<ECPreloadConfigItemV3, Integer> LIZLLL;

    public abstract ECHybridRecyclerView LIZ();

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Mx0] */
    public AbstractC589180Mwz(ECHybridListAdapter ecHybridAdapter) {
        Intrinsics.checkNotNullParameter(ecHybridAdapter, "ecHybridAdapter");
        this.LIZ = ecHybridAdapter;
        this.LIZJ = new MessageQueue.IdleHandler(this) { // from class: X.0Mx0
            public final WeakReference<AbstractC589180Mwz> LIZ;

            static {
                new Object() { // from class: X.0Mx3
                };
            }

            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                ECPreloadConfigItemV3 eCPreloadConfigItemV3;
                AbstractC589180Mwz abstractC589180Mwz;
                int iIntValue;
                AbstractC589180Mwz abstractC589180Mwz2 = this.LIZ.get();
                if (abstractC589180Mwz2 != null) {
                    for (Map.Entry entry : ((LinkedHashMap) abstractC589180Mwz2.LIZLLL).entrySet()) {
                        if (((ECPreloadConfigItemV3) entry.getKey()).getItemType() != null) {
                            Integer preloadNum = ((ECPreloadConfigItemV3) entry.getKey()).getPreloadNum();
                            if (preloadNum != null) {
                                iIntValue = preloadNum.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (RangesKt___RangesKt.coerceAtMost(iIntValue, 4) > ((Number) entry.getValue()).intValue()) {
                                eCPreloadConfigItemV3 = (ECPreloadConfigItemV3) entry.getKey();
                                break;
                            }
                        }
                    }
                    eCPreloadConfigItemV3 = null;
                } else {
                    eCPreloadConfigItemV3 = null;
                }
                if (eCPreloadConfigItemV3 == null) {
                    AbstractC589180Mwz abstractC589180Mwz3 = this.LIZ.get();
                    if (abstractC589180Mwz3 != null) {
                        Logger.debug();
                        Looper.myQueue().removeIdleHandler(abstractC589180Mwz3.LIZJ);
                        abstractC589180Mwz3.LIZIZ = false;
                    }
                    Logger.debug();
                    return true;
                }
                Logger.debug();
                SystemClock.uptimeMillis();
                AbstractC589180Mwz abstractC589180Mwz4 = this.LIZ.get();
                if (abstractC589180Mwz4 != null && abstractC589180Mwz4.LIZ.LLLLLJLJLL(eCPreloadConfigItemV3.getSchema(), eCPreloadConfigItemV3.getItemType(), eCPreloadConfigItemV3, abstractC589180Mwz4.LIZ()) && (abstractC589180Mwz = this.LIZ.get()) != null) {
                    Integer itemType = eCPreloadConfigItemV3.getItemType();
                    Intrinsics.checkNotNull(itemType);
                    abstractC589180Mwz.LIZIZ(itemType.intValue());
                }
                Logger.debug();
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(this, "preloadManager");
                this.LIZ = new WeakReference<>(this);
            }
        };
        this.LIZLLL = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(int i) {
        Logger.debug();
        Iterator it = ((LinkedHashMap) this.LIZLLL).keySet().iterator();
        while (true) {
            int iIntValue = 0;
            if (it.hasNext()) {
                Object next = it.next();
                Integer itemType = ((ECPreloadConfigItemV3) next).getItemType();
                if (itemType != null && itemType.intValue() == i) {
                    if (next != null) {
                        Map<ECPreloadConfigItemV3, Integer> map = this.LIZLLL;
                        Integer num = (Integer) ((LinkedHashMap) map).get(next);
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        map.put(next, Integer.valueOf(iIntValue + 1));
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
    }
}
