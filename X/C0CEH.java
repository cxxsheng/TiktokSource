package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CEH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CEH {
    public static final /* synthetic */ int LJI = 0;
    public final IRoom LIZ;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZIZ;
    public final C0CEI LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public long LJFF;

    public final void LIZJ(int i) {
        if (this.LJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release: linkCount=");
        sb.append(this.LIZLLL);
        ALogger.i("LinkInfoReportHelper", StringBuilderCache.release(sb));
        this.LIZIZ.B(this.LIZJ);
        this.LJ = true;
        if (this.LIZLLL > 0) {
            LIZLLL(i, null);
        }
        this.LIZLLL = 0;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0CAI, X.0CEI] */
    public C0CEH(IRoom iRoom, ILinkUserInfoCenter<ILinkPlayerInfoBridge> userCenter) {
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        this.LIZ = iRoom;
        this.LIZIZ = userCenter;
        ?? r1 = new C310010Bym<ILinkPlayerInfoBridge>() { // from class: X.0CEI
            @Override // X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                if (list != null) {
                    C0CEH c0ceh = this.a;
                    if (!c0ceh.LJ) {
                        int iLIZJ = c0ceh.LIZIZ.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLinkListChange: curLinkCount = ");
                        sb.append(c0ceh.LIZLLL);
                        sb.append(", newLinkCount=");
                        sb.append(iLIZJ);
                        ALogger.i("LinkInfoReportHelper", StringBuilderCache.release(sb));
                        int i = c0ceh.LIZLLL;
                        if (i == 0) {
                            if (iLIZJ > 0) {
                                c0ceh.LJ(0, null);
                            }
                        } else if (i > 0 && iLIZJ == 0) {
                            c0ceh.LIZLLL(0, null);
                        }
                        c0ceh.LIZLLL = iLIZJ;
                    }
                }
            }
        };
        this.LIZJ = r1;
        userCenter.K(r1);
        r1.LJIIJ(userCenter.getOnlineUserList());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r10, java.lang.Integer r11) {
        /*
            r9 = this;
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reportSeeGuestConnectionDuration: showStartTime="
            r2.append(r0)
            long r0 = r9.LJFF
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r7 = "LinkInfoReportHelper"
            com.bytedance.android.live.core.log.ALogger.i(r7, r0)
            long r0 = r9.LJFF
            r3 = 0
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 <= 0) goto Ld8
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r5 = r9.LJFF
            long r1 = r1 - r5
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reportSeeGuestConnectionDuration: livesdk_audience_guest_connection_duration, duration="
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = " ms"
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            com.bytedance.android.live.core.log.ALogger.i(r7, r0)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            boolean r0 = X.C668970Q5s.LJJJI()
            if (r0 == 0) goto L77
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r9.LIZ
            if (r0 == 0) goto L77
            long r7 = r0.getId()
            java.lang.String r5 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "room_id"
            r6.put(r0, r5)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r9.LIZ
            java.lang.String r5 = r0.getAnchorId()
            r5.toString()
            java.lang.String r0 = "anchor_id"
            r6.put(r0, r5)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r9.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = r0.getStreamType()
            java.lang.String r5 = X.C0C7G.LIZ(r0)
            java.lang.String r0 = "live_type"
            r6.put(r0, r5)
        L77:
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LIZ
            int r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIILL()
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLJLLL(r0, r6)
            r7 = 2
            if (r10 == 0) goto Ld9
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLIIL(r0, r11, r6)
        L8a:
            java.lang.String r5 = "duration"
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r6.put(r5, r0)
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLLLL(r6)
            r8 = 0
            if (r11 == 0) goto La6
            r11.intValue()
            int r0 = r11.intValue()
            java.lang.String r0 = X.C312360C6d.LIZ(r10, r0, r8)
            if (r0 != 0) goto La8
        La6:
            java.lang.String r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIIIIZZ
        La8:
            java.lang.String r1 = "function_type2"
            r6.put(r1, r0)
            if (r11 != 0) goto Lc2
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            boolean r0 = r0.dynamicFromAudience()
            if (r0 == 0) goto Lc2
            java.lang.String r0 = "new_audience"
            r6.put(r1, r0)
        Lc2:
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r5 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r2 = new java.lang.Object[r7]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r8] = r0
            r1 = 1
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_audience_guest_connection_duration"
            r5.sendLog(r0, r6, r2)
            r9.LJFF = r3
        Ld8:
            return
        Ld9:
            int r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIILL()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLIIL(r0, r11, r6)
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CEH.LIZLLL(int, java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r7, java.lang.Integer r8) {
        /*
            r6 = this;
            java.lang.String r1 = "LinkInfoReportHelper"
            java.lang.String r0 = "reportSeeGuestShow: livesdk_audience_guest_connection_show"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            long r0 = android.os.SystemClock.elapsedRealtime()
            r6.LJFF = r0
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            boolean r0 = X.C668970Q5s.LJJJI()
            if (r0 == 0) goto L46
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.LIZ
            if (r0 == 0) goto L46
            long r0 = r0.getId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            r4.put(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.LIZ
            java.lang.String r1 = r0.getAnchorId()
            r1.toString()
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = r0.getStreamType()
            java.lang.String r1 = X.C0C7G.LIZ(r0)
            java.lang.String r0 = "live_type"
            r4.put(r0, r1)
        L46:
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LIZ
            int r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIILL()
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLJLLL(r0, r4)
            r1 = 0
            if (r7 == 0) goto L9e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLIIL(r0, r1, r4)
        L59:
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLLLL(r4)
            r5 = 0
            if (r8 == 0) goto L6c
            r8.intValue()
            int r0 = r8.intValue()
            java.lang.String r0 = X.C312360C6d.LIZ(r7, r0, r5)
            if (r0 != 0) goto L6e
        L6c:
            java.lang.String r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIIIIZZ
        L6e:
            java.lang.String r1 = "function_type2"
            r4.put(r1, r0)
            if (r8 != 0) goto L88
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            boolean r0 = r0.dynamicFromAudience()
            if (r0 == 0) goto L88
            java.lang.String r0 = "new_audience"
            r4.put(r1, r0)
        L88:
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r5] = r0
            r1 = 1
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_audience_guest_connection_show"
            r3.sendLog(r0, r4, r2)
            return
        L9e:
            int r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIILL()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLIIL(r0, r1, r4)
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CEH.LJ(int, java.lang.Integer):void");
    }

    public final void LIZIZ(int i, int i2, int i3) {
        if (this.LJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayModeChange: currScene=");
        sb.append(i);
        sb.append(", fromUILayout=");
        sb.append(i2);
        sb.append(", toUILayout=");
        sb.append(i3);
        sb.append(", linkCount=");
        sb.append(this.LIZLLL);
        ALogger.i("LinkInfoReportHelper", StringBuilderCache.release(sb));
        if (this.LIZLLL > 0) {
            LIZLLL(i, Integer.valueOf(i2));
            LJ(i, Integer.valueOf(i3));
        }
    }

    public final void LIZ(int i, int i2, Integer num, Integer num2) {
        if (this.LJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSceneChange: from=");
        sb.append(i);
        sb.append(", to=");
        sb.append(i2);
        sb.append(", linkCount=");
        sb.append(this.LIZLLL);
        ALogger.i("LinkInfoReportHelper", StringBuilderCache.release(sb));
        if (this.LIZLLL > 0) {
            LIZLLL(i, num);
            LJ(i2, num2);
        }
    }
}
