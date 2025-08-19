package X;

import Y.ACallableS120S0200000_25;
import android.os.Handler;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126610fJY implements InterfaceC1125690fI4 {
    public final InterfaceC1126730fJk LIZ;
    public C1126590fJW LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC1125680fI3
    public final void LIZ() {
    }

    @Override // X.InterfaceC1125690fI4
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1125690fI4
    public final void LJ(boolean z) {
    }

    @Override // X.InterfaceC1125690fI4
    public final int LJFF() {
        return 0;
    }

    @Override // X.InterfaceC1125690fI4
    public final void onDestroy() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZJ.getValue(), null);
    }

    @Override // X.InterfaceC1125690fI4
    public final void LIZLLL(C1126590fJW bigAwardTaskInfo) {
        Intrinsics.checkNotNullParameter(bigAwardTaskInfo, "bigAwardTaskInfo");
        this.LIZIZ = bigAwardTaskInfo;
        C1125800fIF c1125800fIFLIZLLL = bigAwardTaskInfo.LIZLLL();
        if (c1125800fIFLIZLLL == null) {
            CampaignLogger.INSTANCE.e("ExpandEndTaskPipeline", "changeToStartBubble pendant null, return");
            return;
        }
        C1125860fIL c1125860fILLIZLLL = c1125800fIFLIZLLL.LIZLLL();
        if (c1125860fILLIZLLL != null && c1125860fILLIZLLL.LIZJ() > 0) {
            Task.callInBackground(new ACallableS120S0200000_25(c1125800fIFLIZLLL, this, 3));
        } else {
            this.LIZ.LIZ(new C1125810fIG(6, c1125800fIFLIZLLL, "", (C1125860fIL) null, (String) null, 8));
        }
    }

    @Override // X.InterfaceC1125690fI4
    public final boolean LIZIZ(C1126590fJW bigAwardTaskInfo) {
        String strLJ;
        Integer numValueOf;
        Integer numValueOf2;
        C1125800fIF c1125800fIFLIZLLL;
        Intrinsics.checkNotNullParameter(bigAwardTaskInfo, "bigAwardTaskInfo");
        if (C1020003s3.LIZIZ(bigAwardTaskInfo.LJ())) {
            return false;
        }
        C1126590fJW c1126590fJW = this.LIZIZ;
        String strLJFF = null;
        if (c1126590fJW != null) {
            strLJ = c1126590fJW.LJ();
        } else {
            strLJ = null;
        }
        if (!Intrinsics.areEqual(strLJ, bigAwardTaskInfo.LJ())) {
            return false;
        }
        C1126590fJW c1126590fJW2 = this.LIZIZ;
        if (c1126590fJW2 != null && (c1125800fIFLIZLLL = c1126590fJW2.LIZLLL()) != null) {
            numValueOf = Integer.valueOf(c1125800fIFLIZLLL.LJIIIZ());
        } else {
            numValueOf = null;
        }
        C1125800fIF c1125800fIFLIZLLL2 = bigAwardTaskInfo.LIZLLL();
        if (c1125800fIFLIZLLL2 != null) {
            numValueOf2 = Integer.valueOf(c1125800fIFLIZLLL2.LJIIIZ());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return false;
        }
        C1126590fJW c1126590fJW3 = this.LIZIZ;
        if (c1126590fJW3 != null) {
            strLJFF = c1126590fJW3.LJFF();
        }
        if (!Intrinsics.areEqual(strLJFF, bigAwardTaskInfo.LJFF())) {
            return false;
        }
        return true;
    }

    public C1126610fJY(C1125560fHr taskViewManager, C0JYU taskManager) {
        Intrinsics.checkNotNullParameter(taskViewManager, "taskViewManager");
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        this.LIZ = taskViewManager;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.awardpendant.pipeline.ExpandEndTaskPipeline$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ExpandEndTaskPipeline$handler$2_invoke");
                return transmitHandler;
            }
        });
    }
}
