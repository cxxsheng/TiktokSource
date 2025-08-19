package com.bytedance.android.live.broadcast.utils;

import X.C1445830ncQ;
import com.bytedance.android.live.broadcast.api.gamepromote.IGameRoomSaveState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class GameRoomSaveStateImpl implements IGameRoomSaveState {
    public static volatile GameRoomSaveStateImpl d;
    public long a;
    public C1445830ncQ b;
    public Boolean c;

    public static GameRoomSaveStateImpl LIZIZ() {
        if (d == null) {
            synchronized (GameRoomSaveStateImpl.class) {
                if (d == null) {
                    d = new GameRoomSaveStateImpl();
                }
            }
        }
        return d;
    }

    @Override // com.bytedance.android.live.broadcast.api.gamepromote.IGameRoomSaveState
    public final C1445830ncQ LJJLIIIJ() {
        return this.b;
    }

    @Override // com.bytedance.android.live.broadcast.api.gamepromote.IGameRoomSaveState
    public final void LJLL(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.b = room.gameCategoryInfo;
    }

    @Override // com.bytedance.android.live.broadcast.api.gamepromote.IGameRoomSaveState
    public final void E(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.a = room.getRoomId();
        this.b = room.gameCategoryInfo;
        this.c = Boolean.valueOf(room.isDouPlusPromotion);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    @Override // com.bytedance.android.live.broadcast.api.gamepromote.IGameRoomSaveState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H0(com.bytedance.android.livesdkapi.depend.model.live.Room r6) {
        /*
            r5 = this;
            java.lang.String r0 = "room"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            long r3 = r6.getId()
            long r1 = r5.a
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            java.lang.String r3 = ""
            if (r0 != 0) goto L3e
            X.0ncQ r0 = r5.b
            if (r0 == 0) goto L3e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.LIZJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L3e
            X.0ncQ r1 = r5.b
        L24:
            r6.gameCategoryInfo = r1
            long r3 = r6.getId()
            long r1 = r5.a
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L3c
            java.lang.Boolean r0 = r5.c
            if (r0 == 0) goto L3c
            boolean r0 = r0.booleanValue()
        L38:
            r6.setDouPlusPromotion(r0)
            return
        L3c:
            r0 = 0
            goto L38
        L3e:
            com.bytedance.android.live.broadcast.api.model.CategoryNode r2 = new com.bytedance.android.live.broadcast.api.model.CategoryNode
            r2.<init>()
            X.0ncQ r1 = new X.0ncQ
            r1.<init>()
            java.lang.String r0 = r2.title
            if (r0 != 0) goto L4e
            java.lang.String r0 = "横屏手游"
        L4e:
            r1.LJI(r0)
            r1.LJFF(r3)
            java.lang.String r0 = r2.unChooseMsg
            r1.LJII(r0)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.GameRoomSaveStateImpl.H0(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }
}
