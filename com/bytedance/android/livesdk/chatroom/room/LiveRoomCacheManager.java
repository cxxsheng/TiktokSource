package com.bytedance.android.livesdk.chatroom.room;

import X.C0BC4;
import X.C0BC5;
import X.C280530AsK;
import X.C284470Ayg;
import X.InterfaceC1154804Wx;
import com.bytedance.android.livesdk.utils.LimitedSizeHashMap;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveRoomCacheManager implements InterfaceC1154804Wx {
    public static final Lazy<LiveRoomCacheManager> LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS302S0000000_6.get$arr$(231));
    public final long LIZ = C284470Ayg.LJFF().LJ();
    public final C0BC5 LIZIZ;
    public final LimitedSizeHashMap LIZJ;

    public LiveRoomCacheManager() {
        if (C0BC5.LIZIZ == null) {
            synchronized (C0BC5.class) {
                if (C0BC5.LIZIZ == null) {
                    C0BC5.LIZIZ = new C0BC5();
                }
            }
        }
        C0BC5 c0bc5 = C0BC5.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(c0bc5, "getInstance(...)");
        this.LIZIZ = c0bc5;
        this.LIZJ = new LimitedSizeHashMap(C284470Ayg.LJFF().LJFF());
    }

    public final void LIZ() {
        Iterator it = this.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            if (System.currentTimeMillis() - ((C0BC4) ((Map.Entry) it.next()).getValue()).LIZ > this.LIZ) {
                it.remove();
            }
        }
    }

    public final void LIZLLL(long j) {
        this.LIZJ.remove(Long.valueOf(j));
    }

    public static boolean LIZJ(Room room) {
        if (room.getOwner() != null && C280530AsK.LIZIZ(room.getOwnerUserIdString()) && !room.hasMicRoomField() && room.roomLayout != 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        if (!LIZJ(room)) {
            return;
        }
        C0BC4 c0bc4 = (C0BC4) this.LIZJ.get(Long.valueOf(room.getId()));
        if (c0bc4 == null) {
            c0bc4 = new C0BC4();
            this.LIZJ.put(Long.valueOf(room.getId()), c0bc4);
        }
        c0bc4.LIZIZ = room;
        c0bc4.LIZ = System.currentTimeMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[PHI: r6
      0x0058: PHI (r6v1 com.bytedance.android.livesdkapi.depend.model.live.Room) = 
      (r6v5 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r6v5 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r6v5 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r6v6 com.bytedance.android.livesdkapi.depend.model.live.Room)
     binds: [B:7:0x0020, B:9:0x0024, B:11:0x0030, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.depend.model.live.Room LIZIZ(long r11) {
        /*
            r10 = this;
            com.bytedance.android.livesdk.utils.LimitedSizeHashMap r1 = r10.LIZJ
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            java.lang.Object r9 = r1.get(r0)
            X.0BC4 r9 = (X.C0BC4) r9
            r5 = 0
            if (r9 == 0) goto L5a
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = r9.LIZIZ
            if (r6 != 0) goto L58
        L13:
            X.0BC5 r8 = r10.LIZIZ
            java.lang.Long r1 = java.lang.Long.valueOf(r11)
            r8.getClass()
            boolean r0 = X.C284470Ayg.LIZJ()
            if (r0 == 0) goto L58
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.LIZ
            if (r0 == 0) goto L58
            long r3 = r0.getId()
            long r1 = r1.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L58
            com.bytedance.android.livesdkapi.depend.model.live.Room r7 = r8.LIZ
            r8.LIZ = r5
        L36:
            if (r9 == 0) goto L4e
            long r0 = r9.LIZ
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            long r1 = r10.LIZ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L4f
            com.bytedance.android.livesdk.utils.LimitedSizeHashMap r1 = r10.LIZJ
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            r1.remove(r0)
        L4e:
            r6 = r7
        L4f:
            if (r6 == 0) goto L5c
            boolean r0 = LIZJ(r6)
            if (r0 == 0) goto L5c
            return r6
        L58:
            r7 = r5
            goto L36
        L5a:
            r6 = r5
            goto L13
        L5c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager.LIZIZ(long):com.bytedance.android.livesdkapi.depend.model.live.Room");
    }
}
