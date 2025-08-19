package X;

import com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.utils.GlobalHandler;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916350ZqQ implements IAppBehaviorLogManager {
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static boolean LJIIL;
    public static long LJIILJJIL;
    public static boolean LJIILL;
    public static final C916350ZqQ LIZ = new C916350ZqQ();
    public static final Set<Long> LIZIZ = new HashSet();
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static String LJ = "";
    public static boolean LJFF = true;
    public static long LJIIJ = -1;
    public static final Map<String, String> LJIIJJI = new LinkedHashMap();
    public static boolean LJIILIIL = true;

    @Override // com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager
    public final IAppBehaviorLogManager getInstance() {
        return this;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager
    public final long getUpdatePreviewTime() {
        boolean z = LJIILL;
        LJIILL = false;
        if (z) {
            return LJI;
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager
    public final void addParam(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJIIJJI;
        linkedHashMap.clear();
        linkedHashMap.putAll(map);
        LJIIL = true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager
    public final void onExitRoom(long j) {
        ((HashSet) LIZIZ).remove(Long.valueOf(j));
        boolean z = false;
        if (Intrinsics.areEqual(LJ, "click")) {
            String str = LIZJ;
            String str2 = LIZLLL;
            if ((Intrinsics.areEqual(str, "homepage_hot") || Intrinsics.areEqual(str, "homepage_follow")) && Intrinsics.areEqual(str2, "live_cell") && !LJFF) {
                z = true;
            }
        }
        LJIILL = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    @Override // com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAppBackground(boolean r13) {
        /*
            r12 = this;
            com.bytedance.android.livesdk.rxbus.RxBus r2 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            com.bytedance.android.livesdk.chatroom.event.AppLifecycleEvent r1 = new com.bytedance.android.livesdk.chatroom.event.AppLifecycleEvent
            r7 = 2
            r11 = 1
            if (r13 == 0) goto Lad
            r0 = 1
        Lb:
            r1.<init>(r0)
            r2.LIZ(r1)
            com.bytedance.android.livesdk.config.LIVE_SESSION_LOG2 r0 = com.bytedance.android.livesdk.config.LIVE_SESSION_LOG2.INSTANCE
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L9f
            java.util.Set<java.lang.Long> r0 = X.C916350ZqQ.LIZIZ
            java.util.HashSet r0 = (java.util.HashSet) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L9f
            r10 = 0
            if (r13 == 0) goto La6
            boolean r0 = X.C916350ZqQ.LJFF
            if (r0 == 0) goto La3
            java.lang.String r1 = X.C916350ZqQ.LJ
            java.lang.String r0 = "click"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La0
            java.lang.String r2 = X.C916350ZqQ.LIZJ
            java.lang.String r1 = X.C916350ZqQ.LIZLLL
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L50
            java.lang.String r0 = "homepage_follow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto La0
        L50:
            java.lang.String r0 = "live_cell"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La0
            long r8 = X.C916350ZqQ.LJII
        L5a:
            boolean r0 = X.C916350ZqQ.LJIILIIL
            if (r0 == 0) goto Lb0
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r8
            long r0 = X.C916350ZqQ.LJIIIZ
            long r3 = r3 - r0
            r5 = 0
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 <= 0) goto L7b
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 < 0) goto L7b
            java.util.Map<java.lang.String, java.lang.String> r2 = X.C916350ZqQ.LJIIJJI
            java.lang.String r1 = "watch_duration"
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.put(r1, r0)
        L7b:
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r4 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.util.Map<java.lang.String, java.lang.String> r3 = X.C916350ZqQ.LJIIJJI
            java.lang.Object[] r2 = new java.lang.Object[r7]
            X.0Aj3 r1 = new X.0Aj3
            r1.<init>()
            java.lang.String r0 = X.C916350ZqQ.LJ
            r1.LJI = r0
            r2[r10] = r1
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            r2[r11] = r0
            java.lang.String r0 = "session_terminate_live_v2"
            r4.sendLog(r0, r3, r2)
            r0 = -1
            X.C916350ZqQ.LJIIJ = r0
            X.C916350ZqQ.LJIIIZ = r5
        L9d:
            X.C916350ZqQ.LJFF = r10
        L9f:
            return
        La0:
            long r8 = X.C916350ZqQ.LJIIIIZZ
            goto L5a
        La3:
            long r8 = X.C916350ZqQ.LJI
            goto L5a
        La6:
            long r0 = java.lang.System.currentTimeMillis()
            X.C916350ZqQ.LJI = r0
            goto L9d
        Lad:
            r0 = 2
            goto Lb
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C916350ZqQ.onAppBackground(boolean):void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager
    public final void notifyPreviewOrVideoHeadSelected(boolean z, long j) {
        if (z) {
            LJII = j;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager
    public final void notifyPauseOrResumeDuration(boolean z, long j) {
        if (z) {
            LJIIJ = System.currentTimeMillis();
            GlobalHandler.getMainHandler().postDelayed(new Runnable() { // from class: X.0ZqR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C916350ZqQ.LJIILIIL = false;
                }
            }, 800L);
            return;
        }
        LJI = System.currentTimeMillis();
        LJIILIIL = true;
        if (LJIIJ <= 0) {
            return;
        }
        long j2 = LJIIIZ;
        if (j < 0) {
            j = System.currentTimeMillis() - LJIIJ;
        }
        LJIIIZ = j2 + j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager
    public final boolean isFromLiveForPreviewOrVideoHead(boolean z, boolean z2, long j) {
        boolean z3 = LJIIL;
        long j2 = LJIILJJIL;
        if (z2) {
            LJIIL = false;
            LJIILJJIL = 0L;
        }
        if (!z3 || j != j2) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager
    public final void onEnterRoom(long j, String enterFromMerge, String enterMethod, String type) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(type, "type");
        ((HashSet) LIZIZ).add(Long.valueOf(j));
        LIZJ = enterFromMerge;
        LIZLLL = enterMethod;
        LJ = type;
        LJFF = true;
        LJIIIIZZ = System.currentTimeMillis();
        LJIILJJIL = j;
    }
}
