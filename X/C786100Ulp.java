package X;

import Y.AComparatorS72S0000000_19;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ulp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786100Ulp implements InterfaceC786110Ulq {
    public final ArrayList<InterfaceC786110Ulq> LIZ = new ArrayList<>();

    @Override // X.InterfaceC786110Ulq
    public final void LIZJ() {
    }

    @Override // X.InterfaceC786110Ulq
    public final int getPriority() {
        return -1;
    }

    @Override // X.InterfaceC786110Ulq
    public final boolean isMeetCondition(Aweme aweme) {
        return false;
    }

    public final void LIZLLL(InterfaceC786110Ulq task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!this.LIZ.contains(task)) {
            this.LIZ.add(task);
        }
        ArrayList<InterfaceC786110Ulq> arrayList = this.LIZ;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS72S0000000_19(56));
        }
    }

    @Override // X.InterfaceC786110Ulq
    public final void LIZ(Context context, Aweme aweme, int i) {
        ArrayList<InterfaceC786110Ulq> arrayList = this.LIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC786110Ulq> it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC786110Ulq next = it.next();
            if (next.isMeetCondition(aweme)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC786110Ulq interfaceC786110Ulq = (InterfaceC786110Ulq) it2.next();
            if (interfaceC786110Ulq.isMeetCondition(aweme)) {
                interfaceC786110Ulq.LIZ(context, aweme, i);
            }
            interfaceC786110Ulq.LIZJ();
        }
    }

    @Override // X.InterfaceC786110Ulq
    public final void LIZIZ(Context context, Aweme aweme, String str, int i) {
        ArrayList<InterfaceC786110Ulq> arrayList = this.LIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC786110Ulq> it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC786110Ulq next = it.next();
            if (next.isMeetCondition(aweme)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC786110Ulq interfaceC786110Ulq = (InterfaceC786110Ulq) it2.next();
            if (interfaceC786110Ulq.isMeetCondition(aweme)) {
                interfaceC786110Ulq.LIZIZ(context, aweme, str, i);
            }
            interfaceC786110Ulq.LIZJ();
        }
    }
}
