package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C0PMQ;
import X.C20895016iv;
import X.C20900316jm;
import X.C20971216vD;
import X.C643490P5s;
import X.InterfaceC20883616h5;
import X.InterfaceC20895316iy;
import com.bytedance.android.livesdk.link.model.ILinkMicSignalMessage;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleRoomStateComponent$attach$1 extends FunctionReferenceImpl implements Function1<ILinkMicSignalMessage, Unit> {
    public DoubleRoomStateComponent$attach$1(Object obj) {
        super(1, obj, DoubleRoomStateComponent.class, "onLinkMicSignalMsg", "onLinkMicSignalMsg(Lcom/bytedance/android/livesdk/link/model/ILinkMicSignalMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ILinkMicSignalMessage iLinkMicSignalMessage) {
        invoke2(iLinkMicSignalMessage);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ILinkMicSignalMessage p0) {
        String strLIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        DoubleRoomStateComponent doubleRoomStateComponent = (DoubleRoomStateComponent) this.receiver;
        doubleRoomStateComponent.getClass();
        C20895016iv c20895016ivLIZ = C0PMQ.LIZ(p0);
        if (c20895016ivLIZ != null) {
            String strLIZJ = c20895016ivLIZ.LIZJ();
            InterfaceC20895316iy interfaceC20895316iyQ51 = doubleRoomStateComponent.a.q51();
            if (interfaceC20895316iyQ51 != null) {
                strLIZ = interfaceC20895316iyQ51.LIZ();
            } else {
                strLIZ = null;
            }
            if (!Intrinsics.areEqual(strLIZJ, strLIZ)) {
                return;
            }
            switch (c20895016ivLIZ.LIZLLL()) {
                case 100101:
                case 100102:
                case 100103:
                    switch (c20895016ivLIZ.LIZLLL()) {
                        case 100101:
                            C643490P5s c643490P5s = IRegion.Status.Companion;
                            break;
                        case 100102:
                            C643490P5s c643490P5s2 = IRegion.Status.Companion;
                            break;
                        case 100103:
                            C643490P5s c643490P5s3 = IRegion.Status.Companion;
                            break;
                        default:
                            C643490P5s c643490P5s4 = IRegion.Status.Companion;
                            break;
                    }
                    InterfaceC20883616h5 interfaceC20883616h5Ji = doubleRoomStateComponent.a.ji();
                    String strLIZJ2 = C20900316jm.LJJLIIIIJ(doubleRoomStateComponent).LIZJ();
                    String str = "";
                    if (strLIZJ2 == null) {
                        strLIZJ2 = "";
                    }
                    boolean z2 = true;
                    if (c20895016ivLIZ.LIZLLL() == 100102) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC20883616h5Ji.setStatus(strLIZJ2, z);
                    C20971216vD c20971216vD = doubleRoomStateComponent.b;
                    String strLIZJ3 = C20900316jm.LJJLIIIIJ(doubleRoomStateComponent).LIZJ();
                    if (strLIZJ3 != null) {
                        str = strLIZJ3;
                    }
                    if (c20895016ivLIZ.LIZLLL() != 100102) {
                        z2 = false;
                    }
                    c20971216vD.LJJJIL(str, z2);
                    doubleRoomStateComponent.b.LJJII();
                    break;
            }
        }
    }
}
