package X;

import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallManager;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallMonitor;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IHotRoomManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0aKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935050aKa {
    public final LivePlayerStallMonitor LIZ;
    public final LivePerformanceManager LIZIZ;
    public final IHostPerformanceMonitor LIZJ;
    public volatile boolean LIZLLL;
    public long LJ = -1;
    public final C934960aKR LJFF = new C934960aKR();
    public final RunnableC935120aKh LJI = new Runnable() { // from class: X.0aKh
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.LIZLLL) {
                C935050aKa c935050aKa = this.a;
                c935050aKa.LIZIZ.stopMonitorFps("open_live", c935050aKa.LJII);
                c935050aKa.LIZIZ.releaseFpsMonitor("open_live");
            }
        }
    };
    public final C935060aKb LJII = new C935060aKb(this);

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0aKh] */
    public C935050aKa(LivePerformanceManager livePerformanceManager, LivePlayerStallManager livePlayerStallManager) {
        this.LIZIZ = livePerformanceManager;
        this.LIZ = new LivePlayerStallMonitor(livePlayerStallManager);
        if (TTLiveSDKContext.getHostService() != null) {
            this.LIZJ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LIZJ();
        }
    }

    public final void LIZ(String str, String str2) {
        int i;
        String str3;
        if (C0ZN1.LIZ.getValue().booleanValue()) {
            if (this.LIZLLL && UGCMonitor.TYPE_VIDEO.equals(str2)) {
                return;
            }
            this.LIZLLL = true;
            this.LJFF.LJIIJJI.getAndIncrement();
            this.LJFF.LJI = str;
            this.LJ = System.currentTimeMillis();
            IHostPerformanceMonitor iHostPerformanceMonitor = this.LIZJ;
            if (iHostPerformanceMonitor != null) {
                this.LJFF.LIZLLL(iHostPerformanceMonitor.getCpuRate());
                this.LJFF.LJIIZILJ = this.LIZJ.getGpuUsage();
                C935140aKj.LIZ().getClass();
                this.LJFF.LIZIZ(this.LIZJ.getMemory());
                this.LJFF.LJ(C936240aMV.LIZ(C1621630sBy.LJI()));
                float f = C639660OwD.LIZ.LIZLLL;
                this.LJFF.LJJJ = f;
                ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).updateHotRoomInfo(f, -1.0d, -1.0d);
                ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).updateHotRoomInfo(-1.0f, -1.0d, this.LJFF.LJJJJ);
                this.LJFF.LJJJJZI = this.LIZJ.getCacheInfo();
                this.LJFF.LIZJ();
                C934960aKR c934960aKR = this.LJFF;
                c934960aKR.LJJLIIIJJIZ = -1.0f;
                Map<String, String> nQEParams = ((IMiddlewareHostApp) ServiceManager.getService(IHostApp.class)).getNQEParams();
                if (nQEParams != null && (str3 = nQEParams.get("net_effective_connection_type")) != null) {
                    i = Integer.parseInt(str3);
                } else {
                    i = -1;
                }
                c934960aKR.LJJLIIIJL = i;
                Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
                C934960aKR c934960aKR2 = this.LJFF;
                c934960aKR2.LJIIIIZZ = -1L;
                if (currentRoom != null) {
                    c934960aKR2.LJIIIIZZ = currentRoom.getUserCount();
                    if (ServiceManager.getService(IHotRoomManager.class) != null) {
                        this.LJFF.LJIIJ = ((IHotRoomManager) ServiceManager.getService(IHotRoomManager.class)).getHotRoomType(currentRoom.getRoomId());
                    }
                }
            }
            this.LIZIZ.startMonitorFps("open_live");
            this.LIZ.start();
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJI);
            long jLongValue = C935170aKm.LIZ.getValue().longValue();
            if (str2.equals("game")) {
                jLongValue = 0;
            }
            GlobalHandler.LIZIZ().postDelayed(this.LJI, jLongValue);
        }
    }
}
