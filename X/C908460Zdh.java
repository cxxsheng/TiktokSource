package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.resolution.PredictResolutionStrategy;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908460Zdh implements InterfaceC911610Zim {
    public static List<? extends LiveCoreSDKData.Quality> c;
    public static final HashMap<Integer, String> l;

    /* renamed from: m, reason: collision with root package name */
    public static volatile String f2680m;
    public static final C908460Zdh a = new C908460Zdh();
    public static final JSONObject b = new JSONObject();
    public static final ArrayList<String> d = new ArrayList<>();
    public static String e = "";
    public static String f = "";
    public static String g = "";
    public static final String h = "";
    public static String i = "";
    public static final LinkedList<Long> j = new LinkedList<>();
    public static final HashMap<String, String> k = MapsKt__MapsKt.hashMapOf(TuplesKt.to("标清", "标清 360P"), TuplesKt.to("高清", "高清 480P"), TuplesKt.to("超清", "超清 720P"), TuplesKt.to("蓝光", "蓝光 1080P"), TuplesKt.to("原画", "原画"), TuplesKt.to("ld", "标清 360P"), TuplesKt.to("sd", "高清 480P"), TuplesKt.to("hd", "超清 720P"), TuplesKt.to("uhd", "蓝光 1080P"), TuplesKt.to("origin", "原画"), TuplesKt.to("hdr", "音画增强"));

    static {
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("标清", "ld"), TuplesKt.to("高清", "sd"), TuplesKt.to("超清", "hd"), TuplesKt.to("蓝光", "uhd"), TuplesKt.to("原画", "origin"));
        l = MapsKt__MapsKt.hashMapOf(TuplesKt.to(0, "start"), TuplesKt.to(1, "playing"));
        f2680m = "";
    }

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
        int type;
        String room_id;
        PredictResolutionStrategy predictResolutionStrategy;
        String room_id2;
        int iIs_changed;
        ILivePlayerClient iLivePlayerClientPlayer;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
        String str = "";
        if (iLivePlatformPlayerCurRoomPlayer != null && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer.player()) != null) {
            linkedHashMap.put("resolution_result_room_id", g);
            linkedHashMap.put("predict_resolution", "");
            String currentResolution = k.get(iLivePlayerClientPlayer.getCurrentResolution());
            if (currentResolution == null) {
                currentResolution = iLivePlayerClientPlayer.getCurrentResolution();
            }
            linkedHashMap.put("current_resolution", currentResolution);
            linkedHashMap.put("quality_list", d.toString());
            String str2 = h;
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put("room_tag", str2);
            String str3 = i;
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("anchor_id", str3);
            linkedHashMap.put("resolution_code", String.valueOf(!Intrinsics.areEqual(Boolean.valueOf(inferResponse.LIZ), Boolean.TRUE) ? 1 : 0));
            linkedHashMap.put("liveai_resolution_playerState", f);
        }
        if (inferResponse.LIZ && (inferResponse instanceof C908470Zdi)) {
            C908470Zdi c908470Zdi = (C908470Zdi) inferResponse;
            String str4 = c908470Zdi.LJIIIIZZ;
            if (str4 == null) {
                str4 = "";
            }
            f2680m = str4;
            if (f2680m.length() > 0) {
                PredictResolutionStrategy predictResolutionStrategy2 = c908470Zdi.LJII;
                if (predictResolutionStrategy2 != null) {
                    type = predictResolutionStrategy2.getType();
                } else {
                    type = 0;
                }
                linkedHashMap.put("resolution_result_type", String.valueOf(type));
                PredictResolutionStrategy predictResolutionStrategy3 = c908470Zdi.LJII;
                if (predictResolutionStrategy3 != null) {
                    room_id = predictResolutionStrategy3.getRoom_id();
                } else {
                    room_id = null;
                }
                if (Intrinsics.areEqual(room_id, "") || (predictResolutionStrategy = c908470Zdi.LJII) == null || (room_id2 = predictResolutionStrategy.getRoom_id()) == null) {
                    room_id2 = g;
                }
                linkedHashMap.put("liveai_resolution_result_room_id", room_id2);
                String str5 = k.get(f2680m);
                if (str5 == null) {
                    str5 = f2680m;
                }
                linkedHashMap.put("predict_resolution", str5);
                PredictResolutionStrategy predictResolutionStrategy4 = c908470Zdi.LJII;
                if (predictResolutionStrategy4 != null) {
                    iIs_changed = predictResolutionStrategy4.is_changed();
                } else {
                    iIs_changed = 0;
                }
                linkedHashMap.put("predict_resolution_is_changed", String.valueOf(iIs_changed));
                linkedHashMap.put("resolution_code", String.valueOf(c908470Zdi.LJFF));
                String str6 = c908470Zdi.LJI;
                if (str6 != null) {
                    str = str6;
                }
                linkedHashMap.put("resolution_message", str);
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_liveai_resolution_predict", linkedHashMap, new Object[0]);
    }
}
