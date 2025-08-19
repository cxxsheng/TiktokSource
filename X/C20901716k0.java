package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;

/* renamed from: X.16k0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20901716k0 {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;

    public final boolean LIZIZ() {
        IRoomBase iRoomBaseSF0;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        if (iRoomBaseSF0 == null || (sceneTypeInfo = iRoomBaseSF0.getSceneTypeInfo()) == null || sceneTypeInfo.isLandscapeVerticalRoom() != 1) {
            return false;
        }
        return true;
    }

    public final boolean LIZ(int i) {
        InterfaceC20912116lg interfaceC20912116lgU1;
        AbstractC20930516oe abstractC20930516oeOv0;
        C20902216k5 c20902216k5A2;
        InterfaceC20912116lg interfaceC20912116lgU12;
        AbstractC20930516oe abstractC20930516oeOv02;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        InterfaceC20912116lg interfaceC20912116lgU13;
        AbstractC20930516oe abstractC20930516oeOv03;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20902216k5 c20902216k5A22;
        if (C20864816e3.LIZ()) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
            if (interfaceC20901816k12 != null && (interfaceC20912116lgU13 = interfaceC20901816k12.U1()) != null && (abstractC20930516oeOv03 = interfaceC20912116lgU13.Ov0()) != null && abstractC20930516oeOv03.LIZIZ() && ((interfaceC20901816k1 = this.LIZIZ) == null || (c20902216k5A22 = interfaceC20901816k1.A2()) == null || !c20902216k5A22.LIZLLL())) {
                return C20952016s7.LIZ.LIZ(LIZIZ());
            }
        } else {
            InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
            if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null && iRoomBaseSF0.isLiveTypeAudio()) {
                return false;
            }
            if (i == 1) {
                InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
                if (interfaceC20901816k13 != null && (interfaceC20912116lgU12 = interfaceC20901816k13.U1()) != null && (abstractC20930516oeOv02 = interfaceC20912116lgU12.Ov0()) != null && (abstractC20930516oeOv02 instanceof C20959416tJ)) {
                    return C20952016s7.LIZ.LIZ(LIZIZ());
                }
            } else {
                InterfaceC20901816k1 interfaceC20901816k14 = this.LIZIZ;
                if (interfaceC20901816k14 != null && (interfaceC20912116lgU1 = interfaceC20901816k14.U1()) != null && (abstractC20930516oeOv0 = interfaceC20912116lgU1.Ov0()) != null && abstractC20930516oeOv0.LIZIZ()) {
                    InterfaceC20901816k1 interfaceC20901816k15 = this.LIZIZ;
                    if (interfaceC20901816k15 != null && (c20902216k5A2 = interfaceC20901816k15.A2()) != null && c20902216k5A2.LIZLLL()) {
                        return false;
                    }
                    return C20952016s7.LIZ.LIZ(LIZIZ());
                }
            }
        }
        return false;
    }

    public C20901716k0(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = c20900616jp;
    }
}
