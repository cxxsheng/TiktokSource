package X;

import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.hook.api.model.CostTimeline;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS552S0200000_27;

/* renamed from: X.0iKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242750iKs implements InterfaceC1255900ig5 {
    @Override // X.InterfaceC1255900ig5
    public final void LIZ(AbsNetworkHookApi absNetworkHookApi) {
        CopyOnWriteArrayList<InterfaceC1242740iKr> copyOnWriteArrayList = C1242730iKq.LIZ;
        Iterator<InterfaceC1242740iKr> it = C1242730iKq.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(absNetworkHookApi);
        }
    }

    @Override // X.InterfaceC1255900ig5
    public final void LJ(CostTimeline costTimeline) {
        Iterator<InterfaceC1242740iKr> it = C1242730iKq.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(costTimeline);
        }
    }

    @Override // X.InterfaceC1255900ig5
    public final void LIZIZ(AbsNetworkHookApi absNetworkHookApi) {
        CopyOnWriteArrayList<InterfaceC1242740iKr> copyOnWriteArrayList = C1242730iKq.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC1242740iKr> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1242740iKr next = it.next();
            if (next.LJI(absNetworkHookApi)) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS552S0200000_27(arrayList, absNetworkHookApi, 19));
        }
    }

    @Override // X.InterfaceC1255900ig5
    public final void LIZJ(AbsNetworkHookApi absNetworkHookApi) {
        if (C1242730iKq.LIZIZ) {
            CopyOnWriteArrayList<InterfaceC1242740iKr> copyOnWriteArrayList = C1242730iKq.LIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<InterfaceC1242740iKr> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1242740iKr next = it.next();
                if (next.LJFF()) {
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                Lazy lazy = TMThreadUtils.LIZ;
                TMThreadUtils.LIZ(new ALambdaS552S0200000_27(arrayList, absNetworkHookApi, 20));
            }
        }
    }

    @Override // X.InterfaceC1255900ig5
    public final void LIZLLL(String str, Throwable th) {
        C1242730iKq.LIZ(str, th);
    }
}
