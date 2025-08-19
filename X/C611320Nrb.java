package X;

import android.os.SystemClock;
import com.bytedance.android.shopping.api.window.AwemeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nrb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611320Nrb implements InterfaceC611620Ns5, InterfaceC607260Nl3 {
    public final Function0<Unit> LIZ;
    public final LinkedHashSet<AwemeInfo> LIZIZ;
    public boolean LIZJ;
    public final LinkedBlockingQueue<List<AwemeInfo>> LIZLLL;

    @Override // X.InterfaceC607260Nl3
    public final void LIZ(List<? extends C0NPE> voList) {
        Intrinsics.checkNotNullParameter(voList, "voList");
    }

    @Override // X.InterfaceC607260Nl3
    public final void onFinished() {
        this.LIZJ = false;
    }

    @Override // X.InterfaceC611620Ns5
    public final boolean hasMore() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC607260Nl3
    public final void onReset() {
        this.LIZJ = true;
        this.LIZIZ.clear();
    }

    public C611320Nrb(Function0<Unit> triggerLoadMore) {
        Intrinsics.checkNotNullParameter(triggerLoadMore, "triggerLoadMore");
        this.LIZ = triggerLoadMore;
        this.LIZIZ = new LinkedHashSet<>();
        this.LIZJ = true;
        this.LIZLLL = new LinkedBlockingQueue<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List, java.util.List<com.bytedance.android.shopping.api.window.AwemeInfo>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    @Override // X.InterfaceC611620Ns5
    public final List<AwemeInfo> LIZIZ(long j) throws InterruptedException {
        ?? EmptyList;
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (this.LIZJ && SystemClock.elapsedRealtime() - jElapsedRealtime < j) {
            this.LIZ.invoke();
            try {
                EmptyList = new ArrayList();
                long j2 = 1000;
                while (true) {
                    List<AwemeInfo> listPoll = this.LIZLLL.poll(j2, TimeUnit.MILLISECONDS);
                    if (listPoll != null && !listPoll.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        EmptyList.addAll(listPoll);
                        if (!(!this.LIZLLL.isEmpty())) {
                            break;
                        }
                        j2 = 0;
                    } else {
                        break;
                    }
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.tab.int2.win11", "int1wafoneres", "java/lang/InterruptedException", ProfileManager.VERSION);
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!EmptyList.isEmpty()) {
                return EmptyList;
            }
        }
        this.LIZJ = false;
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC607260Nl3
    public final void LIZJ(List<? extends C0NPE> voList) {
        Intrinsics.checkNotNullParameter(voList, "voList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : voList) {
            if (obj instanceof C611310Nra) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            AwemeInfo awemeInfoLIZLLL = ((C611310Nra) it.next()).LIZLLL();
            if (awemeInfoLIZLLL != null && this.LIZIZ.add(awemeInfoLIZLLL)) {
                arrayList.add(awemeInfoLIZLLL);
            }
        }
        if (!arrayList.isEmpty()) {
            this.LIZLLL.add(arrayList);
        }
    }
}
