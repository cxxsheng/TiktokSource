package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [DATA, PASSBACK] */
/* renamed from: X.0kN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320960kN1<DATA, PASSBACK> implements InterfaceC1315140kDd<DATA, PASSBACK> {
    public final /* synthetic */ C1320980kN3<DATA, PASSBACK> LIZ;

    public C1320960kN1(C1320980kN3<DATA, PASSBACK> c1320980kN3) {
        this.LIZ = c1320980kN3;
    }

    @Override // X.InterfaceC1315140kDd
    public final void onError(Throwable th) {
        ArrayList arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("issueLoadLatestRequest, onError, message=");
        sb.append((String) null);
        sb.append(", exception=");
        ALog.w("PagingRepository", StringBuilderCache.release(sb), th);
        C1320980kN3<DATA, PASSBACK> c1320980kN3 = this.LIZ;
        synchronized (c1320980kN3.LJIIJJI) {
            arrayList = new ArrayList(c1320980kN3.LJIIJJI);
            ((ArrayList) c1320980kN3.LJIIJJI).clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1315140kDd) it.next()).onError(th);
        }
        Iterator it2 = ((ArrayList) this.LIZ.LJIIJ).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1315140kDd) it2.next()).onError(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1315140kDd
    public final void LIZ(Object obj, List newData, boolean z) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(newData, "newData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess, newData.size=");
        sb.append(newData.size());
        sb.append(", hasLatest=");
        sb.append(z);
        sb.append(", passback=");
        sb.append(obj);
        ALog.i("PagingRepository", StringBuilderCache.release(sb));
        ArrayList arrayList2 = new ArrayList();
        C1320980kN3<DATA, PASSBACK> c1320980kN3 = this.LIZ;
        arrayList2.addAll(newData);
        arrayList2.addAll(c1320980kN3.LJII);
        C1320980kN3<DATA, PASSBACK> c1320980kN32 = this.LIZ;
        synchronized (c1320980kN32.LJIIJJI) {
            c1320980kN32.LJII = arrayList2;
            c1320980kN32.LJI = z;
            c1320980kN32.LJ = obj;
            arrayList = new ArrayList(c1320980kN32.LJIIJJI);
            ((ArrayList) c1320980kN32.LJIIJJI).clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1315140kDd interfaceC1315140kDd = (InterfaceC1315140kDd) it.next();
            if (interfaceC1315140kDd != null) {
                interfaceC1315140kDd.LIZ(obj, newData, z);
            }
        }
        Iterator it2 = ((ArrayList) this.LIZ.LJIIJ).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1315140kDd) it2.next()).LIZ(obj, newData, z);
        }
    }
}
