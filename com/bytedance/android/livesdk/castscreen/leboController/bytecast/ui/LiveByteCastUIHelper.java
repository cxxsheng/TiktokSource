package com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui;

import X.C1606010rmm;
import X.C1713006gX;
import X.C18469075c;
import X.C651402Zh;
import X.C910010ZgC;
import X.C941030aUE;
import Y.AConsumerS91S0100000_3;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.byted.cast.proxy.CastProxy;
import com.byted.cast.proxy.CastProxyMediaType;
import com.byted.cast.proxy.CastProxyOutputResolution;
import com.byted.cast.proxy.Config;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.castscreen.model.CastInfoApi;
import com.bytedance.android.livesdk.castscreen.utils.CastConstants;
import com.bytedance.android.livesdk.castscreen.utils.PaidCastManager;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.config.LIVE_BYTE_CAST_XSG_DANMAKU;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.android.livesdkapi.depend.model.live.CastOttPermission;
import com.bytedance.android.livesdkapi.depend.model.live.CastScreenData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS8S1100100_3;
import kotlin.jvm.internal.ALambdaS992S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class LiveByteCastUIHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(70));
    public static final C651402Zh<Long, String> LIZIZ = new C651402Zh<>(20);
    public static final C651402Zh<String, Room> LIZJ = new C651402Zh<>(20);
    public static final HashSet<String> LIZLLL = new HashSet<>();
    public static final HashMap<String, ArrayList<Function1<Room, Unit>>> LJ = new HashMap<>();
    public static final C18469075c LJFF = new Object() { // from class: X.075c
    };
    public static final TransmitHandler LJI;
    public static final Lazy LJII;
    public static boolean LJIIIIZZ;
    public static final PaidCastManager LJIIIZ;

    public static void LJIILLIIL() {
        LJIIIIZZ = false;
        ((CastProxy) LJIIIZ.LIZ.getValue()).stop();
    }

    public static boolean LJIILL() {
        if (!LJIIIIZZ) {
            PaidCastManager paidCastManager = LJIIIZ;
            LJIIIIZZ = ((CastProxy) paidCastManager.LIZ.getValue()).start(C1606010rmm.LIZ, (Config) paidCastManager.LIZIZ.getValue());
        }
        return LJIIIIZZ;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.075c] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveByteCastUIHelper_<clinit>_mainHandler");
        LJI = transmitHandler;
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(69));
        LJIIIZ = new PaidCastManager();
    }

    public static boolean LIZ(DataCenter dataCenter) {
        Room room;
        CastScreenData castScreenData;
        CastOttPermission permission;
        Boolean enable;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (castScreenData = room.castScreen) != null && (permission = castScreenData.getPermission()) != null && (enable = permission.getEnable()) != null) {
            return enable.booleanValue();
        }
        return false;
    }

    public static boolean LJIIJJI(DataCenter dataCenter) {
        if (dataCenter != null) {
            Boolean bool = Boolean.TRUE;
            return Intrinsics.areEqual(dataCenter.get("data_is_portrait", (String) bool), bool);
        }
        return false;
    }

    public static int LJIIIIZZ(String str) {
        List listSplit$default;
        int iIntValue;
        if (str != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"x"}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        int iIntValue2 = 0;
        if (listSplit$default == null || listSplit$default.size() != 2) {
            return 0;
        }
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(0));
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(1));
        if (intOrNull2 != null) {
            iIntValue2 = intOrNull2.intValue();
        }
        return iIntValue * iIntValue2;
    }

    public static List LJIIIZ(String str) {
        List listSplit$default;
        int iIntValue;
        int iIntValue2;
        if (str != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"x"}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        if (listSplit$default != null && listSplit$default.size() == 2) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(0));
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(1));
            if (intOrNull2 != null) {
                iIntValue2 = intOrNull2.intValue();
            } else {
                iIntValue2 = 0;
            }
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)});
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 0});
    }

    public static List LJII(Room room) {
        IHostLiveByteCast iHostLiveByteCast;
        List<String> orderedLiveStreamList;
        CastConstants.CastUrlType castUrlType;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(CastConstants.CastUrlType.H264, CastConstants.CastUrlType.H264hls);
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ == null || !iHostLiveByteCastLJIIIIZZ.liveCastH265Disable()) {
            listMutableListOf = CollectionsKt___CollectionsKt.toMutableList((Collection) listMutableListOf);
            listMutableListOf.add(CastConstants.CastUrlType.H265);
        }
        ArrayList arrayList = new ArrayList();
        if (room != null && (iHostLiveByteCast = (IHostLiveByteCast) C910010ZgC.LIZ(Reflection.getOrCreateKotlinClass(IHostLiveByteCast.class))) != null && (orderedLiveStreamList = iHostLiveByteCast.getOrderedLiveStreamList(room)) != null) {
            Iterator<T> it = orderedLiveStreamList.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "h264flv")) {
                    castUrlType = CastConstants.CastUrlType.H264;
                } else if (Intrinsics.areEqual(lowerCase, "h264hls")) {
                    castUrlType = CastConstants.CastUrlType.H264hls;
                } else {
                    IHostLiveByteCast iHostLiveByteCastLJIIIIZZ2 = LiveByteCastUIManager.LJIIIIZZ();
                    if ((iHostLiveByteCastLJIIIIZZ2 == null || !iHostLiveByteCastLJIIIIZZ2.liveCastH265Disable()) && Intrinsics.areEqual(lowerCase, "h265flv")) {
                        castUrlType = CastConstants.CastUrlType.H265;
                    } else {
                        castUrlType = CastConstants.CastUrlType.NONE;
                    }
                }
                arrayList.add(castUrlType);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        return listMutableListOf;
    }

    public static void LJFF(Room room) {
        String secUid;
        Single<C941030aUE<Object>> singleQueryCastUIConfig;
        Single<C941030aUE<Object>> singleObserveOn;
        long jLongValue;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        EpisodeMod episodeMod;
        EpisodeMod episodeMod2;
        EpisodeMod episodeMod3;
        Long longOrNull;
        final String str = "get_settings";
        if (room != null) {
            final long id = room.getId();
            long liveRoomMode = room.getLiveRoomMode();
            User owner = room.getOwner();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            if (owner == null || (secUid = owner.getSecUid()) == null) {
                secUid = "";
            }
            EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
            if (episodeExtraInfo != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("episode_id", episodeExtraInfo.id);
                String str2 = episodeExtraInfo.seasonId;
                if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                jSONObject.put("season_id", jLongValue);
                EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
                if (episodeExtraInfo2 != null && (episodeMod3 = episodeExtraInfo2.mod) != null) {
                    objValueOf = Integer.valueOf(episodeMod3.episodeStage);
                } else {
                    objValueOf = 0L;
                }
                jSONObject.put("episode_stage", objValueOf);
                EpisodeExtraInfo episodeExtraInfo3 = room.episodeExtra;
                if (episodeExtraInfo3 != null && (episodeMod2 = episodeExtraInfo3.mod) != null) {
                    objValueOf2 = Integer.valueOf(episodeMod2.episodeType);
                } else {
                    objValueOf2 = 0L;
                }
                jSONObject.put("episode_type", objValueOf2);
                EpisodeExtraInfo episodeExtraInfo4 = room.episodeExtra;
                if (episodeExtraInfo4 != null && (episodeMod = episodeExtraInfo4.mod) != null) {
                    objValueOf3 = Integer.valueOf(episodeMod.episodeSubType);
                } else {
                    objValueOf3 = 0L;
                }
                jSONObject.put("episode_sub_type_enum", objValueOf3);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            }
            if (LIZIZ.get(Long.valueOf(id)) != null) {
                return;
            }
            final long jUptimeMillis = SystemClock.uptimeMillis();
            LiveByteCastUIEventHelper.LIZJ("ui_settings", "get_settings");
            C18469075c c18469075c = LJFF;
            Boolean value = LIVE_BYTE_CAST_XSG_DANMAKU.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            boolean zBooleanValue = value.booleanValue();
            c18469075c.getClass();
            C1713006gX.LIZLLL().getClass();
            CastInfoApi castInfoApi = (CastInfoApi) LiveClient.get().getService(CastInfoApi.class);
            if (castInfoApi != null && (singleQueryCastUIConfig = castInfoApi.queryCastUIConfig(id, liveRoomMode, secUid, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, zBooleanValue)) != null && (singleObserveOn = singleQueryCastUIConfig.observeOn(AndroidSchedulers.mainThread())) != null && singleObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new Function1<C941030aUE<Object>, Unit>() { // from class: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper$fetchUIConfig$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<Object> c941030aUE) {
                    String json;
                    C941030aUE<Object> response = c941030aUE;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.statusCode == 0) {
                        try {
                            Object obj = response.data;
                            if (obj != null) {
                                json = SerializeUtilKt.toJson(obj);
                            } else {
                                json = null;
                            }
                            if (!TextUtils.isEmpty(json)) {
                                LiveByteCastUIHelper.LIZIZ.put(Long.valueOf(id), json);
                                Lazy lazy = LiveByteCastUIEventHelper.LIZ;
                                LiveByteCastUIEventHelper.LIZIZ("ui_settings", true, SystemClock.uptimeMillis() - jUptimeMillis, 0, null, response, str);
                            } else {
                                Lazy lazy2 = LiveByteCastUIEventHelper.LIZ;
                                LiveByteCastUIEventHelper.LIZIZ("ui_settings", false, SystemClock.uptimeMillis() - jUptimeMillis, -1, "data is empty", response, str);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.cas1.leb.byt1.ui.LiveByteCastUIHelper$fetchUIConfig$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            ALogger.e("LiveByteCastUIHelper", th.toString());
                            Lazy lazy3 = LiveByteCastUIEventHelper.LIZ;
                            LiveByteCastUIEventHelper.LIZIZ("ui_settings", false, SystemClock.uptimeMillis() - jUptimeMillis, -2, "data parse error", response, str);
                        }
                    } else {
                        Lazy lazy4 = LiveByteCastUIEventHelper.LIZ;
                        LiveByteCastUIEventHelper.LIZIZ("ui_settings", false, SystemClock.uptimeMillis() - jUptimeMillis, -3, "response error", response, str);
                    }
                    return Unit.INSTANCE;
                }
            }, 81), new AConsumerS91S0100000_3((Function1) new ALambdaS8S1100100_3(room, jUptimeMillis, "get_settings", 0), 81)) != null) {
                return;
            }
        }
        LiveByteCastUIEventHelper.LIZIZ("ui_settings", false, 0L, -5, "room is null", null, "get_settings");
    }

    public static final void LJ(Room room, String str) {
        ArrayList<Function1<Room, Unit>> arrayList = LJ.get(str);
        if (arrayList != null) {
            Iterator<Function1<Room, Unit>> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().invoke(room);
            }
        }
        ArrayList<Function1<Room, Unit>> arrayList2 = LJ.get(str);
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        LIZLLL.remove(str);
    }

    public static void LJI(Room room, LifecycleOwner lifecycleOwner) {
        ILiveRoomBackendUtils liveRoomBackendUtils;
        long id;
        BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
        if (value != null && value.getScreencast()) {
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, id, null, String.class, new ALambdaS834S0100000_3(room, 60), null, new ALambdaS992S0100000_3(room, 0), null, lifecycleOwner, null, false, false, false, 3664, null);
                return;
            }
            return;
        }
        LJFF(room);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.castscreen.utils.CastConstants.EncodeType LJIILJJIL(com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r12, java.lang.StringBuilder r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper.LJIILJJIL(com.bytedance.android.livesdkapi.depend.model.live.StreamUrl, java.lang.StringBuilder):com.bytedance.android.livesdk.castscreen.utils.CastConstants$EncodeType");
    }

    public static String LJIIL(String playUrl, String deviceIp, String token) {
        Intrinsics.checkNotNullParameter(playUrl, "playUrl");
        Intrinsics.checkNotNullParameter(deviceIp, "deviceIp");
        Intrinsics.checkNotNullParameter(token, "token");
        PaidCastManager paidCastManager = LJIIIZ;
        paidCastManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin cast url : ");
        sb.append(playUrl);
        sb.append(" , deviceIP : ");
        sb.append(deviceIp);
        ALogger.d("cast_proxy_wrapper", StringBuilderCache.release(sb));
        if (playUrl.length() == 0) {
            ALogger.d("cast_proxy_wrapper", "proxy url failed! null cast url");
            return playUrl;
        }
        String strProxyUrl = ((CastProxy) paidCastManager.LIZ.getValue()).proxyUrl(deviceIp, playUrl, token);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("proxy cast url : ");
        sb2.append(strProxyUrl);
        ALogger.d("cast_proxy_wrapper", StringBuilderCache.release(sb2));
        Intrinsics.checkNotNull(strProxyUrl);
        return strProxyUrl;
    }

    public static String LJIILIIL(String playUrl, String deviceIp, String token) {
        Intrinsics.checkNotNullParameter(playUrl, "playUrl");
        Intrinsics.checkNotNullParameter(deviceIp, "deviceIp");
        Intrinsics.checkNotNullParameter(token, "token");
        PaidCastManager paidCastManager = LJIIIZ;
        paidCastManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin cast url : ");
        sb.append(playUrl);
        sb.append(" , deviceIP : ");
        sb.append(deviceIp);
        ALogger.d("cast_proxy_wrapper", StringBuilderCache.release(sb));
        if (playUrl.length() == 0) {
            ALogger.d("cast_proxy_wrapper", "proxy url failed! null cast url");
            return playUrl;
        }
        String strProxyUrl = ((CastProxy) paidCastManager.LIZ.getValue()).proxyUrl(deviceIp, playUrl, token, CastProxyMediaType.FLV, CastProxyOutputResolution.RESOLUTION_720P);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("proxy cast url : ");
        sb2.append(strProxyUrl);
        ALogger.d("cast_proxy_wrapper", StringBuilderCache.release(sb2));
        Intrinsics.checkNotNull(strProxyUrl);
        return strProxyUrl;
    }

    public static List LJIIJ(String str, String str2, StringBuilder sb, StringBuilder sb2) {
        Iterator<String> itKeys;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        sb.append(",5");
        JSONObject jSONObjectOptJSONObject2 = new JSONObject(str).optJSONObject("data");
        ArrayList arrayList = new ArrayList();
        if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                sb.append(",6");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("main")) != null) {
                    strOptString = jSONObjectOptJSONObject.optString(str2, "");
                } else {
                    strOptString = null;
                }
                LiveCoreSDKData.PlayInfo playInfo = new LiveCoreSDKData.PlayInfo();
                playInfo.setUrl(strOptString);
                playInfo.setQualitySdkKey(next);
                arrayList.add(playInfo);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        sb.append(",7");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(',');
        sb3.append(str2);
        sb3.append('(');
        sb3.append((Object) sb);
        sb3.append(')');
        sb2.append(StringBuilderCache.release(sb3));
        return arrayList;
    }

    public static void LIZLLL(final Room room, final String scene, final String from, Boolean bool, Function1 block) {
        String str;
        Single<C941030aUE<Room>> singleQueryCastInfo;
        Single<C941030aUE<Room>> singleObserveOn;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(block, "block");
        String str2 = "h264";
        if (room != null) {
            long id = room.getId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(id);
            sb.append('_');
            sb.append(scene);
            final String mD5String = MD5Utils.getMD5String(StringBuilderCache.release(sb));
            Room room2 = LIZJ.get(mD5String);
            if (room2 != null && Intrinsics.areEqual(bool, Boolean.FALSE)) {
                block.invoke(room2);
                return;
            }
            HashMap<String, ArrayList<Function1<Room, Unit>>> map = LJ;
            ArrayList<Function1<Room, Unit>> arrayList = map.get(mD5String);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(block);
            map.put(mD5String, arrayList);
            HashSet<String> hashSet = LIZLLL;
            if (hashSet.contains(mD5String)) {
                return;
            }
            hashSet.add(mD5String);
            final long jUptimeMillis = SystemClock.uptimeMillis();
            Lazy lazy = LiveByteCastUIEventHelper.LIZ;
            if (Intrinsics.areEqual(scene, "cast_stream_new")) {
                str = "h264";
            } else {
                str = "h265";
            }
            LiveByteCastUIEventHelper.LIZJ(str, from);
            LJFF.getClass();
            C1713006gX.LIZLLL().getClass();
            CastInfoApi castInfoApi = (CastInfoApi) LiveClient.get().getService(CastInfoApi.class);
            if (castInfoApi != null && (singleQueryCastInfo = castInfoApi.queryCastInfo(id, scene)) != null && (singleObserveOn = singleQueryCastInfo.observeOn(AndroidSchedulers.mainThread())) != null && singleObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new Function1<C941030aUE<Room>, Unit>() { // from class: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper$fetchPlayInfo$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<Room> c941030aUE) {
                    C941030aUE<Room> response = c941030aUE;
                    Intrinsics.checkNotNullParameter(response, "response");
                    String str3 = "h264";
                    if (response.statusCode == 0) {
                        Room room3 = response.data;
                        LiveByteCastUIHelper.LJ(room3, mD5String);
                        Lazy lazy2 = LiveByteCastUIEventHelper.LIZ;
                        if (!Intrinsics.areEqual(scene, "cast_stream_new")) {
                            str3 = "h265";
                        }
                        LiveByteCastUIEventHelper.LIZIZ(str3, true, SystemClock.uptimeMillis() - jUptimeMillis, 0, null, response, from);
                        if (room3 != null) {
                            if (room3.episodeExtra == null) {
                                Room room4 = room;
                                room3.episodeExtra = room4.episodeExtra;
                                room3.setId(room4.getRoomId());
                            }
                            LiveByteCastUIHelper.LIZJ.put(mD5String, room3);
                        }
                    } else {
                        Lazy lazy3 = LiveByteCastUIEventHelper.LIZ;
                        if (!Intrinsics.areEqual(scene, "cast_stream_new")) {
                            str3 = "h265";
                        }
                        LiveByteCastUIEventHelper.LIZIZ(str3, false, SystemClock.uptimeMillis() - jUptimeMillis, -1, "fetch cast url error", response, from);
                        LiveByteCastUIHelper.LJ(null, mD5String);
                    }
                    return Unit.INSTANCE;
                }
            }, 81), new AConsumerS91S0100000_3((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper$fetchPlayInfo$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    String str3;
                    String message;
                    Throwable th2 = th;
                    Lazy lazy2 = LiveByteCastUIEventHelper.LIZ;
                    if (Intrinsics.areEqual(scene, "cast_stream_new")) {
                        str3 = "h264";
                    } else {
                        str3 = "h265";
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    if (th2 != null) {
                        message = th2.getMessage();
                    } else {
                        message = null;
                    }
                    LiveByteCastUIEventHelper.LIZIZ(str3, false, jUptimeMillis2, -3, message, null, from);
                    LiveByteCastUIHelper.LJ(null, mD5String);
                    return Unit.INSTANCE;
                }
            }, 81)) != null) {
                return;
            }
        }
        Lazy lazy2 = LiveByteCastUIEventHelper.LIZ;
        if (!Intrinsics.areEqual(scene, "cast_stream_new")) {
            str2 = "h265";
        }
        LiveByteCastUIEventHelper.LIZIZ(str2, false, 0L, -2, "room is null", null, from);
        block.invoke(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r25, java.util.Map r26, java.util.Map r27, com.bytedance.ies.sdk.widgets.DataCenter r28, com.bytedance.android.livesdk.castscreen.utils.CastConstants.EncodeType r29, java.lang.StringBuilder r30) {
        /*
            Method dump skipped, instructions count: 1516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper.LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.StreamUrl, java.util.Map, java.util.Map, com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.livesdk.castscreen.utils.CastConstants$EncodeType, java.lang.StringBuilder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.android.livesdkapi.depend.model.live.Room r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, boolean r20, java.lang.Boolean r21, kotlin.jvm.functions.Function2 r22) {
        /*
            java.lang.String r0 = "h264scene"
            r4 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "h265scene"
            r2 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "from"
            r1 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "block"
            r13 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            if (r20 == 0) goto L47
            kotlin.Lazy r0 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper.LJII
            java.lang.Object r0 = r0.getValue()
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            java.util.Iterator r5 = r0.iterator()
        L2a:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r3 = r5.next()
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper.LJI
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r3)
            goto L2a
        L3c:
            kotlin.Lazy r0 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper.LJII
            java.lang.Object r0 = r0.getValue()
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            r0.clear()
        L47:
            kotlin.jvm.internal.Ref$BooleanRef r9 = new kotlin.jvm.internal.Ref$BooleanRef
            r9.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r11 = new kotlin.jvm.internal.Ref$BooleanRef
            r11.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r14 = new kotlin.jvm.internal.Ref$ObjectRef
            r14.<init>()
            kotlin.Lazy r0 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper.LIZ
            java.lang.Object r3 = r0.getValue()
            com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager r3 = (com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager) r3
            r6 = 1
            if (r3 == 0) goto Lc8
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager r0 = (com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager) r0
            if (r0 == 0) goto Lc6
            com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice r0 = r0.getCastingDevice()
        L72:
            boolean r0 = r3.isOfficalDevice(r0)
            if (r0 != r6) goto Lc8
            X.06sH r5 = X.C1785806sH.LIZ
            java.lang.Object r0 = r5.getValue()
            X.06sG r0 = (X.C1785706sG) r0
            int r3 = r0.LIZJ()
            java.lang.Object r0 = r5.getValue()
            X.06sG r0 = (X.C1785706sG) r0
            int r12 = r0.LIZLLL()
            r12 = r12 & r3
        L8f:
            r3 = r21
            r5 = r16
            if (r12 > 0) goto Lbf
            r7 = 2147483647(0x7fffffff, float:NaN)
        L98:
            kotlin.jvm.internal.ALambdaS2S0501000_3 r8 = new kotlin.jvm.internal.ALambdaS2S0501000_3
            r6 = 1
            r15 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            LIZLLL(r5, r4, r1, r3, r8)
        La2:
            int r0 = r7 >> 1
            r0 = r0 & 1
            if (r0 != r6) goto Lbe
            kotlin.jvm.internal.ALambdaS2S0501000_3 r15 = new kotlin.jvm.internal.ALambdaS2S0501000_3
            r22 = 1
            r16 = r11
            r17 = r14
            r18 = r9
            r19 = r12
            r20 = r13
            r21 = r10
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            LIZLLL(r5, r2, r1, r3, r15)
        Lbe:
            return
        Lbf:
            r7 = r12
            r0 = r12 & 1
            if (r0 == r6) goto L98
            r6 = 1
            goto La2
        Lc6:
            r0 = 0
            goto L72
        Lc8:
            X.06sH r0 = X.C1785806sH.LIZ
            java.lang.Object r0 = r0.getValue()
            X.06sG r0 = (X.C1785706sG) r0
            int r12 = r0.LIZJ()
            goto L8f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper.LIZJ(com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Boolean, kotlin.jvm.functions.Function2):void");
    }
}
