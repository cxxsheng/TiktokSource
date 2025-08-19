package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20788216Gf {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        return "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(X.C16H1 r4) {
        /*
            if (r4 == 0) goto L6
            java.util.List<com.ss.android.ugc.aweme.poi.photopage.model.TabInfo> r0 = r4.f4272m
            if (r0 != 0) goto La
        L6:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        La:
            java.util.Iterator r3 = r0.iterator()
        Le:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.poi.photopage.model.TabInfo r2 = (com.ss.android.ugc.aweme.poi.photopage.model.TabInfo) r2
            java.lang.String r1 = r2.getTabId()
            if (r4 == 0) goto L37
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r4.o
            if (r0 == 0) goto L37
            java.lang.Object r0 = r0.getValue()
        L28:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Le
            java.lang.String r0 = r2.getTabName()
            if (r0 != 0) goto L36
        L34:
            java.lang.String r0 = ""
        L36:
            return r0
        L37:
            r0 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20788216Gf.LIZIZ(X.16H1):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C16H1 r14) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20788216Gf.LJFF(X.16H1):void");
    }

    public static void LIZ(String str, EventMapBuilder eventMapBuilder) {
        String asString;
        try {
            JsonObject asJsonObject = ((JsonObject) GsonUtil.fromJson(str, JsonObject.class)).getAsJsonObject();
            if (asJsonObject == null) {
                asJsonObject = new JsonObject();
            }
            for (String str2 : asJsonObject.keySet()) {
                JsonElement jsonElement = asJsonObject.get(str2);
                if (jsonElement != null) {
                    asString = jsonElement.getAsString();
                } else {
                    asString = null;
                }
                eventMapBuilder.appendParam(str2, asString);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pho28.poi233", "alp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJ(PoiBundle poiBundle, boolean z) {
        String str;
        if (poiBundle != null) {
            boolean zLIZJ = C160M.LIZJ(poiBundle.cityCode);
            String str2 = ProfileManager.VERSION;
            if (!zLIZJ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle.backendType);
            eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.enterId);
            eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", null);
            eventMapBuilderNewBuilder.appendParam("poi_pic_status", poiBundle.poiPicStatus);
            if (!z) {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("award_status", str2);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("click_upload_image", mapBuilder);
        }
    }

    public static void LJIIJ(PoiBundle poiBundle, String tabName) {
        String str;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (poiBundle == null) {
            return;
        }
        if (C160M.LIZJ(poiBundle.cityCode)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.enterId);
        eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle.backendType);
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", poiBundle.from);
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", poiBundle.enterMethod);
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("top_show_tab", mapBuilder);
    }

    public static void LJIIIIZZ(C16H1 viewModel, int i) {
        String str;
        String str2;
        HashMap<? extends String, ? extends String> map;
        String str3;
        String tabName;
        String str4;
        TabInfo tabInfo;
        TabInfo tabInfo2;
        TabInfo tabInfo3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        List<TabInfo> value = viewModel.l.getValue();
        if (value != null && (tabInfo3 = value.get(i)) != null && tabInfo3.getHasMob()) {
            return;
        }
        PoiBundle poiBundle = viewModel.j.getPoiBundle();
        String str5 = null;
        if (poiBundle != null) {
            str = poiBundle.cityCode;
        } else {
            str = null;
        }
        if (C160M.LIZJ(str)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        if (viewModel.j.isHomePoiStyle()) {
            map = new HashMap<>();
            map.put("page_name", "page_album_page");
            map.put("element_type", "be_null");
            map.put("position", "be_null");
            map.put("enter_from", "album_page");
            map.put("extra_params", "be_null");
        } else {
            map = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", viewModel.j.getPoiBackendType());
        eventMapBuilderNewBuilder.appendParam("poi_id", viewModel.j.getPoiId());
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
        PoiBundle poiBundle2 = viewModel.j.getPoiBundle();
        if (poiBundle2 != null) {
            str3 = poiBundle2.enterId;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
        eventMapBuilderNewBuilder.appendParam("tab_order", i + 1);
        List<TabInfo> value2 = viewModel.l.getValue();
        if (value2 != null && (tabInfo2 = value2.get(i)) != null) {
            tabName = tabInfo2.getTabName();
        } else {
            tabName = null;
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        eventMapBuilderNewBuilder.appendParam("poi_pic_mode", viewModel.j.getPoiPicMode());
        if (poiBundle != null) {
            str4 = poiBundle.from;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str4);
        if (poiBundle != null) {
            str5 = poiBundle.enterMethod;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", str5);
        eventMapBuilderNewBuilder.appendParam("top_tab_name", LIZIZ(viewModel));
        eventMapBuilderNewBuilder.appendParam(map);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("show_tab", mapBuilder);
        List<TabInfo> value3 = viewModel.l.getValue();
        if (value3 != null && (tabInfo = value3.get(i)) != null) {
            tabInfo.setHasMob(true);
        }
    }

    public static void LIZLLL(String eventName, PoiBundle poiBundle, C16H1 c16h1) {
        String str;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (poiBundle == null) {
            return;
        }
        if (C160M.LIZJ(poiBundle.cityCode)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle.backendType);
        eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.enterId);
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", poiBundle.from);
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", poiBundle.enterMethod);
        if (c16h1 != null) {
            numValueOf = Integer.valueOf(c16h1.C);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_has_tab", numValueOf);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(eventName, mapBuilder);
    }

    public static void LJIIJJI(PoiBundle poiBundle, String fromTabName, String toTabName) {
        String str;
        Intrinsics.checkNotNullParameter(fromTabName, "fromTabName");
        Intrinsics.checkNotNullParameter(toTabName, "toTabName");
        if (poiBundle == null) {
            return;
        }
        if (C160M.LIZJ(poiBundle.cityCode)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.enterId);
        eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle.backendType);
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", poiBundle.from);
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", poiBundle.enterMethod);
        eventMapBuilderNewBuilder.appendParam("to_tab", toTabName);
        eventMapBuilderNewBuilder.appendParam("from_tab", fromTabName);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("top_switch_tab", mapBuilder);
    }

    public static void LJIIIZ(C16H1 c16h1, int i, int i2) {
        String str;
        String str2;
        HashMap<? extends String, ? extends String> map;
        String str3;
        String tabName;
        String tabName2;
        String str4;
        if (c16h1 == null) {
            return;
        }
        PoiBundle poiBundle = c16h1.j.getPoiBundle();
        String str5 = null;
        if (poiBundle != null) {
            str = poiBundle.cityCode;
        } else {
            str = null;
        }
        if (C160M.LIZJ(str)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        if (c16h1.j.isHomePoiStyle()) {
            map = new HashMap<>();
            map.put("page_name", "page_album_page");
            map.put("element_type", "be_null");
            map.put("position", "be_null");
            map.put("click_position", "be_null");
            map.put("enter_from", "album_page");
            map.put("extra_params", "be_null");
        } else {
            map = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", c16h1.j.getPoiBackendType());
        eventMapBuilderNewBuilder.appendParam("poi_id", c16h1.j.getPoiId());
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
        PoiBundle poiBundle2 = c16h1.j.getPoiBundle();
        if (poiBundle2 != null) {
            str3 = poiBundle2.enterId;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
        eventMapBuilderNewBuilder.appendParam("from_tab_index", i + 1);
        eventMapBuilderNewBuilder.appendParam("to_tab_index", i2 + 1);
        List<TabInfo> value = c16h1.l.getValue();
        if (value != null) {
            tabName = value.get(i).getTabName();
        } else {
            tabName = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_tab", tabName);
        List<TabInfo> value2 = c16h1.l.getValue();
        if (value2 != null) {
            tabName2 = value2.get(i2).getTabName();
        } else {
            tabName2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_tab", tabName2);
        eventMapBuilderNewBuilder.appendParam("poi_pic_mode", c16h1.j.getPoiPicMode());
        if (poiBundle != null) {
            str4 = poiBundle.from;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str4);
        if (poiBundle != null) {
            str5 = poiBundle.enterMethod;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", str5);
        eventMapBuilderNewBuilder.appendParam("top_tab_name", LIZIZ(c16h1));
        eventMapBuilderNewBuilder.appendParam(map);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("switch_tab", mapBuilder);
    }

    public static void LIZJ(String eventName, C16H1 c16h1, List options, String str) {
        PoiAlbumParams poiAlbumParams;
        PoiBundle poiBundle;
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(options, "options");
        if (c16h1 != null && (poiAlbumParams = c16h1.j) != null && (poiBundle = poiAlbumParams.getPoiBundle()) != null) {
            if (C160M.LIZJ(poiBundle.cityCode)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle.backendType);
            eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.enterId);
            eventMapBuilderNewBuilder.appendParam("poi_enter_page", poiBundle.from);
            eventMapBuilderNewBuilder.appendParam("poi_enter_method", poiBundle.enterMethod);
            eventMapBuilderNewBuilder.appendParam("option_list", options);
            eventMapBuilderNewBuilder.appendParam("position", str);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ(eventName, mapBuilder);
        }
    }

    public static void LJII(PoiBundle poiBundle, String enterFrom, int i, int i2, PhotoData photoData, String str, Integer num, String str2, String str3, Boolean bool, Function1 function1, int i3) {
        String str4;
        HashMap<? extends String, ? extends String> map;
        Integer numValueOf;
        String str5;
        String str6 = str2;
        AFLambdaS386S0000000_28 appendParams = function1;
        Boolean bool2 = bool;
        String str7 = str3;
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 32) != 0) {
            str = null;
        }
        if ((i3 & 64) != 0) {
            num = null;
        }
        if ((i3 & 128) != 0) {
            str6 = null;
        }
        if ((i3 & 256) != 0) {
            str7 = null;
        }
        if ((i3 & 2048) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i3 & 4096) != 0) {
            appendParams = AFLambdaS386S0000000_28.get$arr$(125);
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(appendParams, "appendParams");
        if (poiBundle != null && photoData != null && !photoData.getHasMob()) {
            boolean zLIZJ = C160M.LIZJ(poiBundle.cityCode);
            String str8 = ProfileManager.VERSION;
            if (!zLIZJ) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                map = new HashMap<>();
                map.put("page_name", "page_album_page");
                map.put("element_type", "be_null");
                map.put("position", "be_null");
                map.put("enter_from", "album_page");
                map.put("extra_params", "be_null");
            } else {
                map = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("poi_pic_mode", i);
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle.backendType);
            eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str4);
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.enterId);
            eventMapBuilderNewBuilder.appendParam("poi_enter_page", poiBundle.from);
            eventMapBuilderNewBuilder.appendParam("poi_enter_method", poiBundle.enterMethod);
            eventMapBuilderNewBuilder.appendParam("75_full_flag", str6);
            eventMapBuilderNewBuilder.appendParam("pic_score", photoData.getPicScore());
            eventMapBuilderNewBuilder.appendParam("pic_source", photoData.getPicSource());
            eventMapBuilderNewBuilder.appendParam("pic_location", i2 + 1);
            eventMapBuilderNewBuilder.appendParam("tab_name", str);
            if (num != null) {
                numValueOf = Integer.valueOf(num.intValue() + 1);
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("tab_order", numValueOf);
            eventMapBuilderNewBuilder.appendParam("previous_page", str7);
            eventMapBuilderNewBuilder.appendParam("uri", photoData.getUrl());
            if (photoData.getHighlight() == null) {
                str8 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_highlight", str8);
            if (photoData.getMediaType() == 1) {
                str5 = UGCMonitor.TYPE_VIDEO;
            } else {
                str5 = "pic";
            }
            eventMapBuilderNewBuilder.appendParam("section_type", str5);
            eventMapBuilderNewBuilder.appendParam(map);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            appendParams.invoke(eventMapBuilderNewBuilder);
            String picLogParams = photoData.getPicLogParams();
            if (picLogParams != null) {
                LIZ(picLogParams, eventMapBuilderNewBuilder);
            }
            C207613165w.LIZLLL(poiBundle, "show_poi_pic_operation", eventMapBuilderNewBuilder);
            photoData.setHasMob(true);
        }
    }

    public static void LJI(PoiBundle poiBundle, Integer num, String str, int i, PhotoData photoData, String enterFrom, String str2, int i2, String str3, HashMap map, C1015900cQz c1015900cQz, EventType eventType, Boolean bool, Function1 function1, int i3) {
        String isLastPic;
        String str4;
        String str5;
        HashMap<? extends String, ? extends String> map2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Float picScore;
        String picSource;
        Object objValueOf;
        String str11;
        String str12;
        String url;
        String str13;
        String picLogParams;
        String str14 = str;
        AFLambdaS386S0000000_28 appendParams = function1;
        EventType eventType2 = eventType;
        C1015900cQz c1015900cQz2 = c1015900cQz;
        String str15 = str3;
        Boolean bool2 = bool;
        int i4 = i2;
        if ((i3 & 2) != 0) {
            num = null;
        }
        if ((i3 & 4) != 0) {
            str14 = null;
        }
        if ((i3 & 128) != 0) {
            i4 = 0;
        }
        if ((i3 & 256) != 0) {
            str15 = null;
        }
        if ((i3 & 512) != 0) {
            isLastPic = "";
        } else {
            isLastPic = null;
        }
        if ((i3 & 1024) != 0) {
            map = null;
        }
        if ((i3 & 2048) != 0) {
            c1015900cQz2 = null;
        }
        if ((i3 & 4096) != 0) {
            eventType2 = null;
        }
        if ((i3 & 8192) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i3 & 16384) != 0) {
            appendParams = AFLambdaS386S0000000_28.get$arr$(124);
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(isLastPic, "isLastPic");
        Intrinsics.checkNotNullParameter(appendParams, "appendParams");
        if (poiBundle != null) {
            str4 = poiBundle.cityCode;
        } else {
            str4 = null;
        }
        boolean zLIZJ = C160M.LIZJ(str4);
        String str16 = ProfileManager.VERSION;
        if (!zLIZJ) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
            map2 = new HashMap<>();
            map2.put("page_name", "page_album_page");
            map2.put("element_type", "be_null");
            map2.put("position", "be_null");
            map2.put("click_position", "be_null");
            map2.put("enter_from", "album_page");
            map2.put("extra_params", "be_null");
        } else {
            map2 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("poi_pic_mode", i4);
        if (poiBundle != null) {
            str6 = poiBundle.backendType;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", str6);
        if (poiBundle != null) {
            str7 = poiBundle.poiId;
        } else {
            str7 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str7);
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str5);
        if (poiBundle != null) {
            str8 = poiBundle.enterId;
        } else {
            str8 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str8);
        if (poiBundle != null) {
            str9 = poiBundle.from;
        } else {
            str9 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str9);
        if (poiBundle != null) {
            str10 = poiBundle.enterMethod;
        } else {
            str10 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", str10);
        eventMapBuilderNewBuilder.appendParam("75_full_flag", str15);
        if (photoData != null) {
            picScore = photoData.getPicScore();
        } else {
            picScore = null;
        }
        eventMapBuilderNewBuilder.appendParam("pic_score", picScore);
        if (photoData != null) {
            picSource = photoData.getPicSource();
        } else {
            picSource = null;
        }
        eventMapBuilderNewBuilder.appendParam("pic_source", picSource);
        eventMapBuilderNewBuilder.appendParam("pic_location", i + 1);
        eventMapBuilderNewBuilder.appendParam("tab_name", str14);
        if (num == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(num.intValue() + 1);
        }
        eventMapBuilderNewBuilder.appendParam("tab_order", objValueOf);
        eventMapBuilderNewBuilder.appendParam("is_last_pic", isLastPic);
        if (photoData == null || photoData.getHighlight() == null) {
            str16 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_highlight", str16);
        eventMapBuilderNewBuilder.appendParam(map2);
        eventMapBuilderNewBuilder.appendParam("poi_channel", "");
        eventMapBuilderNewBuilder.appendParam("content_type", "top_pic");
        if (poiBundle != null) {
            str11 = poiBundle.awemeid;
        } else {
            str11 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str11);
        if (poiBundle != null) {
            str12 = poiBundle.poiType;
        } else {
            str12 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_type", str12);
        if (photoData != null) {
            url = photoData.getUrl();
        } else {
            url = null;
        }
        eventMapBuilderNewBuilder.appendParam("uri", url);
        if (photoData != null && photoData.getMediaType() == 1) {
            str13 = UGCMonitor.TYPE_VIDEO;
        } else {
            str13 = "pic";
        }
        eventMapBuilderNewBuilder.appendParam("section_type", str13);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        appendParams.invoke(eventMapBuilderNewBuilder);
        if (c1015900cQz2 != null) {
            C1015870cQw.LIZ(eventMapBuilderNewBuilder, c1015900cQz2);
        }
        if (eventType2 != null) {
            C1002310c54.LIZ(eventMapBuilderNewBuilder, eventType2);
        }
        if (photoData != null && (picLogParams = photoData.getPicLogParams()) != null) {
            LIZ(picLogParams, eventMapBuilderNewBuilder);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        C207613165w.LIZLLL(poiBundle, "poi_pic_operation", eventMapBuilderNewBuilder);
    }
}
