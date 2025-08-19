package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.AppStateObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.DataCenterObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.FloatWindowStyleObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.GameCpMessageObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.LinkMicMessageObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.NewLinkMicMessgeObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.PerfMessageObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.ScreenMessageObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.TeamApplyObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.VerifyCodeMessageObserver;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ntX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456440ntX {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C1458850nxQ LIZ;
    public C1456430ntW LIZIZ;
    public final List<AbstractC1452790nne> LIZJ;

    public final void LIZ() {
        FloatWindowDebugLog.LIZIZ("GameFloatWindowManager", "onDestroy");
        Iterator<AbstractC1452790nne> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        C1456430ntW c1456430ntW = this.LIZIZ;
        if (c1456430ntW != null) {
            Iterator<AbstractC1456330ntM> it2 = c1456430ntW.LIZ().iterator();
            while (it2.hasNext()) {
                it2.next().LIZIZ();
            }
            c1456430ntW.LIZ().clear();
            c1456430ntW.LIZJ.clear();
        }
        C1458850nxQ c1458850nxQ = this.LIZ;
        if (c1458850nxQ != null) {
            C1458800nxL c1458800nxL = c1458850nxQ.LIZ;
            c1458800nxL.LIZIZ.LIZJ();
            c1458800nxL.LIZJ.LIZJ();
            c1458800nxL.LIZLLL.LIZIZ();
        }
    }

    public C1456440ntX(FragmentActivity context, InterfaceC1452000nmN fragment, DataCenter dataCenter) {
        AbstractC1452790nne linkMicMessageObserver;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ArrayList arrayList = new ArrayList();
        this.LIZJ = arrayList;
        C1457080nuZ c1457080nuZ = (C1457080nuZ) C183P.LIZ(AFLambdaS328S0000000_30.get$arr$(96)).getFirst();
        C183P.LIZLLL(C1457080nuZ.class, c1457080nuZ);
        C1458850nxQ c1458850nxQ = new C1458850nxQ(context);
        this.LIZ = c1458850nxQ;
        AbstractC1452790nne[] abstractC1452790nneArr = new AbstractC1452790nne[9];
        abstractC1452790nneArr[0] = new ScreenMessageObserver(c1457080nuZ, dataCenter);
        abstractC1452790nneArr[1] = new DataCenterObserver(dataCenter, c1457080nuZ, fragment);
        abstractC1452790nneArr[2] = new PerfMessageObserver(c1457080nuZ);
        if (Intrinsics.areEqual(C05GZ.LIZ.getValue(), Boolean.TRUE)) {
            linkMicMessageObserver = new NewLinkMicMessgeObserver(c1457080nuZ, dataCenter);
        } else {
            linkMicMessageObserver = new LinkMicMessageObserver(c1457080nuZ);
        }
        abstractC1452790nneArr[3] = linkMicMessageObserver;
        abstractC1452790nneArr[4] = new GameCpMessageObserver();
        abstractC1452790nneArr[5] = new AppStateObserver(c1457080nuZ, c1458850nxQ);
        abstractC1452790nneArr[6] = new VerifyCodeMessageObserver(c1457080nuZ);
        abstractC1452790nneArr[7] = new TeamApplyObserver(context, c1457080nuZ);
        abstractC1452790nneArr[8] = new FloatWindowStyleObserver(c1457080nuZ, c1458850nxQ);
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) abstractC1452790nneArr));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC1452790nne) it.next()).LIZJ();
        }
        this.LIZIZ = new C1456430ntW(c1457080nuZ, this.LIZ);
    }
}
