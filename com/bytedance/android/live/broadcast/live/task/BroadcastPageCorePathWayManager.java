package com.bytedance.android.live.broadcast.live.task;

import X.AbstractC783390UhS;
import X.C0PH9;
import X.C0QK6;
import X.C0QKC;
import X.C0QKE;
import X.C0QKJ;
import X.C1446720ndr;
import X.C1447020neL;
import X.C2405481IzP;
import X.C2405531IzU;
import X.InterfaceC1447060neP;
import com.bytedance.android.live.broadcast.corepath.TaskLevel;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BroadcastPageCorePathWayManager extends C0QKC implements C0QKE {
    public final C0QK6 a;
    public final C1447020neL b;

    @Override // X.C0QKA
    public final void onDestroy() {
        ArrayList arrayList = new ArrayList();
        final ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 17);
        arrayList.add(new InterfaceC1447060neP(aLambdaS846S0100000_15) { // from class: X.0QKZ
            public final Function0<Unit> LIZ;

            @Override // X.InterfaceC1447060neP
            public final void run() {
            }

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC2405491IzQ() { // from class: X.1IzO
                    {
                        TaskLevel taskLevel = TaskLevel.System;
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS846S0100000_15, "function");
                this.LIZ = aLambdaS846S0100000_15;
            }
        });
        this.b.LIZJ(arrayList, null);
    }

    @Override // X.C0QKA
    public final void onCreate() {
        final C0QKJ c0qkj = this.a.i;
        ArrayList arrayList = new ArrayList();
        HashMap<InterfaceC1447060neP, ArrayList<AbstractC783390UhS>> map = new HashMap<>();
        arrayList.add(new InterfaceC1447060neP() { // from class: X.0QKW
            @Override // X.InterfaceC1447060neP
            public final void run() {
            }

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return C2405481IzP.LIZ;
            }
        });
        C1446720ndr c1446720ndr = new C1446720ndr() { // from class: X.0QKX
            {
                C2405521IzT c2405521IzT = C2405521IzT.LIZ;
            }
        };
        C2405481IzP c2405481IzP = C2405481IzP.LIZ;
        LJIIIIZZ(c1446720ndr, map, c2405481IzP);
        arrayList.add(c1446720ndr);
        InterfaceC1447060neP interfaceC1447060neP = new InterfaceC1447060neP(c0qkj) { // from class: X.0QKO
            public final C0QKJ LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC2405491IzQ() { // from class: X.1IzR
                    {
                        TaskLevel taskLevel = TaskLevel.System;
                    }
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                C0QKJ c0qkj2 = this.LIZ;
                c0qkj2.getClass();
                LiveBroadcastBaseMonitor.LIZIZ(LiveMode.VIDEO, "create_preview_widget", false);
                ArrayList<C0QKS<? extends Widget>> arrayList2 = C672580QJp.LIZ;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator<C0QKS<? extends Widget>> it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new C0QKQ(it.next()));
                }
                Iterator it2 = CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) C672580QJp.LIZIZ).iterator();
                while (it2.hasNext()) {
                    c0qkj2.LJIIIIZZ((C0QKM) it2.next());
                }
            }

            {
                Intrinsics.checkNotNullParameter(c0qkj, "componentSystem");
                this.LIZ = c0qkj;
            }
        };
        LJIIIIZZ(interfaceC1447060neP, map, c1446720ndr.LIZJ);
        arrayList.add(interfaceC1447060neP);
        C1446720ndr c1446720ndr2 = new C1446720ndr() { // from class: X.0QKY
            {
                C2405531IzU c2405531IzU = C2405531IzU.LIZ;
            }
        };
        LJIIIIZZ(c1446720ndr2, map, c2405481IzP);
        arrayList.add(c1446720ndr2);
        InterfaceC1447060neP interfaceC1447060neP2 = new InterfaceC1447060neP(c0qkj) { // from class: X.0QKP
            public final C0QKJ LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC2405491IzQ() { // from class: X.1IzS
                    {
                        TaskLevel taskLevel = TaskLevel.System;
                    }
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                C0QKJ c0qkj2 = this.LIZ;
                c0qkj2.getClass();
                ArrayList<C0QKS<? extends Widget>> arrayList2 = C672580QJp.LIZJ;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator<C0QKS<? extends Widget>> it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new C0QKQ(it.next()));
                }
                Iterator it2 = CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) C672580QJp.LIZLLL).iterator();
                while (it2.hasNext()) {
                    c0qkj2.LJIIIIZZ((C0QKM) it2.next());
                }
            }

            {
                Intrinsics.checkNotNullParameter(c0qkj, "componentSystem");
                this.LIZ = c0qkj;
            }
        };
        LJIIIIZZ(interfaceC1447060neP2, map, c1446720ndr.LIZJ);
        LJIIIIZZ(interfaceC1447060neP2, map, c1446720ndr2.LIZJ);
        arrayList.add(interfaceC1447060neP2);
        this.b.LIZJ(arrayList, map);
    }

    public BroadcastPageCorePathWayManager(C0QK6 broadcastStreamScene) {
        Intrinsics.checkNotNullParameter(broadcastStreamScene, "broadcastStreamScene");
        this.a = broadcastStreamScene;
        this.b = new C1447020neL("BroadcastStreamTaskExecutor");
    }

    @Override // X.C0QKE
    public final void LJJLIIIJJIZ(C0PH9 room) {
        Intrinsics.checkNotNullParameter(room, "room");
        C2405531IzU taskName = C2405531IzU.LIZ;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.b.LJII(taskName);
    }

    public static void LJIIIIZZ(InterfaceC1447060neP interfaceC1447060neP, HashMap map, AbstractC783390UhS... abstractC783390UhSArr) {
        ArrayList arrayList = (ArrayList) map.get(interfaceC1447060neP);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (AbstractC783390UhS abstractC783390UhS : abstractC783390UhSArr) {
            arrayList.add(abstractC783390UhS);
        }
        map.put(interfaceC1447060neP, arrayList);
    }
}
