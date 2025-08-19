package com.bytedance.android.livesdk.chatroom.newcontainer.business.common.ai;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.RunnableC272610AfY;
import X.RunnableC274390AiQ;
import android.os.Handler;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.ai.LiveSessionAiBusiness;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveSessionAiBusiness extends C04Q7<LiveContext> {
    public C1161304Zk b;
    public final RunnableC272610AfY c = new Runnable() { // from class: X.0AfY
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1161304Zk c1161304Zk = this.a.b;
            if (c1161304Zk != null) {
                ((InterfaceC272860Afx) c1161304Zk.LIZ(InterfaceC272860Afx.class)).Dw(true);
            }
            C1161304Zk c1161304Zk2 = this.a.b;
            if (c1161304Zk2 != null) {
                ((InterfaceC272860Afx) c1161304Zk2.LIZ(InterfaceC272860Afx.class)).WY();
            }
        }
    };
    public final RunnableC274390AiQ d = new Runnable() { // from class: X.0AiQ
        public CallbackRunnable _d_p;
        public final C274410AiS a;
        public int b;
        public long c;
        public final boolean d;

        @Override // java.lang.Runnable
        public final void run() {
            LiveData factor;
            C1161304Zk c1161304Zk;
            Handler handler;
            C1161304Zk c1161304Zk2 = this.e.b;
            if (c1161304Zk2 != null) {
                InterfaceC272500AfN interfaceC272500AfN = (InterfaceC272500AfN) c1161304Zk2.LIZ(InterfaceC272500AfN.class);
                LiveSessionAiBusiness liveSessionAiBusiness = this.e;
                if (!(interfaceC272500AfN.IK0() instanceof InterfaceC1128504Mu)) {
                    return;
                }
                if (this.d) {
                    Calendar calendar = Calendar.getInstance();
                    int i = (calendar.get(11) * 60) + calendar.get(12);
                    List<Integer> listLIZLLL = this.a.LIZLLL();
                    Intrinsics.checkNotNull(listLIZLLL);
                    if (i >= listLIZLLL.get(0).intValue()) {
                        List<Integer> listLIZLLL2 = this.a.LIZLLL();
                        Intrinsics.checkNotNull(listLIZLLL2);
                        if (i <= listLIZLLL2.get(1).intValue()) {
                            return;
                        }
                    }
                }
                IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                if ((System.currentTimeMillis() - Math.max(C04OM.LIZ, this.c) >= this.a.LJFF() || interfaceC272500AfN.getCurrentItem() == 0) && ((this.a.LIZJ() && interfaceC272500AfN.getCurrentItem() == 0) || (iStrategyService != null && iStrategyService.getFactor("inner_auto_load", (String) Boolean.FALSE, true, true) != null && (factor = iStrategyService.getFactor("inner_auto_load", (String) Boolean.FALSE, false, true)) != null && Intrinsics.areEqual(Boolean.TRUE, factor.getValue())))) {
                    interfaceC272500AfN.nb1();
                    this.c = System.currentTimeMillis();
                    this.b++;
                }
                if (this.a.LJI() && this.b <= this.a.LJ() && (c1161304Zk = liveSessionAiBusiness.b) != null && (handler = c1161304Zk.LJIJI) != null) {
                    handler.postDelayed(this, this.a.LJII());
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
        {
            /*
                r2 = this;
                r2.e = r3
                r2.<init>()
                X.0Ah2 r0 = X.C273530Ah2.LIZ
                java.lang.Object r1 = r0.getValue()
                java.lang.String r0 = "getValue(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                X.0AiS r1 = (X.C274410AiS) r1
                r2.a = r1
                java.util.List r0 = r1.LIZLLL()
                if (r0 == 0) goto L2c
                java.util.List r0 = r1.LIZLLL()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r1 = r0.size()
                r0 = 2
                if (r1 < r0) goto L2c
                r0 = 1
            L29:
                r2.d = r0
                return
            L2c:
                r0 = 0
                goto L29
            */
            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC274390AiQ.<init>(com.bytedance.android.livesdk.chatroom.newcontainer.business.common.ai.LiveSessionAiBusiness):void");
        }
    };

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        ArrayList arrayList = new ArrayList();
        final RunnableC272610AfY runnableC272610AfY = this.c;
        final RunnableC274390AiQ runnableC274390AiQ = this.d;
        arrayList.add(new C0BC0<C1161304Zk, LiveContext>(runnableC272610AfY, runnableC274390AiQ) { // from class: X.0Adv
            public final InterfaceC912780Zkf LJI;
            public final Runnable LJII;
            public final Runnable LJIIIIZZ;

            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "SessionInitAiTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                C1161304Zk c1161304ZkLJI;
                Handler handler;
                final C1161304Zk c1161304ZkLJI2 = LJI();
                InterfaceC912780Zkf interfaceC912780Zkf = this.LJI;
                final Runnable runnable = this.LJII;
                C273910Ahe value = C273560Ah5.LIZ.getValue();
                if (value != null && value.LIZLLL() && value.LJFF() != 0 && C911510Zic.LIZ.getValue().getEnable() && C273750AhO.LIZ.getValue().LIZLLL()) {
                    final IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    final Long lValueOf = Long.valueOf(C273750AhO.LIZ.getValue().LIZ());
                    final long jLIZJ = value.LIZJ();
                    final long jLIZIZ = value.LIZIZ();
                    final int iLJFF = value.LJFF();
                    final int iLIZ = value.LIZ();
                    final boolean zLJI = value.LJI();
                    final boolean[] zArr = {false, false};
                    final long[] jArr = {-1};
                    final int[] iArr = {2};
                    if (iFeatureService != null) {
                        if (interfaceC912780Zkf == null) {
                            interfaceC912780Zkf = new InterfaceC912780Zkf() { // from class: X.0Ae4
                                @Override // X.InterfaceC912780Zkf
                                public final void LIZJ(Object obj, String str) {
                                    if ("will_quit_room".equals(str)) {
                                        long jLongValue = ((Long) iFeatureService.getFeatureManager().getFeature("will_quit_room_id", 0L)).longValue();
                                        c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class);
                                        ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).Dw(false);
                                        if (jLongValue != jArr[0]) {
                                            ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).Bu();
                                            if (zLJI) {
                                                QmiHandler.removeCallbacks2(c1161304ZkLJI2.LJIJI, runnable);
                                                ALogger.e("LAI-feedOpt", "60s后发送mRefreshQuitRoomTimer");
                                                c1161304ZkLJI2.LJIJI.postDelayed(runnable, lValueOf.longValue() * 1000);
                                            }
                                        }
                                        int i = iLJFF;
                                        if (i == 2) {
                                            long jIntValue = jLIZJ / ((Integer) iFeatureService.getFeatureManager().getFeature("will_quit_room_sec", 10000)).intValue();
                                            Boolean bool = (Boolean) obj;
                                            if (bool.booleanValue()) {
                                                if (iLIZ != 2) {
                                                    if (jLongValue != 0 && jLongValue == jArr[0]) {
                                                        boolean[] zArr2 = zArr;
                                                        if (!zArr2[1] || zArr2[0]) {
                                                            ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).Bu();
                                                            ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).tI(jLIZIZ);
                                                            iArr[0] = 3;
                                                        }
                                                    } else if (jLongValue != jArr[0]) {
                                                        ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).Bu();
                                                        ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).tI(jLIZIZ);
                                                        iArr[0] = 3;
                                                    }
                                                } else {
                                                    ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).Bu();
                                                    ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).tI(jLIZIZ);
                                                    iArr[0] = 3;
                                                }
                                            } else if (iLIZ != 1) {
                                                if (iArr[0] % (jIntValue + 1) == 1) {
                                                    ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).tI(jLIZIZ);
                                                    iArr[0] = 2;
                                                }
                                                int[] iArr2 = iArr;
                                                iArr2[0] = iArr2[0] + 1;
                                            }
                                            boolean[] zArr3 = zArr;
                                            if (zArr3[0] && zArr3[1] && bool.booleanValue()) {
                                                zArr[0] = false;
                                            } else {
                                                boolean[] zArr4 = zArr;
                                                zArr4[0] = zArr4[1];
                                            }
                                            zArr[1] = bool.booleanValue();
                                            if (jLongValue != jArr[0]) {
                                                zArr[0] = false;
                                            }
                                        } else if (i == 1 && ((Boolean) obj).booleanValue()) {
                                            ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).Bu();
                                            ((InterfaceC272860Afx) c1161304ZkLJI2.LIZ(InterfaceC272860Afx.class)).tI(jLIZIZ);
                                        }
                                        jArr[0] = jLongValue;
                                    }
                                }
                            };
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add("will_quit_room");
                        iFeatureService.getFeatureManager().LJIILLIIL(interfaceC912780Zkf, arrayList2);
                    }
                }
                C273530Ah2 c273530Ah2 = C273530Ah2.LIZ;
                if (c273530Ah2.getValue().LIZ() && (c1161304ZkLJI = LJI()) != null && (handler = c1161304ZkLJI.LJIJI) != null) {
                    handler.postDelayed(this.LJIIIIZZ, c273530Ah2.getValue().LIZIZ());
                }
            }

            {
                Intrinsics.checkNotNullParameter(runnableC272610AfY, "runnable");
                Intrinsics.checkNotNullParameter(runnableC274390AiQ, "innerRefreshRunable");
                this.LJI = null;
                this.LJII = runnableC272610AfY;
                this.LJIIIIZZ = runnableC274390AiQ;
            }
        });
        return arrayList;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle != null) {
            C04QA.LIZLLL(containerLifecycle, new ALambdaS531S0200000_6(this, context, 40));
            return null;
        }
        return null;
    }
}
