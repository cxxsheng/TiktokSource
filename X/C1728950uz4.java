package X;

import Y.ACallableS31S0400000_34;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImEnterChaPicPreloadOptWhiteListSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFrescoPreloadControlExp;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Exp;
import com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Setting;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728950uz4 implements InterfaceC1728980uz7 {
    public volatile boolean LIZ;
    public C1729250uzY LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;

    @Override // X.InterfaceC1728980uz7
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1728980uz7
    public final boolean LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1728980uz7
    public final boolean isRunning() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1728980uz7
    public final void LJ(boolean z) {
        this.LIZ = z;
    }

    public final void LIZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // X.InterfaceC1728980uz7
    public final ScanStrategy LIZJ(RecyclerView.Adapter<?> adapter) {
        int iLJ;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        C1729250uzY c1729250uzY = this.LIZIZ;
        if (c1729250uzY == null) {
            if (ImFrescoPreloadControlExp.LIZ()) {
                iLJ = ((C1716570uf6) ImFrescoPreloadControlExp.LIZIZ.getValue()).LJ();
            } else {
                iLJ = 10;
            }
            c1729250uzY = new C1729250uzY(iLJ, adapter);
            this.LIZIZ = c1729250uzY;
        }
        return c1729250uzY;
    }

    @Override // X.InterfaceC1728980uz7
    public final void LIZIZ(AdapterController controller, Pair range, C1728970uz6 notify) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(notify, "notify");
        if (C1710880uVv.LIZIZ()) {
            return;
        }
        if (ImFrescoPreloadControlExp.LIZ() && System.currentTimeMillis() - this.LIZLLL < 200) {
            notify.onResult(Boolean.TRUE);
            return;
        }
        this.LIZLLL = System.currentTimeMillis();
        if (((C1726180uub) ImConvPagePerfOpt1Exp.LIZIZ.getValue()).LIZ()) {
            ImConvPagePerfOpt1Setting.LIZ.getClass();
            if (ImConvPagePerfOpt1Setting.LIZ().LJIIIZ()) {
                if (C470940ISb.LIZ()) {
                    Task.call(new ACallableS31S0400000_34(range, this, controller, notify, 1), ImThreadManager.LJFF());
                    return;
                } else {
                    LJFF(range, this, controller, notify);
                    return;
                }
            }
            LJFF(range, this, controller, notify);
            return;
        }
        Task.call(new ACallableS31S0400000_34(range, this, controller, notify, 2), ImThreadManager.LJFF());
    }

    public static final void LJFF(Pair<Integer, Integer> pair, C1728950uz4 c1728950uz4, AdapterController<Message> adapterController, InterfaceC1731420v33<Boolean> interfaceC1731420v33) {
        boolean z;
        C577040MdP c577040MdP;
        List<C1746200vQt> listLJIIJJI;
        C577040MdP c577040MdP2;
        List<C1746200vQt> listLJIIJJI2;
        System.currentTimeMillis();
        int iIntValue = pair.getFirst().intValue();
        int iIntValue2 = pair.getSecond().intValue();
        c1728950uz4.LIZJ = true;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (iIntValue <= iIntValue2) {
            while (true) {
                Message messageLJII = adapterController.LJII(iIntValue);
                if (messageLJII != null) {
                    if (((C1726180uub) ImConvPagePerfOpt1Exp.LIZIZ.getValue()).LIZ()) {
                        if (!ArraysKt___ArraysKt.contains((int[]) ImEnterChaPicPreloadOptWhiteListSettings.LIZIZ.getValue(), messageLJII.getMsgType())) {
                            SplitDataEx<?> splitDataExLIZIZ = C1715240ucx.LIZ.LIZIZ(messageLJII);
                            if ((splitDataExLIZIZ instanceof C577040MdP) && (c577040MdP2 = (C577040MdP) splitDataExLIZIZ) != null && (listLJIIJJI2 = c577040MdP2.LJIIJJI()) != null) {
                                Iterator<T> it = listLJIIJJI2.iterator();
                                while (it.hasNext()) {
                                    linkedHashSet.add(it.next());
                                }
                            }
                        }
                    } else {
                        SplitDataEx<?> splitDataExLIZIZ2 = C1715240ucx.LIZ.LIZIZ(messageLJII);
                        if ((splitDataExLIZIZ2 instanceof C577040MdP) && (c577040MdP = (C577040MdP) splitDataExLIZIZ2) != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                            Iterator<T> it2 = listLJIIJJI.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(it2.next());
                            }
                        }
                    }
                }
                if (iIntValue == iIntValue2) {
                    break;
                } else {
                    iIntValue++;
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                C1746200vQt c1746200vQt = (C1746200vQt) it3.next();
                if (!C1745420vPd.LJIJ(c1746200vQt.LIZIZ) && !C1745420vPd.LJIJJ(c1746200vQt.LIZIZ)) {
                    z = false;
                } else {
                    z = true;
                }
                ImFrescoHelper.LJJIJLIJ(ImFrescoHelper.LIZ, c1746200vQt, z, false, "MsgCoverScrollPreload", 12);
            }
        }
        c1728950uz4.LIZJ = false;
        interfaceC1731420v33.onResult(Boolean.TRUE);
    }
}
