package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16yS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20991316yS {
    public final IRoom LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public final C20949616rj LJI;
    public int LJII;

    public final HashMap<String, Object> LIZJ() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("interact_first_video_time_interval", Long.valueOf(this.LJ));
        map.put("interact_first_frame_render_interval", Long.valueOf(this.LJFF));
        map.put("interact_start_join_channel_time_interval", Long.valueOf(this.LIZLLL));
        map.put("interact_join_channel_success_time_interval", Long.valueOf(this.LIZJ));
        map.put(Scene.SCENE_SERVICE, Integer.valueOf(this.LJII));
        IStreamUrlExtra streamUrlExtraSafely = this.LIZ.getStreamUrlExtraSafely();
        if (streamUrlExtraSafely != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(streamUrlExtraSafely.getWidthFlex());
            sb.append('-');
            sb.append(streamUrlExtraSafely.getWidthFlex());
            map.put("push_stream_info", StringBuilderCache.release(sb));
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.core.monitor.LiveTracingMonitorKt.EventModule LIZLLL() {
        /*
            r7 = this;
            X.16mz r0 = X.C20936616pd.LIZ()
            r4 = 0
            if (r0 == 0) goto L86
            androidx.lifecycle.MutableLiveData r0 = r0.Cg()
            if (r0 == 0) goto L86
            java.lang.Object r2 = r0.getValue()
            X.16sl r2 = (X.AbstractC20956016sl) r2
            if (r2 == 0) goto L87
            int r3 = r2.LIZIZ
        L17:
            boolean r1 = X.C0QEH.LIZ()
            r6 = 7
            r0 = 1
            if (r1 == 0) goto L31
            if (r2 == 0) goto L28
            int r1 = r2.LIZJ
            if (r1 == r0) goto L2f
            r0 = 2
            if (r1 == r0) goto L2f
        L28:
            r3 = 7
        L29:
            r6 = r3
        L2a:
            com.bytedance.android.live.core.monitor.LiveTracingMonitorKt$EventModule r0 = com.bytedance.android.live.core.monitor.LiveTracingMonitorKt.LIZ(r6)
            return r0
        L2f:
            r3 = 1
            goto L29
        L31:
            if (r3 != 0) goto L29
            X.16di r0 = X.C20936616pd.LIZJ()
            if (r0 == 0) goto L50
            X.16yR r0 = r0.LJLJLJ()
            if (r0 == 0) goto L50
            X.16yq r5 = r0.LJJIIZI()
            if (r5 == 0) goto L50
            java.lang.Object r1 = r5.LIZ
            boolean r0 = r1 instanceof X.InterfaceC406280Fpf
            if (r0 == 0) goto L5f
            boolean r0 = r1 instanceof X.C0P7B
            if (r0 == 0) goto L50
            r4 = r1
        L50:
            X.0P6w r0 = X.C0P7B.LLLIZZ
            r0.getClass()
            X.0P7B r0 = X.C643790P6w.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L7d
            r6 = 1
            goto L2a
        L5f:
            java.lang.Class<X.16fB> r0 = X.InterfaceC20871816fB.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.16fB r0 = (X.InterfaceC20871816fB) r0
            X.0P6F r2 = r0.getFactory()
            java.lang.Class<X.0P7B> r0 = X.C0P7B.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r0 = r5.LIZIZ
            java.lang.Object r1 = r2.LJ(r1, r0)
            boolean r0 = r1 instanceof X.C0P7B
            if (r0 == 0) goto L50
            r4 = r1
            goto L50
        L7d:
            X.0P7B r0 = X.C643790P6w.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L29
            goto L2a
        L86:
            r2 = r4
        L87:
            int r3 = r7.LJII
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20991316yS.LIZLLL():com.bytedance.android.live.core.monitor.LiveTracingMonitorKt$EventModule");
    }

    public C20991316yS(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = room;
        this.LIZIZ = "ttlive_anchor_link_rtc";
        this.LJI = new C20949616rj(room);
        this.LJII = 1;
    }

    public final void LJFF(String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        HashMap<String, Object> mapLIZJ = LIZJ();
        mapLIZJ.put("req_src", reqSrc);
        this.LJI.LJIJ(LIZLLL(), "rtc_ext_info_empty", mapLIZJ, false);
    }

    public final void LJIIIIZZ(String linkId) {
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        this.LJI.LJIJJLI(LIZLLL(), "first_remote_audio_of_uid", linkId, LIZJ(), 0, "");
    }

    public final void LJI(int i) {
        String str;
        HashMap<String, Object> mapLIZJ = LIZJ();
        if (i == 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLIZJ.put("switch_success", str);
        this.LJI.LJIJJLI(LIZLLL(), "switch_mix_type", "", mapLIZJ, 0, "");
    }

    public final void LJIIL(long j) {
        if (j < 0 && j != -5) {
            this.LJI.LJIJJLI(LIZLLL(), "login_error", "", LIZJ(), (int) j, "");
        }
    }

    public final void LJII(long j, String str) {
        String str2 = str;
        C20949616rj c20949616rj = this.LJI;
        LiveTracingMonitorKt.EventModule eventModuleLIZLLL = LIZLLL();
        int i = (int) j;
        if (str2 == null) {
            str2 = "";
        }
        c20949616rj.LJIJJLI(eventModuleLIZLLL, "did_occur_error", "", LIZJ(), i, str2);
    }

    public final void LJIIIZ(int i, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        HashMap<String, Object> mapLIZJ = LIZJ();
        mapLIZJ.put("target_room_id", roomId);
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onForwardStreamFailed ");
        sb.append(i);
        sb.append(' ');
        sb.append(roomId);
        ALogger.e(str, StringBuilderCache.release(sb));
        this.LJI.LJIJJLI(LIZLLL(), "start_forward_stream_failed", "", mapLIZJ, i, "");
    }

    public final void LJIIJ(int i, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        HashMap<String, Object> mapLIZJ = LIZJ();
        mapLIZJ.put("target_room_id", roomId);
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onForwardStreamStop ");
        sb.append(i);
        sb.append(' ');
        sb.append(roomId);
        ALogger.e(str, StringBuilderCache.release(sb));
        this.LJI.LJIJJLI(LIZLLL(), "stop_forward_stream", "", mapLIZJ, i, "");
    }

    public final void LJIIJJI(int i, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        HashMap<String, Object> mapLIZJ = LIZJ();
        mapLIZJ.put("target_room_id", roomId);
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onForwardStreamSuccess ");
        sb.append(i);
        sb.append(' ');
        sb.append(roomId);
        ALogger.e(str, StringBuilderCache.release(sb));
        this.LJI.LJIJJLI(LIZLLL(), "start_forward_stream_success", "", mapLIZJ, i, "");
    }

    public final void LJIILIIL(String linkId, boolean z) {
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        HashMap<String, Object> mapLIZJ = LIZJ();
        mapLIZJ.put("mute_state", Boolean.valueOf(z));
        this.LJI.LJIJJLI(LIZLLL(), "remote_audio_state", linkId, mapLIZJ, 0, "");
    }

    public final void LJIILJJIL(String linkId, boolean z) {
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        HashMap<String, Object> mapLIZJ = LIZJ();
        mapLIZJ.put("mute_state", Boolean.valueOf(z));
        this.LJI.LJIJJLI(LIZLLL(), "remote_video_state", linkId, mapLIZJ, 0, "");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoteMuteVideo ");
        sb.append(linkId);
        sb.append(' ');
        sb.append(z);
        ALogger.i(str, StringBuilderCache.release(sb));
    }

    public final void LIZ(Object obj, Object obj2) {
        Object objLLIFFJFJJ;
        C20991216yR c20991216yRLJLJLJ;
        if (obj != null && obj2 != null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        InterfaceC20862716di interfaceC20862716diLIZJ = C20936616pd.LIZJ();
        if (interfaceC20862716diLIZJ == null || (c20991216yRLJLJLJ = interfaceC20862716diLIZJ.LJLJLJ()) == null || (objLLIFFJFJJ = c20991216yRLJLJLJ.LLIFFJFJJ()) == null) {
            objLLIFFJFJJ = 0L;
        }
        jSONObject.put("channel_id", objLLIFFJFJJ);
        if (obj == null) {
            C20936616pd.LJFF().LJFF(LIZLLL(), "empty_linkid_on_first_frame_render", jSONObject);
        }
        if (obj2 == null) {
            C20936616pd.LJFF().LJFF(LIZLLL(), "empty_frame_on_first_frame_render", jSONObject);
        }
    }

    public final void LIZIZ(String str, List list) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0PA4) it.next()).getRoomId());
        }
        map.put("forward_rooms", arrayList.toString());
        map.put("req_from", str);
        ArrayList arrayList2 = (ArrayList) list;
        if (arrayList2.size() > 3) {
            this.LJI.LJJ(LIZLLL(), "forward_too_many_rooms", map, 0, str, new HashMap());
        }
        if (arrayList2.isEmpty()) {
            this.LJI.LJJ(LIZLLL(), "empty_forward_room_list", map, 0, str, new HashMap());
        }
    }

    public final void LJIILL(C20933316p6 params, String str) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = System.currentTimeMillis();
        this.LJFF = 0L;
        this.LIZJ = 0L;
        this.LJ = 0L;
        HashMap<String, Object> mapLIZJ = LIZJ();
        if (str == null) {
            str = "";
        }
        mapLIZJ.put("rtc_ext_info", str);
        if (params.LIZ) {
            if (C0QEJ.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call monitor start_interact_streaming with extra map: ");
                sb.append(mapLIZJ);
                C21223317um.LIZJ(4, "rev_kibana_log", StringBuilderCache.release(sb), null);
                this.LJI.LJIJJ("start_interact_streaming_test");
            }
            this.LJI.LJIJ(LIZLLL(), "start_interact_streaming", mapLIZJ, false);
        } else {
            if (C0QEJ.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("call monitor join_channel_in_advance with extra map: ");
                sb2.append(mapLIZJ);
                C21223317um.LIZJ(4, "rev_kibana_log", StringBuilderCache.release(sb2), null);
                this.LJI.LJIJJ("join_channel_in_advance_test");
            }
            this.LJI.LJIJ(LIZLLL(), "join_channel_in_advance", mapLIZJ, false);
        }
        String str2 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startEngine params=");
        sb3.append(params);
        ALogger.w(str2, StringBuilderCache.release(sb3));
    }

    public final void LJ(String str, String str2, int i, int i2, Map<String, ? extends Object> map, C20991416yT c20991416yT) {
        String str3;
        int iOptInt;
        float f;
        List<C20991716yW> listLJIIIZ;
        if (i2 != 0 && i != 0 && !TextUtils.isEmpty(str)) {
            HashMap<String, Object> mapLIZJ = LIZJ();
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            mapLIZJ.put("rtc_params", str3);
            if (str2 == null) {
                str2 = "";
            }
            mapLIZJ.put("update_src", str2);
            mapLIZJ.put("self_layer_width", Integer.valueOf(i));
            mapLIZJ.put("self_layer_height", Integer.valueOf(i2));
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("live_rtc_video_param");
                String strOptString = jSONObject.optString("rtc_business_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("rtc_video_param_mode");
                    int iOptInt3 = -1;
                    int size = 0;
                    if (iOptInt2 != 1) {
                        if (iOptInt2 != 3) {
                            iOptInt = 0;
                        } else {
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rtc_video_param_1v1_client");
                            if (jSONObjectOptJSONObject2 != null) {
                                iOptInt = jSONObjectOptJSONObject2.optInt("width");
                                iOptInt3 = jSONObjectOptJSONObject2.optInt("height");
                            } else {
                                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("rtc_video_param_1v1_server");
                                if (jSONObjectOptJSONObject3 != null) {
                                    iOptInt = jSONObjectOptJSONObject3.optInt("width");
                                    iOptInt3 = jSONObjectOptJSONObject3.optInt("height");
                                } else {
                                    iOptInt = 0;
                                }
                            }
                        }
                    } else {
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("rtc_video_param_server_define");
                        if (jSONObjectOptJSONObject4 != null) {
                            iOptInt = jSONObjectOptJSONObject4.optInt("width");
                            iOptInt3 = jSONObjectOptJSONObject4.optInt("height");
                        } else {
                            iOptInt = 0;
                        }
                    }
                    mapLIZJ.put("update_rtc_width", Integer.valueOf(iOptInt));
                    mapLIZJ.put("update_rtc_height", Integer.valueOf(iOptInt3));
                    if (c20991416yT != null && (listLJIIIZ = c20991416yT.LJIIIZ()) != null) {
                        size = listLJIIIZ.size();
                    }
                    mapLIZJ.put("rtc_user_size", Integer.valueOf(size + 1));
                    mapLIZJ.put("ext_rtc_business_id", strOptString);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iOptInt);
                    sb.append('*');
                    sb.append(iOptInt3);
                    mapLIZJ.put("ext_rtc_resolution", StringBuilderCache.release(sb));
                    if (map != null) {
                        mapLIZJ.putAll(map);
                    }
                    if (iOptInt != 0) {
                        f = ((iOptInt3 * 1.0f) / iOptInt) - ((i2 * 1.0f) / i);
                    } else {
                        f = 0.0f;
                    }
                    C20991616yV c20991616yV = C20991616yV.LIZ;
                    c20991616yV.getClass();
                    if (f > ((Number) C20991616yV.LJI.getValue(c20991616yV, C20991616yV.LIZIZ[4])).floatValue()) {
                        this.LJI.LJIJ(LIZLLL(), "pushstream_resolution_redundancy", mapLIZJ, false);
                    }
                    this.LJI.LJIJ(LIZLLL(), "switch_rtc_and_livecore_ext_info", mapLIZJ, true);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev4.rt.anc118", "mopusres10", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("e = ");
                sb2.append(e);
                ALogger.e("monitorPushResolution", StringBuilderCache.release(sb2));
            }
        }
    }
}
