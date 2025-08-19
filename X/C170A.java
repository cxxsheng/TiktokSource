package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;

/* renamed from: X.170A, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170A {
    public static final boolean LIZ(InterfaceC1487320ohL interfaceC1487320ohL) {
        C17G4 roomContext;
        boolean zIsLiveTypeAudio;
        boolean zVh1;
        boolean z;
        IRoomBase iRoomBaseSF0;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        IRoomBase iRoomBaseSF02;
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        if (roomContext != null && (iRoomBaseSF02 = roomContext.sF0()) != null) {
            zIsLiveTypeAudio = iRoomBaseSF02.isLiveTypeAudio();
        } else {
            zIsLiveTypeAudio = false;
            if (roomContext == null) {
                zVh1 = false;
            }
            z = false;
            AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
            anonymousClass1701.getClass();
            if (((Number) AnonymousClass1701.LJJIJLIJ.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[35])).intValue() != 0 || zIsLiveTypeAudio || zVh1 || z) {
                return false;
            }
            return true;
        }
        zVh1 = roomContext.vh1();
        if (roomContext != null && (iRoomBaseSF0 = roomContext.sF0()) != null && (sceneTypeInfo = iRoomBaseSF0.getSceneTypeInfo()) != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) {
            z = true;
        } else {
            z = false;
        }
        AnonymousClass1701 anonymousClass17012 = AnonymousClass1701.LIZ;
        anonymousClass17012.getClass();
        return ((Number) AnonymousClass1701.LJJIJLIJ.getValue(anonymousClass17012, AnonymousClass1701.LIZIZ[35])).intValue() != 0 ? false : false;
    }
}
