package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashMap;
import java.util.LinkedList;

/* renamed from: X.0Ze3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908680Ze3 implements InterfaceC911610Zim {
    public TransmitHandler b;
    public PthreadHandlerThreadV2 c;
    public final Object a = new Object();
    public final RunnableC908670Ze2 d = new RunnableC908670Ze2(this);
    public final LinkedList<Integer> e = new LinkedList<>();
    public volatile String f = "";

    public final synchronized void LIZIZ() {
        synchronized (this.a) {
            this.e.addAll(C273750AhO.LIZ.getValue().LIZIZ());
        }
    }

    public C908680Ze3() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("live-ai-background-thread", 0);
        this.c = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.c.getLooper());
        QmiHandler.setName2(transmitHandler, "RoomLossPredictManager_init_workHandler");
        this.b = transmitHandler;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "RoomLossPredictManager_init_mainHandler");
    }

    public final synchronized void LIZJ() {
        LinkedList<Integer> linkedList = this.e;
        if (linkedList == null) {
            return;
        }
        if (linkedList.isEmpty() && C273750AhO.LIZ.getValue().LJFF()) {
            LIZIZ();
        }
        if (this.e.isEmpty()) {
            return;
        }
        Integer numRemoveFirst = this.e.removeFirst();
        this.d.a = this.f;
        TransmitHandler transmitHandler = this.b;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(this.d, numRemoveFirst.intValue() * 1000);
            boolean z = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task room= ");
            sb.append(this.f);
            sb.append(", delay(s)= ");
            sb.append(numRemoveFirst);
            C911390ZiQ.LIZ("LAI-RoomQuitPredictManager", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
        if ((inferResponse instanceof C908660Ze1) && inferResponse.LIZ) {
            C908660Ze1 c908660Ze1 = (C908660Ze1) inferResponse;
            if (C273750AhO.LIZ.getValue().LJ()) {
                HashMap map = new HashMap();
                map.put("predict_timestamp", Long.valueOf(System.currentTimeMillis()));
                map.put("device_id", ((IHostContext) ServiceManager.getService(IHostContext.class)).getServerDeviceId());
                map.put("uid", ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr());
                map.put("room_id", this.f);
                map.put("quit_room", c908660Ze1.LJFF);
                map.put("range_sec", c908660Ze1.LJI);
                C2359291HGy.LIZLLL().sendLog("live_ai_quit_room_predict", map, new Object[0]);
            }
        }
    }
}
