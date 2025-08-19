package X;

import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;

/* renamed from: X.0Ovd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639300Ovd implements C07VH, InterfaceC1467450oBI {
    public int a = -1;
    public LiveCore b;

    public static void LIZ(LiveCore liveCore, int i) {
        if (HeliosOptimize.shouldSkip(9200021, liveCore)) {
            liveCore.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200021, liveCore, objArr)) {
            liveCore.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(-1875239395);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200021, "com/ss/avframework/livestreamv2/core/LiveCore", "switchVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.switchVideoCapture(i);
    }

    @Override // X.C07VH
    public final void onStart() {
        LiveCore liveCore;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            XplayLog.LIZIZ("XplayCaptureService", "roomContext is null");
            return;
        }
        InterfaceC639450Ovs value = roomContextLIZLLL.getLiveStream().getValue();
        if (value != null && (liveCore = value.getLiveCore()) != null) {
            this.b = liveCore;
        } else {
            XplayLog.LIZIZ("XplayCaptureService", "liveCore is null");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    @Override // X.C07VH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStop() {
        /*
            r12 = this;
            int r0 = r12.a
            r2 = -1
            if (r0 == r2) goto L64
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "restore video device: "
            r1.append(r0)
            int r0 = r12.a
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "XplayCaptureService"
            com.bytedance.android.live.broadcastgame.xplay.XplayLog.LIZJ(r0, r1)
            com.ss.avframework.livestreamv2.core.LiveCore r8 = r12.b
            if (r8 == 0) goto L62
            int r1 = r12.a
            r4 = 9200021(0x8c6195, float:1.2891975E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            if (r0 != 0) goto L68
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r3 = 0
            r9[r3] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L68
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r11.<init>(r3, r0)
            r0 = 836581400(0x31dd3818, float:6.4383237E-9)
            r11.setHashTokenValue(r0)
            r11.psm = r3
            r5 = 9200021(0x8c6195, float:1.2891975E-38)
            java.lang.String r6 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r7 = "switchVideoCapture"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L68
        L62:
            r12.a = r2
        L64:
            r0 = 0
            r12.b = r0
            return
        L68:
            r8.switchVideoCapture(r1)
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C639300Ovd.onStop():void");
    }

    @Override // X.InterfaceC1467450oBI
    public final void setRadioMode(boolean z) {
        LiveCore liveCore = this.b;
        if (liveCore == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRadioMode ");
        sb.append(z);
        sb.append(", old video device=");
        sb.append(this.a);
        XplayLog.LIZJ("XplayCaptureService", StringBuilderCache.release(sb));
        if (z) {
            if (this.a == -1) {
                this.a = liveCore.getVideoCaptureDevice();
            }
            LIZ(liveCore, 5);
        } else {
            int i = this.a;
            if (i == -1) {
                return;
            }
            LIZ(liveCore, i);
            this.a = -1;
        }
    }
}
