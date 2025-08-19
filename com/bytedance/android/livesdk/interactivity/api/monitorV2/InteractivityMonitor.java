package com.bytedance.android.livesdk.interactivity.api.monitorV2;

import X.C0C7G;
import X.C1591820rPt;
import X.C1591840rPv;
import X.C1591860rPx;
import X.C1591880rPz;
import X.C1591890rQ0;
import X.C1591900rQ1;
import X.C630990OiE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1590630rNy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1591830rPu;
import X.RunnableC1591870rPy;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent;
import com.bytedance.android.livesdk.interactivity.service.monitor.UploadMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InteractivityMonitor implements InterfaceC1591830rPu {
    public final long LIZ;
    public final HashMap<EventName, MonitorEvent> LIZIZ = new HashMap<>();
    public final ConcurrentHashMap<EventName, Runnable> LIZJ = new ConcurrentHashMap<>();
    public final List<InterfaceC1590630rNy> LIZLLL = new ArrayList();
    public final long LJ = 1000;
    public final long LJFF;
    public final boolean LJI;
    public final long LJII;
    public final boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    @Override // X.InterfaceC1591830rPu
    public final void LIZLLL() {
        if (!this.LJI) {
            return;
        }
        Iterator<Map.Entry<EventName, MonitorEvent>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            MonitorEvent value = it.next().getValue();
            ((ArrayList) value.LIZLLL).clear();
            ((LinkedHashMap) value.LJ).clear();
            ((LinkedHashMap) value.LJFF).clear();
            ((LinkedHashMap) value.LJI).clear();
            value.LIZIZ().clear();
            ((ArrayList) value.LJIIIIZZ).clear();
        }
        ((ArrayList) this.LIZLLL).clear();
        this.LIZIZ.clear();
        MainThreadPostUtils.LIZLLL((RunnableC1591870rPy) this.LJIILIIL.getValue());
        Iterator<Map.Entry<EventName, Runnable>> it2 = this.LIZJ.entrySet().iterator();
        while (it2.hasNext()) {
            QmiHandler.removeCallbacks2((Handler) this.LJIIL.getValue(), it2.next().getValue());
        }
        this.LJIIIZ = false;
        if (PublicScreenABHelper.LJJIIJZLJL.LIZ) {
            C1591820rPt.LIZ = null;
        }
    }

    @Override // X.InterfaceC1591830rPu
    public final void LIZ(long j) {
        LJII(UploadMode.ROOM_QUIT, j - this.LIZ);
    }

    public final long LJFF(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(12);
        long j2 = (((i * 60) + calendar.get(13)) * this.LJ) + calendar.get(14);
        long j3 = this.LJFF;
        return j3 - (j2 % j3);
    }

    public InteractivityMonitor(long j) {
        this.LIZ = j;
        C1591860rPx value = new SettingKey<C1591860rPx>() { // from class: X.0rQ3
            {
                new C1591860rPx(false, 6000L, 60000L, true);
                new C1591860rPx(false, 6000L, 60000L, true);
            }
        }.getValue();
        this.LJFF = value.LIZJ();
        this.LJI = value.LIZ();
        this.LJII = value.LIZLLL();
        this.LJIIIIZZ = value.LIZIZ();
        this.LJIIJ = -1L;
        this.LJIIL = LazyKt__LazyJVMKt.lazy((InteractivityMonitor$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.interactivity.api.monitorV2.InteractivityMonitor$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "InteractivityMonitor$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 209));
    }

    @Override // X.InterfaceC1591830rPu
    public final void LIZIZ(final MonitorEvent newEvent) {
        Intrinsics.checkNotNullParameter(newEvent, "newEvent");
        if (!this.LJI || this.LIZIZ.containsKey(newEvent.LIZ)) {
            return;
        }
        this.LIZIZ.put(newEvent.LIZ, newEvent);
        if (!this.LJIIIZ && newEvent.LIZIZ == UploadMode.LOOP) {
            C630990OiE.LIZ.getClass();
            this.LJIIJJI = C630990OiE.LIZIZ;
            this.LJIIJ = LJFF(System.currentTimeMillis() + this.LJIIJJI);
            MainThreadPostUtils.LIZJ((RunnableC1591870rPy) this.LJIILIIL.getValue(), this.LJIIJ);
            this.LJIIIZ = true;
            return;
        }
        if (newEvent.LIZIZ == UploadMode.TIMER) {
            Runnable runnable = new Runnable() { // from class: X.0rPw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MonitorEvent monitorEvent;
                    InteractivityMonitor interactivityMonitor = this.a;
                    EventName eventName = newEvent.LIZ;
                    if (interactivityMonitor.LJI && (monitorEvent = interactivityMonitor.LIZIZ.get(eventName)) != null) {
                        Iterator it = ((ArrayList) monitorEvent.LJIIIIZZ).iterator();
                        while (it.hasNext()) {
                            ((AbstractC1591800rPr) it.next()).LIZ(monitorEvent);
                        }
                        monitorEvent.LIZLLL();
                    }
                    ((Handler) this.a.LJIIL.getValue()).postDelayed(this, newEvent.LIZJ * 1000);
                }
            };
            this.LIZJ.put(newEvent.LIZ, runnable);
            ((Handler) this.LJIIL.getValue()).postDelayed(runnable, newEvent.LIZJ * 1000);
        }
    }

    @Override // X.InterfaceC1591830rPu
    public final void LJ(EventName eventName, Map<String, String> customParams) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        if (!this.LJI) {
            return;
        }
        HashMap map = new HashMap(customParams);
        LJI(map, UploadMode.IMMEDIATE, null);
        MiddlewareLiveLogger.inst().sendLog(eventName.getStr(), map, new Object[0]);
    }

    public final void LJII(UploadMode uploadMode, long j) {
        long j2;
        if (!this.LJI || j < this.LJII) {
            return;
        }
        if (uploadMode == UploadMode.LOOP) {
            HashMap<EventName, MonitorEvent> map = this.LIZIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<EventName, MonitorEvent> entry : map.entrySet()) {
                if (entry.getValue().LIZIZ == UploadMode.LOOP) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                HashMap map2 = new HashMap();
                Map<String, String> mapLIZ = ((MonitorEvent) entry2.getValue()).LIZ(this.LJIIIIZZ);
                if (!mapLIZ.isEmpty()) {
                    map2.putAll(mapLIZ);
                    LJI(map2, uploadMode, Long.valueOf(j));
                    MiddlewareLiveLogger.inst().sendLog(((EventName) entry2.getKey()).getStr(), map2, new Object[0]);
                    ((MonitorEvent) entry2.getValue()).LIZLLL();
                    map2.clear();
                }
            }
            return;
        }
        HashMap<EventName, MonitorEvent> map3 = this.LIZIZ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<EventName, MonitorEvent> entry3 : map3.entrySet()) {
            if (entry3.getValue().LIZIZ != UploadMode.TIMER) {
                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
            }
        }
        for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
            HashMap map4 = new HashMap();
            map4.putAll(((MonitorEvent) entry4.getValue()).LIZ(this.LJIIIIZZ));
            if (UploadMode.LOOP == ((MonitorEvent) entry4.getValue()).LIZIZ) {
                j2 = j % 60000;
                if (j2 >= this.LJII) {
                }
            } else {
                j2 = j;
            }
            LJI(map4, uploadMode, Long.valueOf(j2));
            MiddlewareLiveLogger.inst().sendLog(((EventName) entry4.getKey()).getStr(), map4, new Object[0]);
            ((MonitorEvent) entry4.getValue()).LIZLLL();
            map4.clear();
        }
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            ((InterfaceC1590630rNy) it.next()).LIZ();
        }
    }

    @Override // X.InterfaceC1591830rPu
    public final boolean LIZJ(EventName eventName, String nodeName, String nodeValue) {
        MonitorEvent monitorEvent;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(nodeValue, "nodeValue");
        if (!this.LJI || (monitorEvent = this.LIZIZ.get(eventName)) == null || monitorEvent.LIZIZ().containsKey(nodeName)) {
            return false;
        }
        monitorEvent.LIZIZ().put(nodeName, new C1591900rQ1(nodeName, nodeValue));
        return true;
    }

    @Override // X.InterfaceC1591830rPu
    public void onValueNodeEvent(EventName eventName, String nodeName, long j) {
        MonitorEvent monitorEvent;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        if (this.LJI && this.LIZIZ.containsKey(eventName) && (monitorEvent = this.LIZIZ.get(eventName)) != null) {
            C1591890rQ0 c1591890rQ0 = (C1591890rQ0) ((LinkedHashMap) monitorEvent.LJ).get(nodeName);
            if (c1591890rQ0 != null) {
                c1591890rQ0.LIZIZ += j;
            } else {
                monitorEvent.LJ.put(nodeName, new C1591890rQ0(nodeName, j));
            }
        }
    }

    @Override // X.InterfaceC1591830rPu
    public void onDescFieldEvent(EventName eventName, String fieldName, String fieldValue) {
        MonitorEvent monitorEvent;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(fieldValue, "fieldValue");
        if (this.LJI && this.LIZIZ.containsKey(eventName) && (monitorEvent = this.LIZIZ.get(eventName)) != null) {
            C1591840rPv c1591840rPv = (C1591840rPv) ((LinkedHashMap) monitorEvent.LJFF).get(fieldName);
            if (c1591840rPv != null) {
                c1591840rPv.LIZIZ = fieldValue;
            } else {
                monitorEvent.LJFF.put(fieldName, new C1591840rPv(fieldName, fieldValue));
            }
        }
    }

    public static void LJI(HashMap map, UploadMode uploadMode, Long l) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Object obj;
        String idString;
        String str;
        boolean zBooleanValue;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            Float fValueOf = null;
            InterfaceC1591810rPs roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
            if (roomDataContext != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
                map.put("room_id", String.valueOf(value.getId()));
                String anchorId = value.getAnchorId();
                anchorId.toString();
                map.put("anchor_id", anchorId);
                boolean zAreEqual = Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE);
                String str2 = ProfileManager.VERSION;
                if (!zAreEqual) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_anchor", obj);
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
                    idString = "";
                }
                map.put("user_id", idString);
                map.put("upload_mode", uploadMode.getMode());
                if (l != null) {
                    map.put("stat_duration", String.valueOf(l.longValue()));
                }
                roomDataContext.pb();
                map.put("current_acu", "unknown");
                map.put("room_type", C0C7G.LIZ(value.getStreamType()));
                if (value.isMergeVSRoom()) {
                    str = "vs";
                } else if (value.isMediaRoom()) {
                    str = "media";
                } else {
                    str = LiveAudienceAvatarConfig.DEFAULT;
                }
                map.put("room_scene", str);
                if (Intrinsics.areEqual(roomDataContext.LJJJJZI(), Boolean.FALSE)) {
                    str2 = "0";
                }
                map.put("is_portrait", str2);
                IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                if (iInteractivityInjectService != null) {
                    Boolean boolIsAnchor = roomDataContext.isAnchor();
                    if (boolIsAnchor != null) {
                        zBooleanValue = boolIsAnchor.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    fValueOf = Float.valueOf(iInteractivityInjectService.getScore(zBooleanValue));
                }
                map.put("device_score", String.valueOf(fValueOf));
            }
        }
    }

    @Override // X.InterfaceC1591830rPu
    public void onIndicatorUpdateEvent(EventName eventName, String indiName, long j, long j2) {
        MonitorEvent monitorEvent;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(indiName, "indiName");
        if (this.LJI && this.LIZIZ.containsKey(eventName) && (monitorEvent = this.LIZIZ.get(eventName)) != null) {
            C1591880rPz c1591880rPz = (C1591880rPz) ((LinkedHashMap) monitorEvent.LJI).get(indiName);
            if (c1591880rPz != null) {
                c1591880rPz.LIZIZ += j;
                c1591880rPz.LIZJ += j2;
            } else {
                monitorEvent.LJI.put(indiName, new C1591880rPz(indiName, j, j2));
            }
        }
    }
}
