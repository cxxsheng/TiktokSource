package com.bytedance.android.livesdk.chatroom.broadcast.v2.path;

import X.AbstractC1446950neE;
import X.AbstractC783390UhS;
import X.C0QKC;
import X.C1446720ndr;
import X.C1447020neL;
import X.C1453030no2;
import X.C1453210noK;
import X.C1453560not;
import X.InterfaceC1447060neP;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.path.task.RebuildLiveTask;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.path.task.SinglePageRoomEventListenTask;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.service.StreamFragmentManagerService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ShellPageCorePathWayManager extends C0QKC {
    public final C1453030no2 a;
    public final C1447020neL b;
    public final C1447020neL c;
    public final C1447020neL d;

    @Override // X.C0QKA
    public final void onDestroy() {
        ArrayList arrayList = new ArrayList();
        final ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 657);
        arrayList.add(new InterfaceC1447060neP(aLambdaS861S0100000_30) { // from class: X.0noZ
            public final Function0<Unit> LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0noj
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                this.LIZ.invoke();
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS861S0100000_30, "callback");
                this.LIZ = aLambdaS861S0100000_30;
            }
        });
        this.d.LIZJ(arrayList, null);
    }

    @Override // X.C0QKC, X.C0QKA
    public final void onResume() {
        ArrayList arrayList = new ArrayList();
        HashMap<InterfaceC1447060neP, ArrayList<AbstractC783390UhS>> map = new HashMap<>();
        final C1453030no2 c1453030no2 = this.a;
        arrayList.add(new InterfaceC1447060neP(c1453030no2) { // from class: X.0noV
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0nos
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                InterfaceC638270Oty interfaceC638270OtyLJ;
                FragmentManager supportFragmentManager;
                C1453030no2 c1453030no22 = this.LIZ;
                if (c1453030no22 == null) {
                    interfaceC638270OtyLJ = null;
                } else {
                    interfaceC638270OtyLJ = c1453030no22.LJ(StreamFragmentManagerService.class, this);
                }
                StreamFragmentManagerService streamFragmentManagerService = (StreamFragmentManagerService) interfaceC638270OtyLJ;
                if (streamFragmentManagerService != null && C1453380nob.LIZ.getValue().booleanValue() && streamFragmentManagerService.f) {
                    streamFragmentManagerService.f = false;
                    FragmentActivity fragmentActivityLIZ = streamFragmentManagerService.b.LIZ();
                    if (fragmentActivityLIZ != null && (supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager()) != null && supportFragmentManager.findFragmentByTag("IBroadcastStreamFragment") == null) {
                        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                        Object obj = streamFragmentManagerService.d;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                        fragmentTransactionBeginTransaction.add(R.id.y_n, (Fragment) obj, "IBroadcastStreamFragment");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no2, "scene");
                this.LIZ = c1453030no2;
            }
        });
        this.c.LIZJ(arrayList, map);
    }

    @Override // X.C0QKA
    public final void onCreate() {
        ArrayList arrayList = new ArrayList();
        HashMap<InterfaceC1447060neP, ArrayList<AbstractC783390UhS>> map = new HashMap<>();
        C1453210noK c1453210noK = new C1453210noK(this.a);
        final C1453030no2 c1453030no2 = c1453210noK.LIZ;
        InterfaceC1447060neP interfaceC1447060neP = new InterfaceC1447060neP(c1453030no2) { // from class: X.0noa
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final void run() {
            }

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0nok
                };
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no2, "scene");
                this.LIZ = c1453030no2;
            }
        };
        final C1453030no2 c1453030no22 = c1453210noK.LIZ;
        InterfaceC1447060neP interfaceC1447060neP2 = new InterfaceC1447060neP(c1453030no22) { // from class: X.0noR
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0noi
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                this.LIZ.LJII().LJ(this.LIZ.e);
                this.LIZ.LJII().start();
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no22, "scene");
                this.LIZ = c1453030no22;
            }
        };
        final C1453030no2 c1453030no23 = c1453210noK.LIZ;
        InterfaceC1447060neP interfaceC1447060neP3 = new InterfaceC1447060neP(c1453030no23) { // from class: X.0noI
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0noc
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                C1453080no7 c1453080no7 = this.LIZ.j;
                c1453080no7.getClass();
                Iterator<T> it = C1453220noL.LIZ.iterator();
                while (it.hasNext()) {
                    C1453130noC c1453130noC = (C1453130noC) it.next();
                    c1453130noC.getClass();
                    c1453080no7.LJIIIIZZ(new C1453120noB(c1453130noC));
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no23, "scene");
                this.LIZ = c1453030no23;
            }
        };
        final C1453030no2 c1453030no24 = c1453210noK.LIZ;
        InterfaceC1447060neP interfaceC1447060neP4 = new InterfaceC1447060neP(c1453030no24) { // from class: X.0noJ
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0nod
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                C1453080no7 c1453080no7 = this.LIZ.j;
                c1453080no7.getClass();
                Iterator<T> it = C1453220noL.LIZIZ.iterator();
                while (it.hasNext()) {
                    C1453130noC c1453130noC = (C1453130noC) it.next();
                    c1453130noC.getClass();
                    c1453080no7.LJIIIIZZ(new C1453120noB(c1453130noC));
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no24, "scene");
                this.LIZ = c1453030no24;
            }
        };
        RebuildLiveTask rebuildLiveTask = new RebuildLiveTask(c1453210noK.LIZ);
        final C1453030no2 c1453030no25 = c1453210noK.LIZ;
        AbstractC1446950neE abstractC1446950neE = new AbstractC1446950neE(c1453030no25) { // from class: X.0neO
            public final C1453030no2 LIZJ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0noq
                };
            }

            @Override // X.AbstractC1446950neE
            public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                return C1446980neH.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no25, "scene");
                this.LIZJ = c1453030no25;
            }
        };
        final C1453030no2 c1453030no26 = c1453210noK.LIZ;
        InterfaceC1447060neP interfaceC1447060neP5 = new InterfaceC1447060neP(c1453030no26) { // from class: X.0noT
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0noe
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                ALogger.i("NormalStartLiveTask", "start normal");
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no26, "scene");
                this.LIZ = c1453030no26;
            }
        };
        final C1453030no2 c1453030no27 = c1453210noK.LIZ;
        InterfaceC1447060neP interfaceC1447060neP6 = new InterfaceC1447060neP(c1453030no27) { // from class: X.0noH
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0non
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                InterfaceC638270Oty interfaceC638270OtyLJ;
                Room room;
                String str;
                C1453030no2 c1453030no28 = this.LIZ;
                InterfaceC638270Oty interfaceC638270OtyLJ2 = null;
                if (c1453030no28 == null) {
                    interfaceC638270OtyLJ = null;
                } else {
                    interfaceC638270OtyLJ = c1453030no28.LJ(InterfaceC1449930nj2.class, this);
                }
                InterfaceC1449930nj2 interfaceC1449930nj2 = (InterfaceC1449930nj2) interfaceC638270OtyLJ;
                if (interfaceC1449930nj2 != null && (room = interfaceC1449930nj2.getRoom()) != null) {
                    int iLIZ = this.LIZ.e.LIZ();
                    if (iLIZ != 0) {
                        if (iLIZ != 1) {
                            if (iLIZ != 2) {
                                str = "unknown";
                            } else {
                                str = "rebuild";
                            }
                        } else {
                            str = "single_page";
                        }
                    } else {
                        str = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    C1453030no2 c1453030no29 = this.LIZ;
                    if (c1453030no29 != null) {
                        interfaceC638270OtyLJ2 = c1453030no29.LJ(StreamFragmentManagerService.class, this);
                    }
                    StreamFragmentManagerService streamFragmentManagerService = (StreamFragmentManagerService) interfaceC638270OtyLJ2;
                    if (streamFragmentManagerService != null) {
                        streamFragmentManagerService.LIZIZ(room, str);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no27, "scene");
                this.LIZ = c1453030no27;
            }
        };
        final C1453030no2 c1453030no28 = c1453210noK.LIZ;
        InterfaceC1447060neP interfaceC1447060neP7 = new InterfaceC1447060neP(c1453030no28) { // from class: X.0noG
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0nop
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                InterfaceC638270Oty interfaceC638270OtyLJ;
                InterfaceC638270Oty interfaceC638270OtyLJ2;
                String str = ((C1453160noF) this.LIZ.LIZJ()).LJIIIIZZ;
                StreamUrlExtra streamUrlExtra = ((C1453160noF) this.LIZ.LIZJ()).LJII;
                LiveMode liveMode = ((C1453160noF) this.LIZ.LIZJ()).LJIIIZ;
                InterfaceC638270Oty interfaceC638270OtyLJ3 = null;
                if (C0QJR.LIZ.getValue().booleanValue()) {
                    C1453030no2 c1453030no29 = this.LIZ;
                    if (c1453030no29 == null) {
                        interfaceC638270OtyLJ2 = null;
                    } else {
                        interfaceC638270OtyLJ2 = c1453030no29.LJ(InterfaceC1449930nj2.class, this);
                    }
                    InterfaceC1449930nj2 interfaceC1449930nj2 = (InterfaceC1449930nj2) interfaceC638270OtyLJ2;
                    if (interfaceC1449930nj2 != null) {
                        interfaceC1449930nj2.jg(true);
                    }
                }
                C1453030no2 c1453030no210 = this.LIZ;
                if (c1453030no210 == null) {
                    interfaceC638270OtyLJ = null;
                } else {
                    interfaceC638270OtyLJ = c1453030no210.LJ(StreamFragmentManagerService.class, this);
                }
                StreamFragmentManagerService streamFragmentManagerService = (StreamFragmentManagerService) interfaceC638270OtyLJ;
                if (!StringUtils.isEmpty(str) && ((liveMode == LiveMode.VIDEO || liveMode == LiveMode.MEDIA) && streamFragmentManagerService != null)) {
                    streamFragmentManagerService.LIZJ(streamUrlExtra, str, "init_with_sdk_params");
                }
                C1453030no2 c1453030no211 = this.LIZ;
                if (c1453030no211 != null) {
                    interfaceC638270OtyLJ3 = c1453030no211.LJ(C1453610noy.class, this);
                }
                C1453610noy c1453610noy = (C1453610noy) interfaceC638270OtyLJ3;
                if (c1453610noy != null) {
                    c1453610noy.LIZIZ(false);
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no28, "scene");
                this.LIZ = c1453030no28;
            }
        };
        SinglePageRoomEventListenTask singlePageRoomEventListenTask = new SinglePageRoomEventListenTask(c1453210noK.LIZ);
        final C1453030no2 c1453030no29 = c1453210noK.LIZ;
        InterfaceC1447060neP interfaceC1447060neP8 = new InterfaceC1447060neP(c1453030no29) { // from class: X.0noQ
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0nom
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                InterfaceC638270Oty interfaceC638270OtyLJ;
                C1453030no2 c1453030no210 = this.LIZ;
                if (c1453030no210 == null) {
                    interfaceC638270OtyLJ = null;
                } else {
                    interfaceC638270OtyLJ = c1453030no210.LJ(InterfaceC1453990npa.class, this);
                }
                InterfaceC1453990npa interfaceC1453990npa = (InterfaceC1453990npa) interfaceC638270OtyLJ;
                if (interfaceC1453990npa != null) {
                    interfaceC1453990npa.ll();
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no29, "scene");
                this.LIZ = c1453030no29;
            }
        };
        final C1453030no2 c1453030no210 = c1453210noK.LIZ;
        InterfaceC1447060neP interfaceC1447060neP9 = new InterfaceC1447060neP(c1453030no210) { // from class: X.0noN
            public final C1453030no2 LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1453310noU() { // from class: X.0nol
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                InterfaceC638270Oty interfaceC638270OtyLJ;
                C1453030no2 c1453030no211 = this.LIZ;
                if (c1453030no211 == null) {
                    interfaceC638270OtyLJ = null;
                } else {
                    interfaceC638270OtyLJ = c1453030no211.LJ(InterfaceC1452980nnx.class, this);
                }
                InterfaceC1452980nnx interfaceC1452980nnx = (InterfaceC1452980nnx) interfaceC638270OtyLJ;
                if (interfaceC1452980nnx != null) {
                    interfaceC1452980nnx.m0();
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1453030no210, "scene");
                this.LIZ = c1453030no210;
            }
        };
        final C1453030no2 c1453030no211 = c1453210noK.LIZ;
        C1446720ndr c1446720ndr = new C1446720ndr(c1453030no211) { // from class: X.0noS
            public final C1453030no2 LJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C1453560not.LIZ);
                Intrinsics.checkNotNullParameter(c1453030no211, "scene");
                this.LJ = c1453030no211;
            }
        };
        final C1453030no2 c1453030no212 = c1453210noK.LIZ;
        C1446720ndr c1446720ndr2 = new C1446720ndr(c1453030no212) { // from class: X.0noX
            public final C1453030no2 LJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C1453440noh.LIZ);
                Intrinsics.checkNotNullParameter(c1453030no212, "scene");
                this.LJ = c1453030no212;
            }
        };
        final C1453030no2 c1453030no213 = c1453210noK.LIZ;
        C1446720ndr c1446720ndr3 = new C1446720ndr(c1453030no213) { // from class: X.0noY
            public final C1453030no2 LJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C1453540nor.LIZ);
                Intrinsics.checkNotNullParameter(c1453030no213, "scene");
                this.LJ = c1453030no213;
            }
        };
        final C1453030no2 c1453030no214 = c1453210noK.LIZ;
        C1446720ndr c1446720ndr4 = new C1446720ndr(c1453030no214) { // from class: X.0noW
            public final C1453030no2 LJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C1453420nof.LIZ);
                Intrinsics.checkNotNullParameter(c1453030no214, "scene");
                this.LJ = c1453030no214;
            }
        };
        arrayList.add(interfaceC1447060neP);
        C1453210noK.LIZ(interfaceC1447060neP2, map, interfaceC1447060neP);
        arrayList.add(interfaceC1447060neP2);
        C1453210noK.LIZ(interfaceC1447060neP3, map, interfaceC1447060neP);
        arrayList.add(interfaceC1447060neP3);
        C1453210noK.LIZ(c1446720ndr, map, interfaceC1447060neP);
        arrayList.add(c1446720ndr);
        C1453210noK.LIZ(interfaceC1447060neP4, map, interfaceC1447060neP3, c1446720ndr);
        arrayList.add(interfaceC1447060neP4);
        C1453210noK.LIZ(c1446720ndr2, map, c1446720ndr);
        arrayList.add(c1446720ndr2);
        int iLIZ = c1453210noK.LIZ.e.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchMode = ");
        sb.append(iLIZ);
        ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                C1453210noK.LIZ(interfaceC1447060neP5, map, c1446720ndr);
                arrayList.add(interfaceC1447060neP5);
                C1453210noK.LIZ(interfaceC1447060neP6, map, interfaceC1447060neP5);
                arrayList.add(interfaceC1447060neP6);
            } else {
                C1453210noK.LIZ(rebuildLiveTask, map, c1446720ndr);
                arrayList.add(rebuildLiveTask);
                C1453210noK.LIZ(interfaceC1447060neP6, map, rebuildLiveTask);
                arrayList.add(interfaceC1447060neP6);
            }
        } else {
            C1453210noK.LIZ(abstractC1446950neE, map, c1446720ndr);
            arrayList.add(abstractC1446950neE);
            C1453210noK.LIZ(interfaceC1447060neP7, map, abstractC1446950neE);
            arrayList.add(interfaceC1447060neP7);
            C1453210noK.LIZ(singlePageRoomEventListenTask, map, abstractC1446950neE);
            arrayList.add(singlePageRoomEventListenTask);
        }
        C1453210noK.LIZ(c1446720ndr3, map, interfaceC1447060neP);
        arrayList.add(c1446720ndr3);
        C1453210noK.LIZ(interfaceC1447060neP8, map, c1446720ndr3, c1446720ndr2);
        arrayList.add(interfaceC1447060neP8);
        C1453210noK.LIZ(c1446720ndr4, map, interfaceC1447060neP8);
        arrayList.add(c1446720ndr4);
        C1453210noK.LIZ(interfaceC1447060neP9, map, c1446720ndr4);
        arrayList.add(interfaceC1447060neP9);
        this.b.LIZJ(arrayList, map);
    }

    public ShellPageCorePathWayManager(C1453030no2 broadcastStreamScene) {
        Intrinsics.checkNotNullParameter(broadcastStreamScene, "broadcastStreamScene");
        this.a = broadcastStreamScene;
        this.b = new C1447020neL("ShellPageCreate");
        this.c = new C1447020neL("ShellPageResume");
        this.d = new C1447020neL("ShellPageDestroy");
    }

    @Override // X.C0QKC, X.C0QKA
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1453560not taskName = C1453560not.LIZ;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.b.LJII(taskName);
    }
}
