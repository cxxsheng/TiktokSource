package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_EFFECT_PARAMS_PERFORMANCE_REPORT;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.performance.LiveRoomNumberCounter;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0UtM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790770UtM {
    public final ArrayList<InterfaceC789240Uqt> LIZ;
    public final ArrayList<InterfaceC789240Uqt> LIZIZ;
    public final C929610aBo LIZJ;

    public C790770UtM(final C790740UtJ c790740UtJ) {
        ArrayList<InterfaceC789240Uqt> arrayList = new ArrayList<>();
        this.LIZ = arrayList;
        ArrayList<InterfaceC789240Uqt> arrayList2 = new ArrayList<>();
        this.LIZIZ = arrayList2;
        this.LIZJ = new C929610aBo();
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKJ
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                Object obj;
                Object obj2;
                String str;
                Room currentRoom;
                if (c934960aKR != null) {
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
                    if (filter != null) {
                        filter.filter(map);
                    }
                    if (filter2 != null) {
                        filter2.filter(map);
                    }
                    if (c934960aKR.LIZ) {
                        HashMap map2 = (HashMap) map;
                        if (!map2.containsKey("room_id") && (currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom()) != null) {
                            map2.put("room_id", String.valueOf(currentRoom.getId()));
                        }
                    }
                    if (c934960aKR.LIZ) {
                        HashMap map3 = (HashMap) map;
                        if (!map3.containsKey("anchor_id")) {
                            IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
                            if (currentUser instanceof User) {
                                map3.put("anchor_id", ((User) currentUser).getIdString());
                            }
                        }
                    }
                    if (c934960aKR.LIZ) {
                        ((HashMap) map).put("is_multi_process", String.valueOf(c934960aKR.LIZIZ));
                    }
                    boolean z = c934960aKR.LIZJ;
                    String str2 = ProfileManager.VERSION;
                    if (z) {
                        ((HashMap) map).put("is_restart_broadcast", ProfileManager.VERSION);
                    }
                    HashMap map4 = (HashMap) map;
                    map4.put(Scene.SCENE_SERVICE, c934960aKR.LJI);
                    map4.put("room_type", c934960aKR.LJFF);
                    if (!c934960aKR.LIZ) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map4.put("is_anchor", obj);
                    if (!c934960aKR.LJ) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    map4.put("is_live", obj2);
                    map4.put("draw_room_count", String.valueOf(LiveRoomNumberCounter.getRoomCount()));
                    MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJFF(RoomContext.class);
                    if (!c934960aKR.LIZ && middlewareRoomContext != null) {
                        if (!middlewareRoomContext.LJJJJZI().getValue().booleanValue()) {
                            str2 = "0";
                        }
                        map4.put("is_portrait", str2);
                    }
                    if (c934960aKR.LIZ) {
                        str = "anchor";
                    } else if (C0C7H.LJIIJ().LJIIL()) {
                        str = "guest";
                    } else {
                        str = "user";
                    }
                    map4.put("user_type", str);
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0Uqy
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                if (c934960aKR != null) {
                    ((HashMap) map).put("degrade_state", String.valueOf(c934960aKR.LJZ));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0UtN
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                if (c934960aKR != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("cpu_speed", c934960aKR.LJIILIIL);
                        jSONObject.put("cpu_rate", c934960aKR.LJIIL);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.cpu7", "com9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    HashMap map2 = (HashMap) map;
                    map2.put("cpu", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    map2.put("cpu_rate", String.valueOf(c934960aKR.LJIIL));
                    map2.put("cpu_speed", String.valueOf(c934960aKR.LJIILIIL));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0UtK
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                if (c934960aKR != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("usage", c934960aKR.LJIIZILJ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.gpu2", "com9", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    HashMap map2 = (HashMap) map;
                    map2.put("gpu", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    map2.put("gpu_usage", String.valueOf(c934960aKR.LJIIZILJ));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKQ
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                if (c934960aKR != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("java_total", c934960aKR.LJIL);
                        jSONObject.put("java_free", c934960aKR.LJJ);
                        jSONObject.put("java_used", c934960aKR.LJJI);
                        jSONObject.put("pss_dalvik", c934960aKR.LJIJI);
                        jSONObject.put("pss_native", c934960aKR.LJIJJ);
                        jSONObject.put("pss_total", c934960aKR.LJIJ);
                        jSONObject.put("graphics", c934960aKR.LJJIIZ);
                        jSONObject.put("vmsize", c934960aKR.LJIJJLI);
                        jSONObject.put("java_free_mem", c934960aKR.LJJII);
                        jSONObject.put("native_heap_free_mem", c934960aKR.LJJIII);
                        jSONObject.putOpt("summary_java_heap", Long.valueOf(c934960aKR.LJJIIJ));
                        jSONObject.putOpt("summary_native_heap", Long.valueOf(c934960aKR.LJJIIJZLJL));
                        jSONObject.putOpt("summary_code", Long.valueOf(c934960aKR.LJJIIZI));
                        jSONObject.putOpt("summary_stack", Long.valueOf(c934960aKR.LJJIJ));
                        jSONObject.putOpt("summary_private_other", Long.valueOf(c934960aKR.LJJIJIIJIL));
                        jSONObject.putOpt("summary_system", Long.valueOf(c934960aKR.LJJIJIIJI));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.mem38", "com9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    HashMap map2 = (HashMap) map;
                    map2.put("pss", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    map2.put("pss_app_usage", String.valueOf(c934960aKR.LJIJ));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0Uqu
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                if (c934960aKR != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("value", c934960aKR.LJJJ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.tem25", "com9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ((HashMap) map).put("thermal", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKT
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                Object obj;
                String str = "0";
                if (c934960aKR != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (!c934960aKR.LIZ) {
                            if (!Intrinsics.areEqual("vs_episode", c934960aKR.LJFF)) {
                                if (!c934960aKR.LJJJI) {
                                    obj = "0";
                                } else {
                                    obj = ProfileManager.VERSION;
                                }
                                jSONObject.put("surface_render", obj);
                                jSONObject.put("preview_fps", c934960aKR.LJJJIL);
                                jSONObject.put("real_fps", c934960aKR.LJJJJ);
                                jSONObject.put("pull_cdn_ip", c934960aKR.LJJJJI);
                                jSONObject.put("pull_play_url", c934960aKR.LJJJJIZL);
                                jSONObject.put("pull_download_speed", c934960aKR.LJJJJLI);
                            }
                        } else {
                            jSONObject.put("preview_fps", c934960aKR.LJJJIL);
                            jSONObject.put("in_cap_fps", c934960aKR.LJJJJLL);
                            jSONObject.put("real_fps", c934960aKR.LJJJJ);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.str38", "com9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    HashMap map2 = (HashMap) map;
                    map2.put("stream", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    if (c934960aKR.LJJJI) {
                        str = ProfileManager.VERSION;
                    }
                    map2.put("surface_render", str);
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0UtO
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                if (c934960aKR != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        Map<String, String> map2 = c934960aKR.LJJJJZI;
                        if (map2 != null) {
                            jSONObject.put("cache_hit_ratio", map2.get("cache_hit_ratio"));
                            jSONObject.put("cache_count", map2.get("cache_count"));
                            jSONObject.put("cache_size", map2.get("cache_size"));
                            jSONObject.put("encoded_cache_hit_ratio", map2.get("encoded_cache_hit_ratio"));
                            jSONObject.put("encoded_cache_count", map2.get("encoded_cache_count"));
                            jSONObject.put("encoded_cache_size", map2.get("encoded_cache_size"));
                            jSONObject.put("disk_cache_hit_ratio", map2.get("disk_cache_hit_ratio"));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.fre33", "com9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ((HashMap) map).put("pic_cache", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0aKS
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                if (c934960aKR != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("battery_level", c934960aKR.LJJJLIIL);
                        jSONObject.put("voltage", c934960aKR.LJJJLL);
                        jSONObject.put("battery_scale", c934960aKR.LJJJLZIJ);
                        jSONObject.put("health", c934960aKR.LJJJZ);
                        jSONObject.put("present", c934960aKR.LJJL);
                        jSONObject.put("charge_status", c934960aKR.LJJLI);
                        jSONObject.put("charge_plugged", c934960aKR.LJJLIIIIJ);
                        jSONObject.put("battery_current", c934960aKR.LJJLIIIJ);
                        jSONObject.put("battery_average", c934960aKR.LJJLIIIJILLIZJL);
                        jSONObject.put("battery_energy", c934960aKR.LJJLIIIJJI);
                        jSONObject.put("temperature", c934960aKR.LJJJ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.bat10", "com9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ((HashMap) map).put("battery", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0Uqv
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
            }
        });
        arrayList.add(new InterfaceC789240Uqt(c790740UtJ) { // from class: X.0Uqr
            public final C790740UtJ LIZ;

            {
                this.LIZ = c790740UtJ;
            }

            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                if (this.LIZ != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        for (C788250UpI c788250UpI : this.LIZ.LIZ.values()) {
                            jSONObject.put(c788250UpI.LIZ, c788250UpI.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.mod16", "com9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ((HashMap) map).put("modules", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        });
        arrayList.add(new InterfaceC789240Uqt() { // from class: X.0nR6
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
                            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.eff46", "com9", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    AnchorVideoResolutionManager.LIZ.getClass();
                    map2.put("stream_in_cap_preset", AnchorVideoResolutionManager.LJII);
                    if (jSONObject != null) {
                        if (LIVE_BROADCAST_EFFECT_PARAMS_PERFORMANCE_REPORT.INSTANCE.getValue().booleanValue()) {
                            List<String> list = LiveEffectContext.LJII;
                            List<Sticker> currentSticker = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ);
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentSticker, 10));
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
                                arrayList3.add(Integer.valueOf(provider));
                            }
                            if (!arrayList3.isEmpty()) {
                                jSONObject.put("effect_provide", String.valueOf(((Number) arrayList3.get(0)).intValue()));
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
        arrayList2.add(new InterfaceC789240Uqt() { // from class: X.0aKJ
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                Object obj;
                Object obj2;
                String str;
                Room currentRoom;
                if (c934960aKR != null) {
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
                    if (filter != null) {
                        filter.filter(map);
                    }
                    if (filter2 != null) {
                        filter2.filter(map);
                    }
                    if (c934960aKR.LIZ) {
                        HashMap map2 = (HashMap) map;
                        if (!map2.containsKey("room_id") && (currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom()) != null) {
                            map2.put("room_id", String.valueOf(currentRoom.getId()));
                        }
                    }
                    if (c934960aKR.LIZ) {
                        HashMap map3 = (HashMap) map;
                        if (!map3.containsKey("anchor_id")) {
                            IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
                            if (currentUser instanceof User) {
                                map3.put("anchor_id", ((User) currentUser).getIdString());
                            }
                        }
                    }
                    if (c934960aKR.LIZ) {
                        ((HashMap) map).put("is_multi_process", String.valueOf(c934960aKR.LIZIZ));
                    }
                    boolean z = c934960aKR.LIZJ;
                    String str2 = ProfileManager.VERSION;
                    if (z) {
                        ((HashMap) map).put("is_restart_broadcast", ProfileManager.VERSION);
                    }
                    HashMap map4 = (HashMap) map;
                    map4.put(Scene.SCENE_SERVICE, c934960aKR.LJI);
                    map4.put("room_type", c934960aKR.LJFF);
                    if (!c934960aKR.LIZ) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map4.put("is_anchor", obj);
                    if (!c934960aKR.LJ) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    map4.put("is_live", obj2);
                    map4.put("draw_room_count", String.valueOf(LiveRoomNumberCounter.getRoomCount()));
                    MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJFF(RoomContext.class);
                    if (!c934960aKR.LIZ && middlewareRoomContext != null) {
                        if (!middlewareRoomContext.LJJJJZI().getValue().booleanValue()) {
                            str2 = "0";
                        }
                        map4.put("is_portrait", str2);
                    }
                    if (c934960aKR.LIZ) {
                        str = "anchor";
                    } else if (C0C7H.LJIIJ().LJIIL()) {
                        str = "guest";
                    } else {
                        str = "user";
                    }
                    map4.put("user_type", str);
                }
            }
        });
        arrayList2.add(new InterfaceC789240Uqt() { // from class: X.0aKO
            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) {
                String str;
                if (c934960aKR != null) {
                    HashMap map2 = (HashMap) map;
                    map2.put("avg_fps", String.valueOf(c934960aKR.LJJLIIJ));
                    map2.put("video_stall_count", String.valueOf(c934960aKR.LJLLI));
                    map2.put("video_stall_duration", String.valueOf(c934960aKR.LJLLILLLL));
                    map2.put("total_drop_count", String.valueOf(c934960aKR.LJLJLLL));
                    map2.put("total_drop_time", String.valueOf(c934960aKR.LJLJLJ));
                    map2.put("ui_stall_count", String.valueOf(c934960aKR.LJLJLLL));
                    map2.put("ui_stall_duration", String.valueOf(c934960aKR.LJLJLJ));
                    map2.put("video_ui_total_stall_rate", String.valueOf(c934960aKR.LJJLJLI));
                    map2.put("ui_total_stall_rate", String.valueOf(c934960aKR.LJJLL));
                    map2.put("video_total_stall_rate", String.valueOf(c934960aKR.LJJZZI));
                    map2.put("ui_slight_stall_rate", String.valueOf(c934960aKR.LJLI));
                    map2.put("ui_moderate_stall_rate", String.valueOf(c934960aKR.LJLIIL));
                    map2.put("ui_serious_stall_rate", String.valueOf(c934960aKR.LJLILLLLZI));
                    if (c934960aKR.LJLJJI) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    map2.put("has_stall", str);
                    map2.put("ui_stall_duration_sum", String.valueOf(c934960aKR.LJLLILLLL + c934960aKR.LJLJLJ));
                    map2.put("ui_stall_count_sum", String.valueOf(c934960aKR.LJLLI + c934960aKR.LJLJLLL));
                }
            }
        });
        arrayList2.add(new InterfaceC789240Uqt(c790740UtJ) { // from class: X.0Uqr
            public final C790740UtJ LIZ;

            {
                this.LIZ = c790740UtJ;
            }

            @Override // X.InterfaceC789240Uqt
            public final void LIZ(Map<String, String> map, C934960aKR c934960aKR) throws JSONException {
                if (this.LIZ != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        for (C788250UpI c788250UpI : this.LIZ.LIZ.values()) {
                            jSONObject.put(c788250UpI.LIZ, c788250UpI.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pe.jso2.mod16", "com9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ((HashMap) map).put("modules", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        });
    }
}
