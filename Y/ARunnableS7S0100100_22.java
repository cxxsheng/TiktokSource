package Y;

import X.C04YG;
import X.C1161904Zq;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C283170Awa;
import X.C283180Awb;
import X.C906910ZbC;
import X.C931460aEn;
import X.C934960aKR;
import X.C935050aKa;
import X.C935060aKb;
import X.C935070aKc;
import X.C935100aKf;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.performance.LiveRoomNumberCounter;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes16.dex */
public class ARunnableS7S0100100_22 implements Runnable {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS7S0100100_22 aRunnableS7S0100100_22) {
        C906910ZbC c906910ZbC = (C906910ZbC) aRunnableS7S0100100_22.l0;
        long j = aRunnableS7S0100100_22.j1;
        if (c906910ZbC.LIZ && j >= 0) {
            c906910ZbC.LIZIZ = j;
        }
    }

    public static final void run$1(ARunnableS7S0100100_22 aRunnableS7S0100100_22) {
        Object obj;
        Object obj2;
        Room value;
        C935070aKc c935070aKc = (C935070aKc) aRunnableS7S0100100_22.l0;
        long j = aRunnableS7S0100100_22.j1;
        C935100aKf c935100aKf = c935070aKc.LIZ;
        c935100aKf.getClass();
        HashMap map = new HashMap();
        if (c935100aKf.LJ.LJIIJJI.get() > 1) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_first_start", obj);
        if (!C931460aEn.LIZ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("has_entered_background", obj2);
        map.put("has_init_webview", "0");
        map.put("duration", String.valueOf(j));
        map.put("avg_fps", String.valueOf(c935100aKf.LJ.LJJLIIJ));
        map.put("video_stall_count", String.valueOf(c935100aKf.LJ.LJLLI));
        map.put("video_stall_duration", String.valueOf(c935100aKf.LJ.LJLLILLLL));
        map.put("total_drop_count", String.valueOf(c935100aKf.LJ.LJLJLLL));
        map.put("total_drop_time", String.valueOf(c935100aKf.LJ.LJLJLJ));
        map.put("ui_stall_count", String.valueOf(c935100aKf.LJ.LJLJLLL));
        map.put("ui_stall_duration", String.valueOf(c935100aKf.LJ.LJLJLJ));
        map.put("video_ui_total_stall_rate", String.valueOf(c935100aKf.LJ.LJJLJLI));
        map.put("ui_total_stall_rate", String.valueOf(c935100aKf.LJ.LJJLL));
        map.put("video_total_stall_rate", String.valueOf(c935100aKf.LJ.LJJZZI));
        map.put("ui_slight_stall_rate", String.valueOf(c935100aKf.LJ.LJLI));
        map.put("ui_moderate_stall_rate", String.valueOf(c935100aKf.LJ.LJLIIL));
        map.put("ui_serious_stall_rate", String.valueOf(c935100aKf.LJ.LJLILLLLZI));
        map.put("has_stall", String.valueOf(c935100aKf.LJ.LJLJJI));
        C934960aKR c934960aKR = c935100aKf.LJ;
        map.put("ui_stall_duration_sum", String.valueOf(c934960aKR.LJLLILLLL + c934960aKR.LJLJLJ));
        C934960aKR c934960aKR2 = c935100aKf.LJ;
        map.put("ui_stall_count_sum", String.valueOf(c934960aKR2.LJLLI + c934960aKR2.LJLJLLL));
        map.put("room_id", String.valueOf(c935100aKf.LJ.LJII));
        map.put("draw_room_count", String.valueOf(LiveRoomNumberCounter.getRoomCount()));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            map.put(Scene.SCENE_SERVICE, String.valueOf(iInteractService.getCurrentScene()));
        }
        C934960aKR c934960aKR3 = c935100aKf.LJ;
        c934960aKR3.LJFF = "";
        C04YG c04yg = RoomContext.R9;
        long j2 = c934960aKR3.LJII;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j2, null);
        if (roomContextLIZ != null && (value = roomContextLIZ.getRoom().getValue()) != null) {
            C934960aKR c934960aKR4 = c935100aKf.LJ;
            LiveMode streamType = value.getStreamType();
            c934960aKR4.getClass();
            c934960aKR4.LJFF = C1161904Zq.LIZ(streamType);
        }
        map.put("room_type", c935100aKf.LJ.LJFF);
        C2359291HGy.LIZLLL().sendLog("livesdk_performance_load_stall", map, Room.class, C274780Aj3.class, LiveAdLog.inst());
        C934960aKR c934960aKR5 = c935100aKf.LJ;
        long j3 = c934960aKR5.LJII;
        if (j3 >= 0) {
            if (C283170Awa.LIZJ.booleanValue()) {
                try {
                    Map<Long, C283180Awb> map2 = C283170Awa.LIZ;
                    C283180Awb c283180Awb = (C283180Awb) ((LinkedHashMap) map2).get(Long.valueOf(j3));
                    if (c283180Awb == null) {
                        c283180Awb = new C283180Awb();
                        map2.put(Long.valueOf(j3), c283180Awb);
                    }
                    String string = Float.valueOf(c934960aKR5.LJJLIIJ).toString();
                    String str = "-1.0";
                    if (string == null) {
                        string = "-1.0";
                    }
                    c283180Awb.LIZ = string;
                    String string2 = Float.valueOf(c934960aKR5.LJJLL).toString();
                    if (string2 == null) {
                        string2 = "-1.0";
                    }
                    c283180Awb.LIZIZ = string2;
                    String string3 = Float.valueOf(c934960aKR5.LJJZZI).toString();
                    if (string3 != null) {
                        str = string3;
                    }
                    c283180Awb.LIZJ = str;
                    c283180Awb.LIZLLL = C283170Awa.LIZ();
                    c283180Awb.LJ = C283170Awa.LIZJ();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.h.roo10", "uper2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        } else {
            Map<Long, C283180Awb> map3 = C283170Awa.LIZ;
        }
        C935100aKf c935100aKf2 = c935070aKc.LIZ;
        c935100aKf2.LIZLLL = -1L;
        c935100aKf2.LIZJ = false;
    }

    public static final void run$2(ARunnableS7S0100100_22 aRunnableS7S0100100_22) {
        Object obj;
        Room value;
        C935060aKb c935060aKb = (C935060aKb) aRunnableS7S0100100_22.l0;
        long j = aRunnableS7S0100100_22.j1;
        C935050aKa c935050aKa = c935060aKb.LIZ;
        c935050aKa.getClass();
        HashMap map = new HashMap();
        map.put("monitor_trigger", String.valueOf(c935050aKa.LJFF.LJI));
        long j2 = c935050aKa.LJFF.LJIIJJI.get();
        String str = ProfileManager.VERSION;
        if (j2 > 1) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_first_start", obj);
        if (!C931460aEn.LIZ) {
            str = "0";
        }
        map.put("has_entered_background", str);
        map.put("has_init_webview", "0");
        map.put("duration", String.valueOf(j));
        map.put("avg_fps", String.valueOf(c935050aKa.LJFF.LJJLIIJ));
        map.put("video_stall_count", String.valueOf(c935050aKa.LJFF.LJLLI));
        map.put("video_stall_duration", String.valueOf(c935050aKa.LJFF.LJLLILLLL));
        map.put("total_drop_count", String.valueOf(c935050aKa.LJFF.LJLJLLL));
        map.put("total_drop_time", String.valueOf(c935050aKa.LJFF.LJLJLJ));
        map.put("ui_stall_count", String.valueOf(c935050aKa.LJFF.LJLJLLL));
        map.put("ui_stall_duration", String.valueOf(c935050aKa.LJFF.LJLJLJ));
        map.put("video_ui_total_stall_rate", String.valueOf(c935050aKa.LJFF.LJJLJLI));
        map.put("ui_total_stall_rate", String.valueOf(c935050aKa.LJFF.LJJLL));
        map.put("video_total_stall_rate", String.valueOf(c935050aKa.LJFF.LJJZZI));
        map.put("ui_slight_stall_rate", String.valueOf(c935050aKa.LJFF.LJLI));
        map.put("ui_moderate_stall_rate", String.valueOf(c935050aKa.LJFF.LJLIIL));
        map.put("ui_serious_stall_rate", String.valueOf(c935050aKa.LJFF.LJLILLLLZI));
        map.put("has_stall", String.valueOf(c935050aKa.LJFF.LJLJJI));
        C934960aKR c934960aKR = c935050aKa.LJFF;
        map.put("ui_stall_duration_sum", String.valueOf(c934960aKR.LJLLILLLL + c934960aKR.LJLJLJ));
        C934960aKR c934960aKR2 = c935050aKa.LJFF;
        map.put("ui_stall_count_sum", String.valueOf(c934960aKR2.LJLLI + c934960aKR2.LJLJLLL));
        map.put("room_id", String.valueOf(c935050aKa.LJFF.LJII));
        C934960aKR c934960aKR3 = c935050aKa.LJFF;
        c934960aKR3.LJFF = "";
        C04YG c04yg = RoomContext.R9;
        long j3 = c934960aKR3.LJII;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j3, null);
        if (roomContextLIZ != null && (value = roomContextLIZ.getRoom().getValue()) != null) {
            C934960aKR c934960aKR4 = c935050aKa.LJFF;
            LiveMode streamType = value.getStreamType();
            c934960aKR4.getClass();
            c934960aKR4.LJFF = C1161904Zq.LIZ(streamType);
        }
        map.put("room_type", c935050aKa.LJFF.LJFF);
        map.put("cpu_rate", String.valueOf(c935050aKa.LJFF.LJIIL));
        map.put("cpu_speed", String.valueOf(c935050aKa.LJFF.LJIILIIL));
        map.put("gpu_usage", String.valueOf(c935050aKa.LJFF.LJIIZILJ));
        map.put("mem_pss_total", String.valueOf((c935050aKa.LJFF.LJIJ / 1024.0d) / 1024.0d));
        map.put("mem_java_total", String.valueOf((c935050aKa.LJFF.LJIL / 1024.0d) / 1024.0d));
        map.put("mem_java_free", String.valueOf((c935050aKa.LJFF.LJJ / 1024.0d) / 1024.0d));
        map.put("mem_java_used", String.valueOf((c935050aKa.LJFF.LJJI / 1024.0d) / 1024.0d));
        map.put("mem_pss_dalvik", String.valueOf((c935050aKa.LJFF.LJIJI / 1024.0d) / 1024.0d));
        map.put("mem_pss_native", String.valueOf((c935050aKa.LJFF.LJIJJ / 1024.0d) / 1024.0d));
        map.put("mem_sum_graphics", String.valueOf((c935050aKa.LJFF.LJJIIZ / 1024.0d) / 1024.0d));
        map.put("mem_sum_system", String.valueOf((c935050aKa.LJFF.LJJIJIIJI / 1024.0d) / 1024.0d));
        map.put("mem_java_lave", String.valueOf((c935050aKa.LJFF.LJJII / 1024.0d) / 1024.0d));
        map.put("mem_native_lave", String.valueOf((c935050aKa.LJFF.LJJIII / 1024.0d) / 1024.0d));
        map.put("mem_sum_native", String.valueOf((c935050aKa.LJFF.LJJIIJZLJL / 1024.0d) / 1024.0d));
        map.put("mem_sum_java", String.valueOf((c935050aKa.LJFF.LJJIIJ / 1024.0d) / 1024.0d));
        map.put("mem_sum_code", String.valueOf((c935050aKa.LJFF.LJJIIZI / 1024.0d) / 1024.0d));
        map.put("mem_sum_stack", String.valueOf((c935050aKa.LJFF.LJJIJ / 1024.0d) / 1024.0d));
        map.put("mem_sum_other", String.valueOf((c935050aKa.LJFF.LJJIJIIJIL / 1024.0d) / 1024.0d));
        map.put("mem_vmsize", String.valueOf((c935050aKa.LJFF.LJIJJLI / 1024.0d) / 1024.0d));
        map.put("temperature_android", String.valueOf(c935050aKa.LJFF.LJJJ));
        map.put("battery_level", String.valueOf(c935050aKa.LJFF.LJJJLIIL));
        C2359291HGy.LIZLLL().sendLog("livesdk_performance_monitor_open_live", map, Room.class);
        C935050aKa c935050aKa2 = c935060aKb.LIZ;
        c935050aKa2.LJ = -1L;
        c935050aKa2.LIZLLL = false;
    }

    public ARunnableS7S0100100_22(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
