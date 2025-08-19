package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520400KMh {
    public static final String[] LIZ = {"id", "index", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "vid", "container_id", "uri"};
    public static volatile ALog.LogInstance LIZIZ;

    public static void LJIIJ(Event event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C520610KNc.LIZJ()) {
            return;
        }
        LJIIZILJ(event, str, null);
    }

    public static void LIZ(String event, Map params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("current_time", String.valueOf(System.currentTimeMillis()));
        Pair pairLIZIZ = LIZIZ(event, params);
        if (LIZIZ == null) {
            LIZIZ = ALog.createInstance("life_service", ApplicationHolder.getApplication());
        }
        ALog.LogInstance logInstance = LIZIZ;
        if (logInstance != null) {
            logInstance.e((String) pairLIZIZ.getFirst(), (String) pairLIZIZ.getSecond());
        }
    }

    public static Pair LIZIZ(String str, Map map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("POI-");
        sb.append("PoiCommentPageKeyAction");
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject(map);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("event:");
        sb2.append(str);
        sb2.append(" params:");
        sb2.append(jSONObject);
        return new Pair(strRelease, StringBuilderCache.release(sb2));
    }

    public static void LIZJ(String event, Map params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("current_time", String.valueOf(System.currentTimeMillis()));
        Pair pairLIZIZ = LIZIZ(event, params);
        if (LIZIZ == null) {
            LIZIZ = ALog.createInstance("life_service", ApplicationHolder.getApplication());
        }
        ALog.LogInstance logInstance = LIZIZ;
        if (logInstance != null) {
            logInstance.i((String) pairLIZIZ.getFirst(), (String) pairLIZIZ.getSecond());
        }
    }

    public static void LJ(Map map, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (ArraysKt___ArraysKt.contains(LIZ, entry.getKey()) && value != null) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        if (z) {
            LIZJ("noti_poiFileDownloadSuccess", linkedHashMap);
        } else {
            LIZ("noti_poiFileDownloadFail", linkedHashMap);
        }
    }

    public static void LJIIIZ(Event event, String str, String str2) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C520610KNc.LIZJ()) {
            return;
        }
        if (str2 == null) {
            str2 = "null";
        }
        LJIIZILJ(event, str, str2);
    }

    public static void LJIIZILJ(Event event, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapParams = event.getMapParams();
        if (mapParams != null) {
            for (Map.Entry<String, Object> entry : mapParams.entrySet()) {
                if (ArraysKt___ArraysKt.contains(LIZ, entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        if (str != null) {
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        }
        if (str2 != null) {
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str2);
            LIZ("noti_poiFileUploadFail", linkedHashMap);
        } else {
            LIZJ("noti_poiFileUploadSuccess", linkedHashMap);
        }
    }

    public static void LJIIL(String containerId, InterfaceC520570KMy params, InterfaceC520580KMz interfaceC520580KMz, int i) {
        String str;
        if ((i & 1) != 0) {
            containerId = "";
        }
        if ((i & 4) != 0) {
            interfaceC520580KMz = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (interfaceC520580KMz == null) {
                str = "jsb_poiInjectCommentPostFile_start";
            } else {
                str = "jsb_poiInjectCommentPostFile_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                List<InterfaceC520540KMv> materials = params.getMaterials();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(materials, 10));
                for (InterfaceC520540KMv interfaceC520540KMv : materials) {
                    arrayList.add(FormatExtensionKtKt.toJSONString(new C0KN1(interfaceC520540KMv.getMediaId(), interfaceC520540KMv.getMediaType().toString(), interfaceC520540KMv.getUri(), interfaceC520540KMv.getVid(), interfaceC520540KMv.getMediaUrl(), null, null, 96)));
                }
                linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("materials", arrayList))));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi23", "rpoiinjcom1pofi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (interfaceC520580KMz != null) {
                linkedHashMap.put("result", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("code", interfaceC520580KMz.getCode()))));
            }
            LIZLLL(containerId, str, null, linkedHashMap, null);
        }
    }

    public static void LIZLLL(String containerId, String event, String str, Map params, Map map) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            params.put(MiPushCommandMessage.KEY_REASON, str);
        }
        if (map != null) {
            params.putAll(map);
        }
        params.put("container_id", containerId);
        if (str == null) {
            LIZJ(event, params);
        } else {
            LIZ(event, params);
        }
    }

    public static void LJFF(String containerId, InterfaceC520100KLd params, C0KLU c0klu, String str, int i) {
        String str2;
        if ((i & 1) != 0) {
            containerId = "";
        }
        if ((i & 4) != 0) {
            c0klu = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (c0klu == null && str == null) {
                str2 = "jsb_poiCommentDraftQueue_start";
            } else {
                str2 = "jsb_poiCommentDraftPicture_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("action", params.getAction()), TuplesKt.to("toCommentId", params.getToCommentId()), TuplesKt.to("isSubmit", Boolean.valueOf(params.isSubmit())), TuplesKt.to("useOpenCreation", params.getUseOpenCreation()))));
            if (c0klu != null) {
                linkedHashMap.put("result", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("code", c0klu.getCode()))));
            }
            LIZLLL(containerId, str2, str, linkedHashMap, null);
        }
    }

    public static void LJII(String containerId, C0KLW params, C0KLV c0klv, String str, int i) {
        String str2;
        String str3 = str;
        if ((i & 1) != 0) {
            containerId = "";
        }
        if ((i & 4) != 0) {
            c0klv = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (c0klv == null && str3 == null) {
                str2 = "jsb_poiDownloadFile_start";
            } else {
                str2 = "jsb_poiDownloadFile_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<C0KLS> urlList = params.getUrlList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urlList, 10));
            for (C0KLS c0kls : urlList) {
                arrayList.add(FormatExtensionKtKt.toJSONString(new C0KN1(c0kls.getId(), null, c0kls.getUri(), null, null, null, c0kls.getUrl(), 58)));
            }
            linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("materials", arrayList))));
            LIZLLL(containerId, str2, str3, linkedHashMap, null);
        }
    }

    public static void LJIILJJIL(String containerId, InterfaceC520450KMm params, C0KN6 c0kn6, String str, int i) {
        String str2;
        if ((i & 1) != 0) {
            containerId = "";
        }
        if ((i & 4) != 0) {
            c0kn6 = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (c0kn6 == null && str == null) {
                str2 = "jsb_poiPublishCommentPost_start";
            } else {
                str2 = "jsb_poiPublishCommentPost_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("rateId", params.getRateId()), TuplesKt.to("rateGrade", params.getRateGrade()), TuplesKt.to("rateContent", params.getRateContent()), TuplesKt.to("noDefaultLanding", params.getNoDefaultLanding()), TuplesKt.to("selfPageShow", params.getSelfPageShow()), TuplesKt.to("useOpenCreation", params.getUseOpenCreation()), TuplesKt.to("challengeID", params.getChallengeID()))));
            LIZLLL(containerId, str2, str, linkedHashMap, null);
        }
    }

    public static void LJIILL(String str, C0KMP params, C0KMR c0kmr, String str2, int i) {
        String str3;
        Number maxVideoCount;
        ArrayList arrayList;
        Unit unit;
        String string;
        String containerId = str;
        String str4 = str2;
        if ((i & 1) != 0) {
            containerId = "";
        }
        if ((i & 4) != 0) {
            c0kmr = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (c0kmr == null && str4 == null) {
                str3 = "jsb_poiUploadFile_start";
            } else {
                str3 = "jsb_poiUploadFile_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("maxImageCount", params.getMaxImageCount());
            C0KMS videoConfig = params.getVideoConfig();
            if (videoConfig == null || (maxVideoCount = videoConfig.getMaxVideoCount()) == null) {
                maxVideoCount = 0;
            }
            pairArr[1] = TuplesKt.to("maxVideoCount", maxVideoCount);
            linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
            if (c0kmr != null) {
                try {
                    List<C0KMU> materials = c0kmr.getMaterials();
                    if (materials != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(materials, 10));
                        for (C0KMU c0kmu : materials) {
                            String id = c0kmu.getId();
                            Number mediaType = c0kmu.getMediaType();
                            if (mediaType != null) {
                                string = mediaType.toString();
                            } else {
                                string = null;
                            }
                            arrayList.add(FormatExtensionKtKt.toJSONString(new C0KN1(id, string, null, null, c0kmu.getPath(), c0kmu.getContentSource(), null, 76)));
                        }
                    } else {
                        arrayList = null;
                    }
                    linkedHashMap.put("result", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("materials", arrayList))));
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi23", "rpoiselass1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            LIZLLL(containerId, str3, str4, linkedHashMap, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.Map] */
    public static void LJIIIIZZ(String str, InterfaceC520530KMu params, InterfaceC520510KMs interfaceC520510KMs, String str2, int i) {
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        Unit unit;
        String string;
        ?? r15;
        String str4 = str2;
        String containerId = str;
        if ((i & 1) != 0) {
            containerId = "";
        }
        String str5 = null;
        str5 = null;
        str = null;
        String str6 = null;
        if ((i & 4) != 0) {
            interfaceC520510KMs = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (interfaceC520510KMs == null && str4 == null) {
                str3 = "jsb_poiEditCommentPostCard_start";
            } else {
                str3 = "jsb_poiEditCommentPostCard_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("hideEditToolbar", params.getHideEditToolbar()), TuplesKt.to("useOpenCreation", params.getUseOpenCreation()))));
            if (interfaceC520510KMs != null) {
                try {
                    List<C0KN0> materials = interfaceC520510KMs.getMaterials();
                    if (materials != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(materials, 10));
                        for (C0KN0 c0kn0 : materials) {
                            String id = c0kn0.getId();
                            Number mediaType = c0kn0.getMediaType();
                            if (mediaType != null) {
                                string = mediaType.toString();
                            } else {
                                string = null;
                            }
                            arrayList.add(FormatExtensionKtKt.toJSONString(new C0KN1(id, string, null, null, c0kn0.getPath(), null, null, 108)));
                        }
                    } else {
                        arrayList = null;
                    }
                    List<InterfaceC520420KMj> imageList = interfaceC520510KMs.getImageList();
                    if (imageList != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList, 10));
                        for (InterfaceC520420KMj interfaceC520420KMj : imageList) {
                            String str7 = str6;
                            String str8 = str6;
                            arrayList2.add(FormatExtensionKtKt.toJSONString(new C0KN1(interfaceC520420KMj.getId(), str7, str8, str8, interfaceC520420KMj.getPath(), interfaceC520420KMj.getContentSource(), str8, 78)));
                            str6 = str8;
                        }
                    } else {
                        arrayList2 = null;
                    }
                    linkedHashMap.put("result", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("materials", arrayList), TuplesKt.to("imageList", arrayList2))));
                    unit = Unit.INSTANCE;
                    str5 = str6;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi23", "rpoiedcom1pocar", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    r15 = str5;
                }
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            r15 = str5;
            LIZLLL(containerId, str3, str4, linkedHashMap, r15);
        }
    }

    public static void LJIIJJI(String str, InterfaceC520550KMw params, C0KNJ c0knj, String str2, int i) {
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        Unit unit;
        String string;
        String str4 = str2;
        String containerId = str;
        if ((i & 1) != 0) {
            containerId = "";
        }
        if ((i & 4) != 0) {
            c0knj = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (c0knj == null && str4 == null) {
                str3 = "jsb_poiGetPresetData_start";
            } else {
                str3 = "jsb_poiGetPresetData_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("supportRecoverDraft", Boolean.valueOf(params.getSupportRecoverDraft())), TuplesKt.to("toCommentId", params.getToCommentId()), TuplesKt.to("hasDraft", Boolean.valueOf(params.getHasDraft())), TuplesKt.to("useOpenCreation", params.getUseOpenCreation()), TuplesKt.to("needEXIF", params.getNeedEXIF()))));
            if (c0knj != null) {
                try {
                    List<C0KN7> materials = c0knj.getMaterials();
                    if (materials != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(materials, 10));
                        for (C0KN7 c0kn7 : materials) {
                            String id = c0kn7.getId();
                            Number mediaType = c0kn7.getMediaType();
                            if (mediaType != null) {
                                string = mediaType.toString();
                            } else {
                                string = null;
                            }
                            arrayList.add(FormatExtensionKtKt.toJSONString(new C0KN1(id, string, c0kn7.getUri(), c0kn7.getVid(), c0kn7.getPath(), null, null, 96)));
                        }
                    } else {
                        arrayList = null;
                    }
                    List<C0KNK> imageList = c0knj.getImageList();
                    if (imageList != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList, 10));
                        for (C0KNK c0knk : imageList) {
                            arrayList2.add(FormatExtensionKtKt.toJSONString(new C0KN1(c0knk.getId(), null, c0knk.getUri(), null, c0knk.getPath(), null, null, 96)));
                        }
                    } else {
                        arrayList2 = null;
                    }
                    linkedHashMap.put("result", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("materials", arrayList), TuplesKt.to("imageList", arrayList2))));
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi23", "rpoigpre13d", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            LIZLLL(containerId, str3, str4, linkedHashMap, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.Map] */
    public static void LJIILIIL(String str, InterfaceC520520KMt params, InterfaceC520500KMr interfaceC520500KMr, String str2, int i) {
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        Unit unit;
        String string;
        ?? r15;
        String str4 = str2;
        String containerId = str;
        if ((i & 1) != 0) {
            containerId = "";
        }
        String str5 = null;
        str5 = null;
        str = null;
        String str6 = null;
        if ((i & 4) != 0) {
            interfaceC520500KMr = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (interfaceC520500KMr == null && str4 == null) {
                str3 = "jsb_poiPreviewImage_start";
            } else {
                str3 = "jsb_poiPreviewImage_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("imageID", params.getImageID()), TuplesKt.to("imageIndex", params.getImageIndex()), TuplesKt.to("useOpenCreation", params.getUseOpenCreation()))));
            if (interfaceC520500KMr != null) {
                try {
                    List<InterfaceC520440KMl> materials = interfaceC520500KMr.getMaterials();
                    if (materials != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(materials, 10));
                        for (InterfaceC520440KMl interfaceC520440KMl : materials) {
                            String id = interfaceC520440KMl.getId();
                            Number mediaType = interfaceC520440KMl.getMediaType();
                            if (mediaType != null) {
                                string = mediaType.toString();
                            } else {
                                string = null;
                            }
                            arrayList.add(FormatExtensionKtKt.toJSONString(new C0KN1(id, string, null, null, interfaceC520440KMl.getPath(), null, null, 108)));
                        }
                    } else {
                        arrayList = null;
                    }
                    List<InterfaceC520380KMf> imageList = interfaceC520500KMr.getImageList();
                    if (imageList != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList, 10));
                        for (InterfaceC520380KMf interfaceC520380KMf : imageList) {
                            String str7 = str6;
                            String str8 = str6;
                            arrayList2.add(FormatExtensionKtKt.toJSONString(new C0KN1(interfaceC520380KMf.getId(), str7, str8, str8, interfaceC520380KMf.getPath(), interfaceC520380KMf.getContentSource(), str8, 78)));
                            str6 = str8;
                        }
                    } else {
                        arrayList2 = null;
                    }
                    linkedHashMap.put("result", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("materials", arrayList), TuplesKt.to("imageList", arrayList2))));
                    unit = Unit.INSTANCE;
                    str5 = str6;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi23", "rpoipre4im", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    r15 = str5;
                }
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            r15 = str5;
            LIZLLL(containerId, str3, str4, linkedHashMap, r15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.Map] */
    public static void LJIILLIIL(String str, InterfaceC520340KMb params, C0KMY c0kmy, String str2, int i) {
        String str3;
        Number maxVideoCount;
        ArrayList arrayList;
        ArrayList arrayList2;
        Unit unit;
        String string;
        ?? r15;
        String str4 = str2;
        String containerId = str;
        if ((i & 1) != 0) {
            containerId = "";
        }
        String str5 = null;
        str5 = null;
        str = null;
        String str6 = null;
        if ((i & 4) != 0) {
            c0kmy = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (c0kmy == null && str4 == null) {
                str3 = "jsb_poiUploadFile_start";
            } else {
                str3 = "jsb_poiUploadFile_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("maxImageCount", params.getMaxImageCount());
            InterfaceC520350KMc videoConfig = params.getVideoConfig();
            if (videoConfig == null || (maxVideoCount = videoConfig.getMaxVideoCount()) == null) {
                maxVideoCount = 0;
            }
            pairArr[1] = TuplesKt.to("maxVideoCount", maxVideoCount);
            pairArr[2] = TuplesKt.to("useOpenCreation", params.getUseOpenCreation());
            pairArr[3] = TuplesKt.to("supportVideo", params.getSupportVideo());
            linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
            if (c0kmy != null) {
                try {
                    List<C0KMX> materials = c0kmy.getMaterials();
                    if (materials != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(materials, 10));
                        for (C0KMX c0kmx : materials) {
                            String id = c0kmx.getId();
                            Number mediaType = c0kmx.getMediaType();
                            if (mediaType != null) {
                                string = mediaType.toString();
                            } else {
                                string = null;
                            }
                            arrayList.add(FormatExtensionKtKt.toJSONString(new C0KN1(id, string, null, null, c0kmx.getPath(), c0kmx.getContentSource(), null, 76)));
                        }
                    } else {
                        arrayList = null;
                    }
                    List<C0KMZ> imageList = c0kmy.getImageList();
                    if (imageList != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList, 10));
                        for (C0KMZ c0kmz : imageList) {
                            String str7 = str6;
                            String str8 = str6;
                            arrayList2.add(FormatExtensionKtKt.toJSONString(new C0KN1(c0kmz.getId(), str7, str8, str8, c0kmz.getPath(), c0kmz.getContentSource(), str8, 78)));
                            str6 = str8;
                        }
                    } else {
                        arrayList2 = null;
                    }
                    linkedHashMap.put("result", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("materials", arrayList), TuplesKt.to("imageList", arrayList2))));
                    unit = Unit.INSTANCE;
                    str5 = str6;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi23", "rpoiupfi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    r15 = str5;
                }
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            r15 = str5;
            LIZLLL(containerId, str3, str4, linkedHashMap, r15);
        }
    }

    public static void LJI(String containerId, C0KN2 params, C0KN5 c0kn5, String str, Map map, int i) {
        String str2;
        String str3 = "";
        if ((i & 1) != 0) {
            containerId = "";
        }
        if ((i & 4) != 0) {
            c0kn5 = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            map = null;
        }
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C520610KNc.LIZJ()) {
            if (c0kn5 == null && str == null) {
                str2 = "jsb_poiCommentDraftPicture_start";
            } else {
                str2 = "jsb_poiCommentDraftQueue_end";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("request_params", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("action", params.getAction()), TuplesKt.to("poiDrafts", params.getPoiDrafts()))));
            if (c0kn5 != null) {
                String poiDrafts = c0kn5.getPoiDrafts();
                if (poiDrafts != null) {
                    str3 = poiDrafts;
                }
                linkedHashMap.put("result", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("poiDrafts", str3))));
            }
            LIZLLL(containerId, str2, str, linkedHashMap, map);
        }
    }
}
