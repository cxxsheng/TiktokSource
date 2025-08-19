package X;

import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.replay_api.ReplayExternalBaseServiceKt;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalBaseLoggerService;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1749606mR implements C06ZD {
    public final DataCenter LIZ;
    public final HashSet<String> LIZIZ;

    @Override // X.C06ZD
    public final void clear() {
        this.LIZIZ.clear();
    }

    public C1749606mR(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = new HashSet<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    @Override // X.C06ZD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r7, java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            r1 = 0
            if (r0 == 0) goto L4d
            X.04YG r5 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r4 = r6.LIZ
            r2 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r5, r4, r2, r0)
            if (r0 == 0) goto L23
            X.04Zy r0 = r0.mm1()
            if (r0 == 0) goto L23
            java.lang.Object r1 = r0.getValue()
        L23:
            com.bytedance.android.livesdk.chatroom.model.PadOrientation r0 = com.bytedance.android.livesdk.chatroom.model.PadOrientation.PORTRAIT
            if (r1 != r0) goto L57
        L27:
            java.lang.String r2 = "portrait"
        L29:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            r0 = 95
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.HashSet<java.lang.String> r0 = r6.LIZIZ
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L4c
            java.util.HashSet<java.lang.String> r0 = r6.LIZIZ
            r0.add(r1)
            r6.LIZIZ(r7, r8)
        L4c:
            return
        L4d:
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r6.LIZ
            r0 = 1
            boolean r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.isPortrait(r1, r0)
            if (r0 == 0) goto L57
            goto L27
        L57:
            java.lang.String r2 = "landscape"
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1749606mR.LIZ(java.lang.String, java.util.Map):void");
    }

    @Override // X.C06ZD
    public final void LIZIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (ReplayExternalBaseServiceKt.replayExternalBaseDataContext(this.LIZ) != null) {
            IReplayExternalBaseLoggerService iReplayExternalBaseLoggerServiceReplayExternalBaseLoggerService = ReplayExternalBaseServiceKt.replayExternalBaseLoggerService();
            if (iReplayExternalBaseLoggerServiceReplayExternalBaseLoggerService != null) {
                iReplayExternalBaseLoggerServiceReplayExternalBaseLoggerService.sendLog(this.LIZ, eventName, map, new Object[0]);
                return;
            }
            return;
        }
        C1566805y3 c1566805y3 = VSDataContext.f6253m;
        DataCenter dataCenter = this.LIZ;
        c1566805y3.getClass();
        VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
        if (vSDataContextLIZIZ != null && vSDataContextLIZIZ.LLFZ()) {
            C18490075x.LIZ(this.LIZ).LIZJ(eventName, map, new Object[0]);
        } else {
            C2359291HGy.LIZLLL().sendLog(eventName, map, new C274780Aj3(), Room.class, LiveShareLog.class);
        }
    }
}
