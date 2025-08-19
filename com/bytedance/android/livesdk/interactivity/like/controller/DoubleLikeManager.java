package com.bytedance.android.livesdk.interactivity.like.controller;

import X.C1423650n2e;
import X.C1461740o25;
import X.C1579260r5d;
import X.C1597420rYv;
import X.C1608550rqs;
import X.C1608560rqt;
import X.C1608600rqx;
import X.C1651540syD;
import X.C1IT2;
import X.InterfaceC1608350rqY;
import X.InterfaceC1608390rqc;
import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.like.controller.DoubleLikeManager;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DoubleLikeManager extends ViewModel implements InterfaceC1608350rqY {
    public long a;
    public long b;
    public int c;
    public int d;
    public C1597420rYv e;
    public final C1608600rqx f;
    public final List<InterfaceC1608390rqc> g;
    public final Disposable h;
    public boolean i;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        ((ArrayList) this.g).clear();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1608350rqY
    public final void Z71() {
        if (Intrinsics.areEqual(this.f.LIZ.LIZIZ(), C1651540syD.LIZIZ)) {
            this.d++;
        }
    }

    @Override // X.InterfaceC1608350rqY
    public final void Zz0(InterfaceC1608390rqc listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.g).remove(listener);
    }

    @Override // X.InterfaceC1608350rqY
    public final void w80(boolean z) {
        this.i = z;
        if (!z) {
            this.f.LIZ(new C1608560rqt(new C1608550rqs(0L, null, null, null, 30)));
        }
    }

    public final void Yk1(C1608550rqs c1608550rqs) {
        if (c1608550rqs.LIZJ != null && (!r0.isEmpty())) {
            Iterator<InterfaceC1608390rqc> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().LJIIIZ(this, c1608550rqs.LIZJ);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0rqr] */
    public DoubleLikeManager(MiddlewareRoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.a = -1L;
        this.b = -1L;
        this.g = new ArrayList();
        this.i = true;
        this.f = new C1608600rqx(new C1IT2() { // from class: X.0rqr
            @Override // X.C1IT2
            public final void LIZ(C1608550rqs info) {
                long j;
                Intrinsics.checkNotNullParameter(info, "info");
                DoubleLikeManager doubleLikeManager = this.LIZ;
                C1597420rYv c1597420rYv = doubleLikeManager.e;
                long j2 = 0;
                if (c1597420rYv != null) {
                    j = c1597420rYv.LIZJ;
                } else {
                    j = 0;
                }
                C1597420rYv c1597420rYv2 = info.LIZIZ;
                if (c1597420rYv2 != null) {
                    j2 = c1597420rYv2.LIZJ;
                }
                if (j < j2) {
                    doubleLikeManager.e = c1597420rYv2;
                    Iterator it = ((ArrayList) doubleLikeManager.g).iterator();
                    while (it.hasNext()) {
                        InterfaceC1608390rqc interfaceC1608390rqc = (InterfaceC1608390rqc) it.next();
                        C1597420rYv c1597420rYv3 = info.LIZIZ;
                        if (c1597420rYv3 != null) {
                            interfaceC1608390rqc.LJIIIIZZ(doubleLikeManager, c1597420rYv3);
                        }
                    }
                }
                this.LIZ.Yk1(info);
            }

            @Override // X.C1IT2
            public final void LIZIZ(C1608550rqs info) {
                Intrinsics.checkNotNullParameter(info, "info");
                DoubleLikeManager doubleLikeManager = this.LIZ;
                Iterator it = ((ArrayList) doubleLikeManager.g).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1608390rqc) it.next()).LIZ(doubleLikeManager, doubleLikeManager.d);
                }
            }

            @Override // X.C1IT2
            public final void LIZJ(C1608550rqs info) {
                Intrinsics.checkNotNullParameter(info, "info");
                DoubleLikeManager doubleLikeManager = this.LIZ;
                doubleLikeManager.getClass();
                if (info.LIZLLL != null && info.LJ != null) {
                    Iterator it = ((ArrayList) doubleLikeManager.g).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1608390rqc) it.next()).LJII(doubleLikeManager, doubleLikeManager.d, doubleLikeManager.c, info.LIZLLL, info.LJ);
                    }
                }
                DoubleLikeManager doubleLikeManager2 = this.LIZ;
                doubleLikeManager2.c = 0;
                doubleLikeManager2.d = 0;
            }

            @Override // X.C1IT2
            public final void LIZLLL(C1608550rqs info) {
                Intrinsics.checkNotNullParameter(info, "info");
                DoubleLikeManager doubleLikeManager = this.LIZ;
                doubleLikeManager.e = info.LIZIZ;
                Iterator it = ((ArrayList) doubleLikeManager.g).iterator();
                while (it.hasNext()) {
                    InterfaceC1608390rqc interfaceC1608390rqc = (InterfaceC1608390rqc) it.next();
                    C1597420rYv c1597420rYv = info.LIZIZ;
                    if (c1597420rYv != null) {
                        interfaceC1608390rqc.LJIIJJI(doubleLikeManager, c1597420rYv);
                    }
                }
                this.LIZ.Yk1(info);
            }
        });
        C1423650n2e c1423650n2e = (C1423650n2e) C1579260r5d.LIZ(C1461740o25.LJFF(roomContext.getRoom().getValue().getRoomId(), roomContext), AFLambdaS328S0000000_30.get$arr$(395));
        this.h = ((WRDSSettingItem) c1423650n2e.c.LIZ(c1423650n2e, C1423650n2e.d[0])).LJFF.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 780), 353));
    }

    @Override // X.InterfaceC1608350rqY
    public final void TZ(int i, boolean z) {
        if (z) {
            this.c += i;
        }
    }

    @Override // X.InterfaceC1608350rqY
    public final void cV0(InterfaceC1608390rqc listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.g).contains(listener)) {
            ((ArrayList) this.g).add(listener);
            if (z) {
                if (Intrinsics.areEqual(this.f.LIZ.LIZIZ(), C1651540syD.LIZIZ)) {
                    C1597420rYv c1597420rYv = this.e;
                    if (c1597420rYv != null) {
                        listener.LJIIJJI(this, c1597420rYv);
                        return;
                    }
                    return;
                }
                listener.LIZ(this, this.d);
            }
        }
    }
}
