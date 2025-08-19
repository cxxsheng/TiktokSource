package com.byted.mgl.minigame.merge.art.host.event;

import X.C486560Ivr;
import X.InterfaceC486600Ivv;
import X.RunnableC483940Ird;
import android.util.Pair;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class HostEventGameProcMgr implements InterfaceC486600Ivv {
    public static final HostEventGameProcMgr INSTANCE = new HostEventGameProcMgr();
    public static final HashMap<String, HashMap<String, IHostEventCallback>> mEventCallbackInMiniApp = new HashMap<>();

    @Override // X.InterfaceC486600Ivv
    public void onDied() {
    }

    @Override // X.InterfaceC486600Ivv
    public void onAlive(boolean z) {
        if (!z || mEventCallbackInMiniApp.size() <= 0) {
            return;
        }
        BdpPool.runOnAsyncIfMain(BdpTask.TaskType.CPU, new Runnable() { // from class: com.byted.mgl.minigame.merge.art.host.event.HostEventGameProcMgr.onAlive.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList = new ArrayList();
                HashMap<String, HashMap<String, IHostEventCallback>> map = HostEventGameProcMgr.mEventCallbackInMiniApp;
                synchronized (map) {
                    if (map.size() <= 0) {
                        return;
                    }
                    C486560Ivr.LIZ.LIZIZ.bind();
                    Iterator<Map.Entry<String, HashMap<String, IHostEventCallback>>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        for (Map.Entry<String, IHostEventCallback> entry : it.next().getValue().entrySet()) {
                            arrayList.add(new Pair(entry.getKey(), HostEventUtils.checkAndModifyEventNName(entry.getValue().getEventName())));
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Pair pair = (Pair) it2.next();
                        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC483940Ird((String) pair.first, (String) pair.second));
                    }
                }
            }
        });
    }

    public final IHostEventCallback getHostEventListener(String appUniqueId, String eventName) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap<String, IHostEventCallback> map = mEventCallbackInMiniApp.get(appUniqueId);
        if (map != null) {
            return map.get(eventName);
        }
        return null;
    }

    public final boolean addHostEventListener(String appUniqueId, IHostEventCallback listener) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C486560Ivr.LIZ.LIZ(this);
        String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(listener.getEventName());
        HashMap<String, HashMap<String, IHostEventCallback>> map = mEventCallbackInMiniApp;
        synchronized (map) {
            HashMap<String, IHostEventCallback> map2 = map.get(appUniqueId);
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(appUniqueId, map2);
            }
            if (map2.containsKey(strCheckAndModifyEventNName)) {
                return false;
            }
            map2.put(strCheckAndModifyEventNName, listener);
            BdpPool.execute(BdpTask.TaskType.IO, new RunnableC483940Ird(appUniqueId, strCheckAndModifyEventNName));
            return true;
        }
    }

    public final void removeHostEventListener(final String appUniqueId, final String str) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        HashMap<String, HashMap<String, IHostEventCallback>> map = mEventCallbackInMiniApp;
        synchronized (map) {
            if (str == null) {
                map.remove(appUniqueId);
            } else {
                String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(str);
                HashMap<String, IHostEventCallback> map2 = map.get(appUniqueId);
                if (map2 != null && map2.containsKey(strCheckAndModifyEventNName)) {
                    map2.remove(strCheckAndModifyEventNName);
                    if (map2.isEmpty()) {
                        map.remove(appUniqueId);
                    }
                } else {
                    return;
                }
            }
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IrO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C483820IrR.LIZIZ().removeHostEventListener(appUniqueId, str);
                }
            });
            if (map.isEmpty()) {
                C486560Ivr.LIZ.LIZIZ(this);
            }
        }
    }

    public final void onReceiveMiniAppHostEvent(String appUniqueId, String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(eventName);
        HashMap<String, HashMap<String, IHostEventCallback>> map = mEventCallbackInMiniApp;
        synchronized (map) {
            HashMap<String, IHostEventCallback> map2 = map.get(appUniqueId);
            if (map2 != null && !map2.isEmpty()) {
                IHostEventCallback iHostEventCallback = map2.get(strCheckAndModifyEventNName);
                if (iHostEventCallback == null) {
                    return;
                }
                iHostEventCallback.onEventCallback(jSONObject);
            }
        }
    }
}
