package com.bytedance.android.livesdk.chatroom.room.apm;

import X.AbstractC2371201HlD;
import X.C04YF;
import X.C2366111Hd0;
import X.C2370441Hjz;
import X.InterfaceC935650aLY;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidgetMonitorSwitch;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.room.apm.ILiveMkStallManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.room.apm.LiveMkStallManager;
import com.bytedance.android.livesdk.config.LIVE_ROOM_MK_DATA;
import com.bytedance.android.livesdk.config.LiveWidgetMonitorConfig;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallManager;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallMonitor;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class LiveMkStallManager extends AbstractC2371201HlD implements ILiveMkStallManager {
    public final IPerformanceManager LIZLLL;
    public long LJ;
    public final LivePlayerStallMonitor LJFF;
    public volatile HashMap<String, Integer> LJI;
    public final HashMap<String, Boolean> LJII;
    public final WeakHandler LJIIIIZZ;

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP0WidgetLoaded(long j, String str) {
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void sendLogIfCollected(long j, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.AbstractC2371201HlD
    public final boolean LIZ() {
        if (LIVE_ROOM_MK_DATA.INSTANCE.getValue().intValue() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.apm.LiveMkStallManager.LJI():void");
    }

    public final boolean LIZLLL(String str) {
        Integer num = this.LJI.get(str);
        if (num == null || num.intValue() != 4) {
            Integer num2 = this.LJI.get(str);
            if (num2 != null && num2.intValue() == 3 && this.LIZJ.get("commerce_duration") == null) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void start(long j) {
        if (LIZ() && !this.LIZ) {
            this.LIZ = true;
            this.LIZIZ.setupPrefDataForStart(j, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("=========start monitor fps roomId=");
            sb.append(j);
            sb.append("============");
            ALogger.i("LiveRoomFpsMonitor", StringBuilderCache.release(sb));
            C2370441Hjz c2370441Hjz = LiveRoomFpsMonitor.LIZIZ;
            if (c2370441Hjz != null) {
                ((LinkedHashMap) c2370441Hjz.LIZ).clear();
                c2370441Hjz.LIZIZ = null;
                ALogger.i("LiveRoomFpsMonitor", "cleatData");
            }
            this.LIZJ.clear();
            this.LJI.clear();
            this.LJII.clear();
            QmiHandler.removeCallbacksAndMessages2(this.LJIIIIZZ, null);
            this.LJ = System.currentTimeMillis();
            this.LIZLLL.startMonitorFps("mk_stall");
            this.LJFF.start();
            LiveRoomFpsMonitor.LIZIZ(4, j);
        }
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyCommerceLoaded(long j, String str) throws NumberFormatException {
        Boolean bool = this.LJII.get("commerce_duration");
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.LJII.put("commerce_duration", bool2);
        LJFF(j, "commerce_duration", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyContinueShowStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("continue_show_s_f_u_e", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyDirectShowStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("direct_show_s_f_u_e", str);
        this.LIZJ.put("has_preload_data", "0");
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyFastGiftLoaded(long j, String str) {
        Boolean bool = this.LJII.get("fast_gift_duration");
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.LJII.put("fast_gift_duration", bool2);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyFirstFrameReady(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("first_frame_ts", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyGiftLoaded(long j, String str) throws NumberFormatException {
        Boolean bool = this.LJII.get("gift_duration");
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.LJII.put("gift_duration", bool2);
        LJFF(j, "gift_duration", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyInitRoomStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("init_room_ts", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyOtherWidgetLoadStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("other_s_f_u_e", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP0WidgetLoadStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("p0_s_f_u_e", str);
        LiveRoomFpsMonitor.LIZIZ(0, j);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP1WidgetLoadStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("p1_s_f_u_e", str);
        LiveRoomFpsMonitor.LIZIZ(1, j);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP2WidgetLoadStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("p2_s_f_u_e", str);
        LiveRoomFpsMonitor.LIZIZ(2, j);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyPartShowStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("part_show_s_f_u_e", str);
        this.LIZJ.put("has_preload_data", ProfileManager.VERSION);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyRoomFragmentCreated(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("room_fragment_ts", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMkStallManager(IPerformanceManager livePerformanceManager, LivePlayerStallManager livePlayerStallManager) {
        super(livePerformanceManager);
        Intrinsics.checkNotNullParameter(livePerformanceManager, "livePerformanceManager");
        Intrinsics.checkNotNullParameter(livePlayerStallManager, "livePlayerStallManager");
        this.LIZLLL = livePerformanceManager;
        this.LJFF = new LivePlayerStallMonitor(livePlayerStallManager);
        this.LJI = new HashMap<>();
        this.LJII = new HashMap<>();
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new WeakHandler.IHandler() { // from class: X.1HlH
            @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "LiveMkStallManager_<init>_handler");
        this.LJIIIIZZ = weakHandler;
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP1WidgetLoaded(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        LiveRoomFpsMonitor.LIZ.stopWidgetFpsMonitor(1, j);
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("p1_duration", str);
        LJ(this.LIZJ.get("p1_s_f_u_e"), this.LIZJ.get("p1_duration"), new ALambdaS936S0100000_52(this, 41));
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP2WidgetLoaded(long j, String str) {
        Integer numValueOf;
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("p2_duration", str);
        LJ(this.LIZJ.get("p2_s_f_u_e"), this.LIZJ.get("p2_duration"), new ALambdaS936S0100000_52(this, 42));
        HashMap<String, String> map2 = this.LIZJ;
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            numValueOf = Integer.valueOf(iLinkServiceExternal.getEnterRoomLinkmicScene());
        } else {
            numValueOf = null;
        }
        map2.put("room_scene", String.valueOf(numValueOf));
        LiveRoomFpsMonitor.LIZ.stopWidgetFpsMonitor(2, j);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyWidgetLoaded(long j, String str) throws NumberFormatException {
        ArrayList<String> support_widget_metrics_list;
        Map<String, Map<String, Long>> map;
        Map<String, Long> map2;
        String string;
        String string2;
        String string3;
        LJ(this.LIZJ.get("other_s_f_u_e"), str, new ALambdaS936S0100000_52(this, 43));
        try {
            LiveWidgetMonitorConfig config = LiveWidgetMonitorSwitch.getConfig();
            if (config != null && (support_widget_metrics_list = config.getSupport_widget_metrics_list()) != null && !support_widget_metrics_list.isEmpty()) {
                MiddlewareRoomContext.y8.getClass();
                MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(j, null);
                if (middlewareRoomContextLIZ != null && (map = middlewareRoomContextLIZ.p6) != null && !map.isEmpty()) {
                    Iterator<String> it = support_widget_metrics_list.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (map != null && (map2 = map.get(next)) != null) {
                            Long l = map2.get("load_start_from_user_enter");
                            if (l != null && (string3 = l.toString()) != null) {
                                HashMap<String, String> map3 = this.LIZJ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(next);
                                sb.append("-load_s_f_u_e");
                                map3.put(StringBuilderCache.release(sb), string3);
                            }
                            Long l2 = map2.get("load_finish_from_user_enter");
                            if (l2 != null && (string2 = l2.toString()) != null) {
                                HashMap<String, String> map4 = this.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(next);
                                sb2.append("-load_e_f_u_e");
                                map4.put(StringBuilderCache.release(sb2), string2);
                            }
                            Long l3 = map2.get("load_cost_time");
                            if (l3 != null && (string = l3.toString()) != null) {
                                HashMap<String, String> map5 = this.LIZJ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(next);
                                sb3.append("-load_cost");
                                map5.put(StringBuilderCache.release(sb3), string);
                            }
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.apm.liv53", "awidmet2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJFF(j, "widget_duration", str);
        this.LJIIIIZZ.postDelayed(new Runnable() { // from class: X.1HlE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                if (this.a.LIZ) {
                    LiveMkStallManager liveMkStallManager = this.a;
                    liveMkStallManager.getClass();
                    if (AbstractC2371201HlD.LIZIZ(liveMkStallManager)) {
                        liveMkStallManager.LJI();
                    }
                    liveMkStallManager.LIZ = false;
                }
            }
        }, 6000L);
        C2366111Hd0 c2366111Hd0 = new C2366111Hd0(this.LIZJ.get("is_first_room"), this.LIZJ.get("has_preload_data"), this.LIZJ.get("device_rate"), this.LIZJ.get("live_mode"), this.LIZJ.get("room_scene"));
        C2370441Hjz c2370441Hjz = LiveRoomFpsMonitor.LIZIZ;
        if (c2370441Hjz != null) {
            c2370441Hjz.LIZIZ = c2366111Hd0;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("updateCommonFpsParam =");
        sb4.append(c2366111Hd0);
        ALogger.i("LiveRoomFpsMonitor", StringBuilderCache.release(sb4));
        LiveRoomFpsMonitor.LIZ.stopWidgetFpsMonitor(4, j);
        LiveRoomFpsMonitor.LIZIZ(5, j);
    }

    public final void LJ(String str, String str2, Function1<? super String, Unit> function1) {
        Long longOrNull;
        Long longOrNull2 = null;
        if (str != null) {
            try {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.apm.liv53", "gdifdu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        } else {
            longOrNull = null;
        }
        if (str2 != null) {
            longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
        }
        if (longOrNull != null && longOrNull2 != null && longOrNull.longValue() <= longOrNull2.longValue()) {
            function1.invoke(String.valueOf(longOrNull2.longValue() - longOrNull.longValue()));
            Result.m1866constructorimpl(Unit.INSTANCE);
        }
    }

    public final void LJFF(long j, String str, String str2) throws NumberFormatException {
        int iIntValue;
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str2 == null) {
            str2 = "";
        }
        map.put(str, str2);
        HashMap<String, Integer> map2 = this.LJI;
        String strValueOf = String.valueOf(j);
        Integer num = this.LJI.get(String.valueOf(j));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map2.put(strValueOf, Integer.valueOf(iIntValue + 1));
        if (LIZLLL(String.valueOf(j))) {
            if (AbstractC2371201HlD.LIZIZ(this)) {
                LJI();
            }
            this.LIZ = false;
        }
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void stop(final long j, final String str, final String str2, final boolean z, String from, final Function0<Unit> function0) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ(j)) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (z) {
            LiveRoomFpsMonitor.LIZ.stopWidgetFpsMonitor(0, j);
        }
        if (Intrinsics.areEqual(this.LIZJ.get("p0_loaded"), ProfileManager.VERSION) && !z) {
            if (AbstractC2371201HlD.LIZIZ(this)) {
                LJI();
            }
            this.LIZ = false;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        this.LIZLLL.stopMonitorFps("mk_stall", new InterfaceC935650aLY() { // from class: com.bytedance.android.livesdk.chatroom.room.apm.LiveMkStallManager.stop.1
            @Override // X.InterfaceC935650aLY
            public final void LIZ(int i, long j2, long j3) {
            }

            @Override // X.InterfaceC935650aLY
            public final void LIZIZ(double d, JSONObject jSONObject) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                LiveMkStallManager liveMkStallManager = LiveMkStallManager.this;
                final long j2 = jCurrentTimeMillis - liveMkStallManager.LJ;
                liveMkStallManager.LIZIZ.setupPrefDataForStop(d, jSONObject, liveMkStallManager.LJFF.stop(), j2);
                LiveMkStallManager liveMkStallManager2 = LiveMkStallManager.this;
                liveMkStallManager2.LJ = 0L;
                if (!z) {
                    liveMkStallManager2.LIZ = false;
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
                final LiveMkStallManager liveMkStallManager3 = LiveMkStallManager.this;
                final long j3 = j;
                final boolean z2 = z;
                final String str3 = str2;
                final String str4 = str;
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.chatroom.room.apm.LiveMkStallManager$stop$1$onFpsReady$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:101:0x02e5  */
                    /* JADX WARN: Removed duplicated region for block: B:106:0x02fb  */
                    /* JADX WARN: Removed duplicated region for block: B:122:0x032f  */
                    /* JADX WARN: Removed duplicated region for block: B:125:0x02cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x00a4  */
                    /* JADX WARN: Removed duplicated region for block: B:85:0x0295  */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x029f  */
                    /* JADX WARN: Removed duplicated region for block: B:92:0x02c6  */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x02c8  */
                    /* JADX WARN: Removed duplicated region for block: B:97:0x02d9 A[Catch: NumberFormatException -> 0x02f1, TryCatch #0 {NumberFormatException -> 0x02f1, blocks: (B:95:0x02cf, B:97:0x02d9, B:99:0x02e0, B:94:0x02cb), top: B:125:0x02cb }] */
                    /* JADX WARN: Removed duplicated region for block: B:98:0x02de  */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws java.lang.NumberFormatException {
                        /*
                            Method dump skipped, instructions count: 854
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.apm.LiveMkStallManager$stop$1$onFpsReady$1.invoke():java.lang.Object");
                    }
                });
            }
        });
        this.LIZLLL.releaseFpsMonitor("mk_stall");
    }
}
