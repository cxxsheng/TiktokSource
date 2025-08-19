package X;

import Y.AComparatorS821S0100000_46;
import android.content.Context;
import android.os.Looper;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2208781BQb implements C1BKP {
    public final RenamedArrayMap<String, Integer> LIZ = new RenamedArrayMap<>();
    public final List<AbstractC2208801BQd> LIZIZ = new ArrayList();

    @Override // X.C1BKP
    public final void LIZJ(AbstractC2208801BQd clickHandler) {
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        ((ArrayList) this.LIZIZ).remove(clickHandler);
    }

    @Override // X.C1BKP
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<AbstractC2208801BQd> it = this.LIZIZ.iterator();
        while (it.hasNext() && !it.next().LIZ(context)) {
        }
    }

    @Override // X.C1BKP
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<AbstractC2208801BQd> it = this.LIZIZ.iterator();
        while (it.hasNext() && !it.next().LIZIZ(context)) {
        }
    }

    @Override // X.C1BKP
    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<AbstractC2208801BQd> it = this.LIZIZ.iterator();
        while (it.hasNext() && !it.next().LIZJ(context)) {
        }
    }

    @Override // X.C1BKP
    public final void LJFF(final AbstractC2208801BQd clickHandler) {
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        if (this.LIZ.containsKey(clickHandler.LIZ)) {
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                ((ArrayList) this.LIZIZ).add(clickHandler);
                ArrayList arrayList = (ArrayList) this.LIZIZ;
                if (arrayList.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS821S0100000_46(this, 0));
                    return;
                }
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HomepageBaseTabClickHandlersOwner_addHandler_$this$sortBy$iv");
            transmitHandler.post(new Runnable() { // from class: X.1BQc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((ArrayList) this.a.LIZIZ).add(clickHandler);
                    C2208781BQb c2208781BQb = this.a;
                    ArrayList arrayList2 = (ArrayList) c2208781BQb.LIZIZ;
                    if (arrayList2.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS821S0100000_46(c2208781BQb, 1));
                    }
                }
            });
        }
    }
}
