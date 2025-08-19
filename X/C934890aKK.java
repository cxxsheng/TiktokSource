package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_EFFECT_PARAMS_PERFORMANCE_REPORT;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.performance.LiveRoomNumberCounter;
import com.bytedance.android.livesdk.performance.LiveSystemVolumeManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aKK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934890aKK {
    public final ArrayList<InterfaceC789240Uqt> LIZ;
    public final C934910aKM LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public long LJ;

    public C934890aKK(final C790740UtJ c790740UtJ) {
        ArrayList<InterfaceC789240Uqt> arrayList = new ArrayList<>();
        this.LIZ = arrayList;
        this.LIZIZ = new C934910aKM();
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = 0L;
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss_SSS", Locale.CHINA);
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKI
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                Object obj;
                Object obj2;
                Object obj3;
                Object obj4;
                Object obj5;
                Object obj6;
                Object obj7;
                Object obj8;
                String str;
                int iZk1;
                Object obj9;
                Object obj10;
                Room currentRoom;
                if (c934960aKR != null) {
                    HashMap map2 = new HashMap();
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if (filter != null) {
                        filter.filter(map2);
                    }
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
                    if (filter2 != null) {
                        filter2.filter(map2);
                    }
                    if (c934960aKR.LIZ && !map2.containsKey("room_id") && (currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom()) != null) {
                        map2.put("room_id", String.valueOf(currentRoom.getId()));
                    }
                    if (c934960aKR.LIZ && !map2.containsKey("anchor_id")) {
                        IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
                        if (currentUser instanceof User) {
                            map2.put("anchor_id", ((User) currentUser).getIdString());
                        }
                    }
                    Object obj11 = "";
                    if (!map2.containsKey("anchor_id")) {
                        obj = "";
                    } else {
                        obj = map2.get("anchor_id");
                    }
                    HashMap map3 = (HashMap) map;
                    map3.put("anchor_id", obj);
                    if (!map2.containsKey("room_id")) {
                        obj2 = "";
                    } else {
                        obj2 = map2.get("room_id");
                    }
                    map3.put("room_id", obj2);
                    if (!map2.containsKey("enter_method")) {
                        obj3 = "";
                    } else {
                        obj3 = map2.get("enter_method");
                    }
                    map3.put("enter_method", obj3);
                    if (!map2.containsKey("enter_from_merge")) {
                        obj4 = "";
                    } else {
                        obj4 = map2.get("enter_from_merge");
                    }
                    map3.put("enter_from_merge", obj4);
                    map3.put("room_type", c934960aKR.LJFF);
                    boolean z = c934960aKR.LIZ;
                    String str2 = ProfileManager.VERSION;
                    if (!z) {
                        obj5 = "0";
                    } else {
                        obj5 = ProfileManager.VERSION;
                    }
                    map3.put("is_anchor", obj5);
                    map3.put("room_audience_count", String.valueOf(c934960aKR.LJIIIIZZ));
                    map3.put("monitor_trigger", c934960aKR.LJI);
                    map3.put("live_sdk_version", String.valueOf(C468020IGv.LIZ));
                    if (!c934960aKR.LJ) {
                        obj6 = "0";
                    } else {
                        obj6 = ProfileManager.VERSION;
                    }
                    map3.put("is_live", obj6);
                    map3.put("draw_room_count", String.valueOf(LiveRoomNumberCounter.getRoomCount()));
                    if (!map2.containsKey("live_os_version")) {
                        obj7 = "";
                    } else {
                        obj7 = map2.get("live_os_version");
                    }
                    map3.put("live_os_version", obj7);
                    if (map2.containsKey("action_type")) {
                        obj11 = map2.get("action_type");
                    }
                    map3.put("action_type", obj11);
                    map3.put("hotroom_type", String.valueOf(c934960aKR.LJIIJ));
                    MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJFF(RoomContext.class);
                    if (!c934960aKR.LIZ && middlewareRoomContext != null) {
                        if (!middlewareRoomContext.LJJJJZI().getValue().booleanValue()) {
                            obj10 = "0";
                        } else {
                            obj10 = ProfileManager.VERSION;
                        }
                        map3.put("is_portrait", obj10);
                    }
                    if (c934960aKR.LIZ) {
                        map3.put("is_multi_process", String.valueOf(c934960aKR.LIZIZ));
                    }
                    if (c934960aKR.LIZJ) {
                        map3.put("is_restart_broadcast", ProfileManager.VERSION);
                    }
                    if (!c934960aKR.LLIIJI) {
                        obj8 = "0";
                    } else {
                        obj8 = ProfileManager.VERSION;
                    }
                    map3.put("is_backgrounded", obj8);
                    map3.put("room_stay_duration", String.valueOf(Math.ceil(c934960aKR.LJIIIZ / 1000.0d)));
                    if (c934960aKR.LIZ) {
                        str = "anchor";
                    } else if (C0C7H.LJIIJ().LJIIL()) {
                        str = "guest";
                    } else {
                        str = "user";
                    }
                    map3.put("user_type", str);
                    C281190AtO c281190AtOLIZLLL = C281180AtN.LIZLLL();
                    if (c281190AtOLIZLLL != null) {
                        iZk1 = c281190AtOLIZLLL.Zk1();
                    } else {
                        iZk1 = -1;
                    }
                    map3.put("landscape_scene", String.valueOf(iZk1));
                    if (!c934960aKR.LIZLLL) {
                        obj9 = "0";
                    } else {
                        obj9 = ProfileManager.VERSION;
                    }
                    map3.put("is_top_anchor", obj9);
                    if (!((IMiddlewareHostApp) ServiceManager.getService(IHostApp.class)).isAvatarAnimRunning().booleanValue()) {
                        str2 = "0";
                    }
                    map3.put("is_avatar_anim_running", str2);
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0UtQ
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                if (c934960aKR != null) {
                    HashMap map2 = (HashMap) map;
                    map2.put("cpu_rate", String.valueOf(c934960aKR.LJIIL));
                    map2.put("cpu_speed", String.valueOf(c934960aKR.LJIILIIL));
                    map2.put("main_cpu_rate", String.valueOf(c934960aKR.LJIILJJIL));
                    map2.put("render_cpu_rate", String.valueOf(c934960aKR.LJIILL));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0UtL
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                if (c934960aKR != null) {
                    ((HashMap) map).put("gpu_usage", String.valueOf(c934960aKR.LJIIZILJ));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKP
            public final C935150aKk LIZ = C935010aKW.LIZ.getValue();

            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                String str;
                if (c934960aKR != null) {
                    C935030aKY c935030aKY = new C935030aKY();
                    LIZLLL(map, "mem_pss_total", c934960aKR.LJIJ, c935030aKY);
                    LIZLLL(map, "mem_java_total", c934960aKR.LJIL, c935030aKY);
                    LIZLLL(map, "mem_java_free", c934960aKR.LJJ, c935030aKY);
                    LIZLLL(map, "mem_java_used", c934960aKR.LJJI, c935030aKY);
                    LIZLLL(map, "mem_java_max", c934960aKR.LJJIFFI, c935030aKY);
                    LIZLLL(map, "mem_pss_dalvik", c934960aKR.LJIJI, c935030aKY);
                    LIZLLL(map, "mem_pss_native", c934960aKR.LJIJJ, c935030aKY);
                    LIZLLL(map, "mem_sum_graphics", c934960aKR.LJJIIZ, c935030aKY);
                    LIZLLL(map, "mem_sum_system", c934960aKR.LJJIJIIJI, c935030aKY);
                    LIZLLL(map, "mem_java_lave", c934960aKR.LJJII, c935030aKY);
                    LIZLLL(map, "mem_native_lave", c934960aKR.LJJIII, c935030aKY);
                    LIZLLL(map, "mem_sum_native", c934960aKR.LJJIIJZLJL, c935030aKY);
                    LIZLLL(map, "mem_sum_java", c934960aKR.LJJIIJ, c935030aKY);
                    LIZLLL(map, "mem_sum_code", c934960aKR.LJJIIZI, c935030aKY);
                    LIZLLL(map, "mem_sum_stack", c934960aKR.LJJIJ, c935030aKY);
                    LIZLLL(map, "mem_sum_other", c934960aKR.LJJIJIIJIL, c935030aKY);
                    LIZLLL(map, "mem_vmsize", c934960aKR.LJIJJLI, c935030aKY);
                    LIZLLL(map, "mem_device_total", c934960aKR.LJJIJIL, c935030aKY);
                    LIZLLL(map, "mem_device_available", c934960aKR.LJJIJL, c935030aKY);
                    LIZLLL(map, "mem_device_threshold", c934960aKR.LJJIJLIJ, c935030aKY);
                    LIZIZ(c934960aKR.LJJIZ, "mem_trim_level", map);
                    LIZIZ(c934960aKR.LLD, "mem_gc_time", map);
                    LIZIZ(c934960aKR.LL, "mem_gc_count", map);
                    LIZIZ(c934960aKR.LLF, "mem_gc_count_block", map);
                    LIZIZ(c934960aKR.LLFF, "mem_gc_time_block", map);
                    LIZIZ(c934960aKR.LLFFF, "mem_gc_stat_no", map);
                    LIZJ("mem_gc_time_new_per_second", map, c934960aKR.LLFZ);
                    LIZJ("mem_gc_count_new_per_second", map, c934960aKR.LLFII);
                    LIZJ("mem_gc_time_block_new_per_second", map, c934960aKR.LLIFFJFJJ);
                    LIZJ("mem_gc_count_block_new_per_second", map, c934960aKR.LLI);
                    LIZJ("mem_minor_faults_per_second", map, c934960aKR.LLIIIILZ);
                    LIZJ("mem_major_faults_per_second", map, c934960aKR.LLIIIJ);
                    LIZJ("mem_kBytes_allocated_per_second", map, c934960aKR.LLIIIL);
                    LIZJ("mem_kBytes_freed_per_second", map, c934960aKR.LLIIIZ);
                    LIZJ("mem_gc_time_wait_per_second", map, c934960aKR.LLII);
                    LIZJ("mem_gc_time_pause_per_second", map, c934960aKR.LLIIII);
                    if (c934960aKR.LJJIL) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    HashMap map2 = (HashMap) map;
                    map2.put("mem_device_mem_Low", str);
                    map2.put("mem_java_used_percentage", String.valueOf(c934960aKR.LJJI / c934960aKR.LJJIFFI));
                }
            }

            public final void LIZIZ(long j, String str, Map map) {
                LIZLLL(map, str, j, null);
            }

            public final void LIZJ(String str, Map map, float f) {
                if (f < 0.0f && this.LIZ.LJII()) {
                    return;
                }
                ((HashMap) map).put(str, String.valueOf(f));
            }

            public final void LIZLLL(Map map, String str, long j, C935030aKY c935030aKY) {
                if (j < 0 && this.LIZ.LJII()) {
                    return;
                }
                if (c935030aKY == null) {
                    ((HashMap) map).put(str, String.valueOf(j));
                } else {
                    ((HashMap) map).put(str, String.valueOf((j / 1024) / 1024));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKU
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                String str;
                if (c934960aKR != null) {
                    if (c934960aKR.LIZ) {
                        HashMap map2 = (HashMap) map;
                        map2.put("stream_preview_fps", String.valueOf(c934960aKR.LJJJIL));
                        map2.put("stream_real_fps", String.valueOf(c934960aKR.LJJJJ));
                        map2.put("stream_in_cap_fps", String.valueOf(c934960aKR.LJJJJLL));
                        return;
                    }
                    HashMap map3 = (HashMap) map;
                    map3.put("stream_preview_fps", String.valueOf(c934960aKR.LJJJIL));
                    map3.put("stream_real_fps", String.valueOf(c934960aKR.LJJJJ));
                    map3.put("stream_host", c934960aKR.LJJJJJ);
                    map3.put("stream_cdn_play_url", c934960aKR.LJJJJIZL);
                    map3.put("stream_cdn_ip", c934960aKR.LJJJJI);
                    map3.put("resolution", String.valueOf(Math.min(c934960aKR.LJJJJJL, c934960aKR.LJJJJL)));
                    if (c934960aKR.LJJJI) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    map3.put("stream_surface_render", str);
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0Uqx
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                if (c934960aKR != null) {
                    ((HashMap) map).put("temperature_android", String.valueOf(c934960aKR.LJJJ));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKV
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                if (c934960aKR != null) {
                    HashMap map2 = (HashMap) map;
                    map2.put("battery_level", String.valueOf(c934960aKR.LJJJLIIL));
                    map2.put("battery_state_android", String.valueOf(c934960aKR.LJJLI));
                    map2.put("battery_current", String.valueOf(c934960aKR.LJJLIIIJ));
                    map2.put("battery_voltage", String.valueOf(c934960aKR.LJJJLL));
                    map2.put("battery_health", String.valueOf(c934960aKR.LJJJZ));
                    map2.put("battery_scale", String.valueOf(c934960aKR.LJJJLZIJ));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKN
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                String str;
                if (c934960aKR != null) {
                    HashMap map2 = (HashMap) map;
                    map2.put("fps", String.valueOf(c934960aKR.LJJLIIJ));
                    map2.put("stall_video_ui_rate", String.valueOf(c934960aKR.LJJLJLI));
                    map2.put("stall_ui_rate", String.valueOf(c934960aKR.LJJLL));
                    map2.put("stall_ui_rate_new", String.valueOf(c934960aKR.LJJZ));
                    map2.put("stall_video_rate", String.valueOf(c934960aKR.LJJZZI));
                    map2.put("stall_ui_minor_rate", String.valueOf(c934960aKR.LJJZZIII));
                    map2.put("stall_ui_slight_rate", String.valueOf(c934960aKR.LJLI));
                    map2.put("stall_ui_moderate_rate", String.valueOf(c934960aKR.LJLIIL));
                    map2.put("stall_ui_serious_rate", String.valueOf(c934960aKR.LJLILLLLZI));
                    if (c934960aKR.LJLJJI) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    map2.put("has_stall", str);
                    map2.put("stall_drop_frame", c934960aKR.LJLJJL);
                    map2.put("stall_monitor_duration", String.valueOf(c934960aKR.LJLJJLL));
                    map2.put("stall_ui_count", String.valueOf(c934960aKR.LJLJLLL));
                    map2.put("stall_ui_duration", String.valueOf(c934960aKR.LJLJLJ));
                    map2.put("stall_video_count", String.valueOf(c934960aKR.LJLLI));
                    map2.put("stall_video_duration", String.valueOf(c934960aKR.LJLLILLLL));
                    map2.put("stall_video_origin_info", c934960aKR.LJLJL.toString());
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0Uqw
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                if (c934960aKR != null) {
                    ((HashMap) map).put("game_render_fps", String.valueOf(c934960aKR.LJJLIIIJJIZ));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKL
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                if (c934960aKR != null) {
                    ((HashMap) map).put("net_quality", String.valueOf(c934960aKR.LJJLIIIJL));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt(c790740UtJ) { // from class: X.0Uqs
            public final C790740UtJ LIZ;

            {
                this.LIZ = c790740UtJ;
            }

            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                if (this.LIZ != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        C790740UtJ c790740UtJ2 = this.LIZ;
                        boolean z = c790740UtJ2.LIZJ;
                        for (C788250UpI c788250UpI : c790740UtJ2.LIZ.values()) {
                            jSONObject.put(c788250UpI.LIZ, c788250UpI.LIZIZ());
                            if (z && !c788250UpI.LIZIZ.isEmpty() && TextUtils.equals(c788250UpI.LIZIZ.get("cpu_rate_for_module_available"), "true")) {
                                C790740UtJ c790740UtJ3 = this.LIZ;
                                String str = c788250UpI.LIZ;
                                c790740UtJ3.getClass();
                                if (!TextUtils.isEmpty(str)) {
                                    c790740UtJ3.LIZ.remove(str);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.rep14.mod24", "com9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    HashMap map2 = (HashMap) map;
                    map2.put("modules", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    map2.put("multi_infos", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ.LIZIZ));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0nR7
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                JSONObject jSONObjectOrNull;
                if (c934960aKR != null && c934960aKR.LIZ) {
                    HashMap map2 = (HashMap) map;
                    String str = (String) map2.get("modules");
                    JSONObject jSONObject = null;
                    if (str != null) {
                        jSONObjectOrNull = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(str);
                    } else {
                        jSONObjectOrNull = null;
                    }
                    if (jSONObjectOrNull != null) {
                        try {
                            jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectOrNull, "face_sticker");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.rep14.eff49", "com9", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    AnchorVideoResolutionManager.LIZ.getClass();
                    map2.put("stream_in_cap_preset", AnchorVideoResolutionManager.LJII);
                    if (jSONObject != null) {
                        if (LIVE_BROADCAST_EFFECT_PARAMS_PERFORMANCE_REPORT.INSTANCE.getValue().booleanValue()) {
                            List<String> list = LiveEffectContext.LJII;
                            List<Sticker> currentSticker = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ);
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentSticker, 10));
                            Iterator<T> it = currentSticker.iterator();
                            while (true) {
                                int provider = 0;
                                if (!it.hasNext()) {
                                    break;
                                }
                                Effect effect = ((Sticker) it.next()).getEffect();
                                if (effect != null) {
                                    provider = effect.getProvider();
                                }
                                arrayList2.add(Integer.valueOf(provider));
                            }
                            if (!arrayList2.isEmpty()) {
                                jSONObject.put("effect_provide", String.valueOf(((Number) arrayList2.get(0)).intValue()));
                            }
                            if (c934960aKR.LJLZ.length() < 1024) {
                                map2.put("effect_params", c934960aKR.LJLZ);
                            }
                        }
                        jSONObject.put("effect_process_texture_time", String.valueOf(c934960aKR.LJLLJ));
                        jSONObject.put("effect_pure_algorithm_time", String.valueOf(c934960aKR.LJLLLLLL));
                        jSONObject.put("effect_pure_render_time", String.valueOf(c934960aKR.LJLLL));
                        jSONObject.put("effect_wait_algorithm_time", String.valueOf(c934960aKR.LJLLLL));
                        if (jSONObjectOrNull != null) {
                            jSONObjectOrNull.put("face_sticker", jSONObject);
                        }
                        map2.put("modules", String.valueOf(jSONObjectOrNull));
                    }
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0ZZ7
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                if (c934960aKR != null) {
                    HashMap map2 = (HashMap) map;
                    map2.put("volume_level", String.valueOf(LiveSystemVolumeManager.LJ));
                    int i = LiveSystemVolumeManager.LIZLLL;
                    map2.put("volume_max_level", String.valueOf(i));
                    LiveSystemVolumeManager.LJFF = LiveSystemVolumeManager.LJ;
                    map2.put("volume_change_value", String.valueOf(((r2 - LiveSystemVolumeManager.LJFF) * 1.0f) / i));
                }
            }
        });
        if (LivePlayer.playerService().playerStabilityOptEnable()) {
            arrayList.add(new InterfaceC789240Uqt() { // from class: X.0ZYq
                public static final /* synthetic */ int LIZ = 0;

                @Override // X.InterfaceC789240Uqt
                public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                    if (c934960aKR == null) {
                        return;
                    }
                    HashMap<String, String> map2 = c934960aKR.LJJJJZ;
                    if (map2.isEmpty()) {
                        return;
                    }
                    String str = map2.get("player_client_state");
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    HashMap map3 = (HashMap) map;
                    map3.put("player_client_state", str);
                    String str3 = map2.get("player_client_can_share");
                    if (str3 == null) {
                        str3 = "";
                    }
                    map3.put("player_client_can_share", str3);
                    String str4 = map2.get("player_client_play_url");
                    if (str4 == null) {
                        str4 = "";
                    }
                    map3.put("player_client_play_url", str4);
                    String str5 = map2.get("player_client_resolution");
                    if (str5 == null) {
                        str5 = "";
                    }
                    map3.put("player_client_resolution", str5);
                    String str6 = map2.get("player_client_stream_size");
                    if (str6 == null) {
                        str6 = "";
                    }
                    map3.put("player_client_stream_size", str6);
                    String str7 = map2.get("player_client_vr_fov");
                    if (str7 == null) {
                        str7 = "";
                    }
                    map3.put("player_client_vr_fov", str7);
                    String str8 = map2.get("player_client_associate_page");
                    if (str8 == null) {
                        str8 = "";
                    }
                    map3.put("player_client_associate_page", str8);
                    String str9 = map2.get("player_client_biz_domain");
                    if (str9 == null) {
                        str9 = "";
                    }
                    map3.put("player_client_biz_domain", str9);
                    String str10 = map2.get("super_resolution_enabled");
                    if (str10 == null) {
                        str10 = "";
                    }
                    map3.put("super_resolution_enabled", str10);
                    String str11 = map2.get("sharpen_enabled");
                    if (str11 == null) {
                        str11 = "";
                    }
                    map3.put("sharpen_enabled", str11);
                    String str12 = map2.get("texture_render_enabled");
                    if (str12 == null) {
                        str12 = "";
                    }
                    map3.put("texture_render_enabled", str12);
                    String str13 = map2.get("p2p_play_enabled");
                    if (str13 == null) {
                        str13 = "";
                    }
                    map3.put("p2p_play_enabled", str13);
                    String str14 = map2.get("player_client_count");
                    if (str14 == null) {
                        str14 = "";
                    }
                    map3.put("player_client_count", str14);
                    String str15 = map2.get("player_client_pulling_stream_count");
                    if (str15 == null) {
                        str15 = "";
                    }
                    map3.put("player_client_pulling_stream_count", str15);
                    String str16 = map2.get("player_client_playing_count");
                    if (str16 == null) {
                        str16 = "";
                    }
                    map3.put("player_client_playing_count", str16);
                    String str17 = map2.get("audio_render_rms_db");
                    if (str17 == null) {
                        str17 = "";
                    }
                    map3.put("audio_render_rms_db", str17);
                    String str18 = map2.get("audio_decoder_rms_db");
                    if (str18 != null) {
                        str2 = str18;
                    }
                    map3.put("audio_decoder_rms_db", str2);
                }
            });
        }
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0Uqz
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                if (c934960aKR != null) {
                    HashMap map2 = (HashMap) map;
                    map2.put("current_pythia_scroe", String.valueOf(c934960aKR.LJJLIIIJLJLI));
                    map2.put("stable_pythia_scroe", String.valueOf(c934960aKR.LJJLIIIJLLLLLLLZ));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0ZYx
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                ILivePlayerClient currentClient;
                LiveCoreSDKData.Quality next;
                String str;
                String string;
                if (c934960aKR == null || (currentClient = LivePlatformPlayerManager.getCurrentClient()) == null) {
                    return;
                }
                String currentResolution = currentClient.getCurrentResolution();
                int autoResolutionState = currentClient.getAutoResolutionState();
                AudienceVideoResolutionManager.LIZ.getClass();
                Iterator<LiveCoreSDKData.Quality> it = AudienceVideoResolutionManager.LIZJ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(next.sdkKey, currentResolution)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LiveCoreSDKData.Quality quality = next;
                HashMap map2 = (HashMap) map;
                map2.put("result_sdk_key", currentResolution);
                map2.put("auto_resolution_state", String.valueOf(autoResolutionState));
                if (quality == null || (str = quality.name) == null) {
                    str = "unknown";
                }
                map2.put("resolution_ui_name", str);
                if (quality == null || (string = Integer.valueOf(quality.fps).toString()) == null) {
                    string = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                map2.put("resolution_fps", string);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C934960aKR r18) {
        /*
            Method dump skipped, instructions count: 959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C934890aKK.LIZ(X.0aKR):void");
    }
}
