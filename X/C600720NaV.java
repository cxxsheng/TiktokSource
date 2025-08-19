package X;

import Y.AComparatorS68S0000000_14;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.common.bubble.BubbleShowStrategy;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0NaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600720NaV {
    public BubbleShowStrategy LIZ = BubbleShowStrategy.ONLY_ONE_ONCE;
    public final List<Pair<C600390NZy, InterfaceC601020Naz>> LIZIZ = new ArrayList();
    public boolean LIZJ;
    public final TransmitHandler LIZLLL;
    public boolean LJ;

    public final void LIZLLL() {
        if (!((ArrayList) this.LIZIZ).isEmpty() && this.LIZ != BubbleShowStrategy.ALL_ONCE) {
            TypeIntrinsics.asMutableCollection(this.LIZIZ).remove(CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ));
        }
    }

    public C600720NaV() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECBubbleController_<init>_handler");
        this.LIZLLL = transmitHandler;
    }

    public static void LJ(C600720NaV c600720NaV) {
        if (c600720NaV.LIZJ) {
            Iterator it = ((ArrayList) c600720NaV.LIZIZ).iterator();
            while (it.hasNext()) {
                InterfaceC601020Naz interfaceC601020Naz = (InterfaceC601020Naz) ((Pair) it.next()).getSecond();
                if (interfaceC601020Naz != null) {
                    interfaceC601020Naz.LJIIL();
                }
            }
        }
    }

    public final void LIZIZ(BubbleShowStrategy showStrategy) {
        InterfaceC601020Naz interfaceC601020Naz;
        Intrinsics.checkNotNullParameter(showStrategy, "showStrategy");
        if (((ArrayList) this.LIZIZ).isEmpty()) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.LIZIZ;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS68S0000000_14(0));
        }
        int i = C600730NaW.LIZ[showStrategy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Iterator it = ((ArrayList) this.LIZIZ).iterator();
                    while (it.hasNext()) {
                        InterfaceC601020Naz interfaceC601020Naz2 = (InterfaceC601020Naz) ((Pair) it.next()).getSecond();
                        if (interfaceC601020Naz2 != null) {
                            interfaceC601020Naz2.LJIIL();
                        }
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            LJ(this);
            return;
        }
        Pair pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ);
        if (pair != null && (interfaceC601020Naz = (InterfaceC601020Naz) pair.getSecond()) != null) {
            interfaceC601020Naz.LJIIL();
        }
    }

    public static void LIZJ(C600720NaV c600720NaV, long j) {
        boolean z;
        BubbleShowStrategy showStrategy = BubbleShowStrategy.ONLY_ONE_ONCE;
        Intrinsics.checkNotNullParameter(showStrategy, "showStrategy");
        if (showStrategy == BubbleShowStrategy.ONE_BY_ONE) {
            z = true;
        } else {
            z = false;
        }
        c600720NaV.LIZJ = z;
        c600720NaV.LIZ = showStrategy;
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        C0NRZ.LIZ().LIZ(j, TaskPriority.AFTER_FIRST_SCREEN, new ALambdaS845S0100000_14(c600720NaV, 49));
    }

    public final void LIZ(C600390NZy bubbleType, InterfaceC601020Naz interfaceC601020Naz) {
        Pair pair;
        InterfaceC601020Naz interfaceC601020Naz2;
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        List<Pair<C600390NZy, InterfaceC601020Naz>> list = this.LIZIZ;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Pair) it.next()).getFirst(), bubbleType)) {
                    return;
                }
            }
        }
        ((ArrayList) this.LIZIZ).add(new Pair(bubbleType, interfaceC601020Naz));
        if (this.LJ && ((ArrayList) this.LIZIZ).size() == 1 && (pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ)) != null && (interfaceC601020Naz2 = (InterfaceC601020Naz) pair.getSecond()) != null) {
            interfaceC601020Naz2.LJIIL();
        }
    }
}
