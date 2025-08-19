package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C1641050shI;
import X.C20888716hu;
import X.C20894316io;
import X.C20900316jm;
import X.C20953616sN;
import X.C20954916sa;
import X.C20971516vG;
import X.C20977616wF;
import X.C21000716zy;
import X.C21041417Fp;
import X.C21041517Fq;
import android.graphics.RectF;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleRoomStateComponent$attach$5 extends FunctionReferenceImpl implements Function1<C20977616wF, Unit> {
    public DoubleRoomStateComponent$attach$5(Object obj) {
        super(1, obj, DoubleRoomStateComponent.class, "onLayoutStatusChange", "onLayoutStatusChange(Lcom/bytedance/android/live/revlink/impl/multianchor/model/LayoutStatus;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20977616wF c20977616wF) {
        invoke2(c20977616wF);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20977616wF c20977616wF) {
        boolean zLIZ;
        C20888716hu c20888716huLIZLLL;
        Object next;
        int i;
        DoubleRoomStateComponent doubleRoomStateComponent = (DoubleRoomStateComponent) this.receiver;
        doubleRoomStateComponent.getClass();
        if (c20977616wF != null) {
            List<C20971516vG> list = c20977616wF.LIZ;
            int i2 = 0;
            if (list != null && list.size() >= 2) {
                int iLIZIZ = ((int) c20977616wF.LIZIZ.bottom) + C1641050shI.LIZIZ(48);
                if (doubleRoomStateComponent.e.isEngineOn()) {
                    zLIZ = doubleRoomStateComponent.e.LJIILIIL();
                } else {
                    zLIZ = C20894316io.LIZ((IRoom) doubleRoomStateComponent.g.getRoomContext().sF0());
                }
                Object obj = null;
                if (C21000716zy.LIZ.LJFF()) {
                    C20900316jm.LJJIII(doubleRoomStateComponent).getClass();
                    c20888716huLIZLLL = C20953616sN.LIZLLL();
                    C20954916sa c20954916sa = c20977616wF.LJFF;
                    if (c20954916sa != null) {
                        i = c20954916sa.LIZIZ;
                    } else {
                        i = 0;
                    }
                    c20888716huLIZLLL.LIZLLL = i;
                } else {
                    c20888716huLIZLLL = null;
                }
                C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(0, Integer.valueOf(iLIZIZ), zLIZ, false, false, true, ((int) c20977616wF.LIZIZ.bottom) + C1641050shI.LIZIZ(48), false, false, c20888716huLIZLLL, 564);
                doubleRoomStateComponent.a.y().cm0().setValue(c21041517FqLIZ);
                doubleRoomStateComponent.a.LLJJIJIL().Lo(c21041517FqLIZ);
                RectF rectF = c20977616wF.LIZIZ;
                List<C20971516vG> list2 = c20977616wF.LIZ;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C20971516vG) next).LIZIZ, doubleRoomStateComponent.a.Y5())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C20971516vG c20971516vG = (C20971516vG) next;
                    if (c20971516vG != null) {
                        int i3 = c20971516vG.LJFF;
                        Iterator<T> it2 = c20977616wF.LIZ.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (Intrinsics.areEqual(((C20971516vG) next2).LIZIZ, C20900316jm.LJJLIIIIJ(doubleRoomStateComponent).LIZLLL())) {
                                obj = next2;
                                break;
                            }
                        }
                        C20971516vG c20971516vG2 = (C20971516vG) obj;
                        if (c20971516vG2 != null) {
                            i2 = c20971516vG2.LJFF;
                        }
                        C20900316jm.LJLI(doubleRoomStateComponent).LIZIZ((int) (rectF.width() / 2), i3, i2, (int) rectF.left, (int) rectF.top);
                    }
                }
            }
        }
    }
}
