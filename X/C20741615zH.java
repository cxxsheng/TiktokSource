package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15zH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20741615zH {
    public static final /* synthetic */ int LJIIJ = 0;
    public final Fragment LIZ;
    public final FeedParam LIZIZ;
    public PoiStruct LIZJ;
    public PoiStruct LIZLLL;
    public final IPoiService LJ;
    public boolean LJFF;
    public String LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;

    public final String LIZ() {
        Context context;
        String city;
        LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-feed_bottom_persenter_calculate_distance"));
        if (!this.LJ.LJJJJIZL(locationFromCache, this.LIZLLL)) {
            PoiStruct poiStruct = this.LIZLLL;
            if (poiStruct == null || (city = poiStruct.getCity()) == null) {
                return "";
            }
            return city;
        }
        Fragment fragment = this.LIZ;
        if (fragment == null || (context = fragment.getContext()) == null) {
            return "";
        }
        return this.LJ.LLD(context, this.LIZLLL, locationFromCache);
    }

    public final void LIZJ() {
        String eventType;
        String str;
        String serviceType;
        PoiExtJsonStruct poiExtJsonStruct;
        String strOptString;
        JSONObject jSONObject;
        String str2 = ProfileManager.VERSION;
        String str3 = "";
        String str4 = "poi_page";
        if (Intrinsics.areEqual("map_mode", this.LIZIZ.getScene())) {
            eventType = "poi_map_page";
        } else if (this.LIZIZ.getSceneType() != 22) {
            eventType = "poi_page";
        } else {
            eventType = this.LIZIZ.getEventType();
            if (eventType == null) {
                eventType = this.LIZIZ.getEnterFrom();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEnterFrom(...)");
            }
        }
        String str5 = null;
        if (this.LJFF) {
            str = "click_ogc_video";
        } else if (Intrinsics.areEqual(this.LIZIZ.getPoiFeedParam().getPoiModuleName(), "general_video")) {
            Map<String, String> poiFeedGrouponParams = this.LIZIZ.getPoiFeedParam().getPoiFeedGrouponParams();
            if (poiFeedGrouponParams != null) {
                str = poiFeedGrouponParams.get("enter_method");
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                str = "click_sign_module";
            } else {
                Intrinsics.checkNotNull(str);
            }
        } else {
            str = "click_downright_video_button";
        }
        try {
            if (TextUtils.equals(str, "click_sign_module") && TextUtils.equals("poi_page", eventType)) {
                String sessionId = this.LIZIZ.getPoiFeedParam().getSessionId();
                if (sessionId == null) {
                    sessionId = "";
                }
                JSONObject jSONObjectLJ = C167H.LJ(sessionId);
                if (jSONObjectLJ == null || (strOptString = jSONObjectLJ.optString("life_extra_info")) == null || !ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(strOptString)) {
                    jSONObject = new JSONObject("{}");
                } else {
                    jSONObject = new JSONObject(strOptString);
                }
                jSONObject.put("previous_module", "general_video");
                HashMap map = new HashMap();
                String sessionId2 = this.LIZIZ.getPoiFeedParam().getSessionId();
                if (sessionId2 == null) {
                    sessionId2 = "";
                }
                C167H.LJII(sessionId2, map);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.de.bot.bot20", "mserbtcl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
        PoiStruct poiStruct = this.LIZLLL;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        String previousPage = this.LIZIZ.getPreviousPage();
        if (previousPage != null) {
            str4 = previousPage;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str4);
        eventMapBuilderNewBuilder.appendParamIfNotNull(Scene.SCENE_SERVICE, this.LIZIZ.getScene());
        PoiStruct poiStruct2 = this.LIZLLL;
        if (poiStruct2 != null) {
            str5 = poiStruct2.poiId;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str5);
        eventMapBuilderNewBuilder.appendParam("group_id", this.LJI);
        eventMapBuilderNewBuilder.appendParam("author_id", this.LJII);
        eventMapBuilderNewBuilder.appendParam("video_like", this.LJIIIZ);
        String sessionId3 = this.LIZIZ.getPoiFeedParam().getSessionId();
        if (sessionId3 == null) {
            sessionId3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", sessionId3);
        PoiStruct poiStruct3 = this.LIZLLL;
        if (poiStruct3 == null || (poiExtJsonStruct = poiStruct3.poiJsonStruct) == null || (serviceType = poiExtJsonStruct.getServiceType()) == null) {
            serviceType = "";
        }
        eventMapBuilderNewBuilder.appendParam("service_type", serviceType);
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", this.LIZIZ.getPoiFeedParam().getPreviousEnterFrom());
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", this.LIZIZ.getPoiFeedParam().getPreviousEnterMethod());
        eventMapBuilderNewBuilder.appendParam("previous_module", this.LIZIZ.getPoiFeedParam().getPoiModuleName());
        String pagePoiId = this.LIZIZ.getPagePoiId();
        if (pagePoiId == null) {
            pagePoiId = "";
        }
        eventMapBuilderNewBuilder.appendParam("page_poi_id", pagePoiId);
        String pagePoiBackendType = this.LIZIZ.getPagePoiBackendType();
        if (pagePoiBackendType == null) {
            pagePoiBackendType = "";
        }
        eventMapBuilderNewBuilder.appendParam("page_poi_backend_type", pagePoiBackendType);
        String pagePoiDeviceSameCity = this.LIZIZ.getPoiFeedParam().getPagePoiDeviceSameCity();
        if (pagePoiDeviceSameCity != null) {
            str3 = pagePoiDeviceSameCity;
        }
        eventMapBuilderNewBuilder.appendParam("page_poi_device_samecity", str3);
        eventMapBuilderNewBuilder.appendParam("enter_hot_item_feed_page", this.LIZIZ.getPoiFeedParam().getEnterHotItemFeedPage());
        eventMapBuilderNewBuilder.appendParam("from_group_id", this.LJI);
        eventMapBuilderNewBuilder.appendParam("sort_id", this.LIZIZ.getPoiFeedParam().getSortId());
        if (Intrinsics.areEqual(this.LIZIZ.getPoiFeedParam().getPoiModuleName(), "general_video")) {
            if (this.LJIIIIZZ) {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_video", str2);
            Map<String, String> poiFeedGrouponParams2 = this.LIZIZ.getPoiFeedParam().getPoiFeedGrouponParams();
            if (poiFeedGrouponParams2 != null) {
                for (Map.Entry<String, String> entry : poiFeedGrouponParams2.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getValue())) {
                        eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        iPoiMobServiceLJJIJIL.LJIILIIL(poiStruct, "click_service_btn", eventMapBuilderNewBuilder);
    }

    public C20741615zH(Fragment fragment, FeedParam params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = fragment;
        this.LIZIZ = params;
        this.LJ = PoiServiceImpl.LLJJJJLIIL();
        this.LJI = "";
        this.LJII = "";
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        Object objCreateFailure;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", str2);
        if (str3 != null) {
            try {
                Object objFromJson = GsonUtil.getGson().fromJson(str3, new TypeToken<Map<String, ? extends String>>() { // from class: X.01oR
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.de.bot.bot20", "mbotbarinn", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        if (str4 != null) {
            linkedHashMap.put("click_position", str4);
        }
        C1002310c54.LIZJ(str, linkedHashMap);
    }
}
