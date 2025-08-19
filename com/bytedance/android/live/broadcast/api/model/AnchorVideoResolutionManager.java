package com.bytedance.android.live.broadcast.api.model;

import X.C06KB;
import X.C0ACJ;
import X.C0C7G;
import X.C0PLW;
import X.C0WAJ;
import X.C1447420nez;
import X.C1447490nf6;
import X.C1566205xx;
import X.C1949407dZ;
import X.C1949807dd;
import X.C2359291HGy;
import X.C289870BHq;
import X.C289910BHu;
import X.C941030aUE;
import X.InterfaceC1485280oe3;
import X.InterfaceC912590ZkM;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionItemInfo;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog;
import com.bytedance.android.livesdk.chatroom.ui.ProbeResult;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS54S0210000_30;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class AnchorVideoResolutionManager {
    public static WeakReference<Dialog> LIZLLL;
    public static Disposable LJ;
    public static Disposable LJFF;
    public static boolean LJIIIIZZ;
    public static final AnchorVideoResolutionManager LIZ = new AnchorVideoResolutionManager();
    public static final Map<String, Pair<Integer, Integer>> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("ld", new Pair(540, 960)), TuplesKt.to("sd", new Pair(540, 960)), TuplesKt.to("hd", new Pair(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H))), TuplesKt.to("uhd", new Pair(1080, 1920)));
    public static final HashMap<Integer, List<Pair<Integer, Integer>>> LIZJ = new HashMap<>();
    public static int LJI = -1;
    public static String LJII = "";
    public static String LJIIIZ = "";
    public static String LJIIJ = "";
    public static final NextLiveData<String> LJIIJJI = new NextLiveData<>();

    /* loaded from: classes8.dex */
    public interface ResolutionApi {
        @FormUrlEncoded
        @POST("/webcast/room/change_resolution/")
        Observable<C941030aUE<AnchorResolutionInfo>> changeResolution(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/webcast/room/recommend_resolution/")
        Observable<C941030aUE<AnchorResolutionInfo>> queryRecommendResolution(@FieldMap Map<String, String> map);
    }

    public static boolean LJFF() {
        return LJIIIIZZ;
    }

    public static List LIZIZ() {
        return ((IResolutionInfoService) C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class)).LLJI();
    }

    public static ProbeResult LIZJ() {
        return ((IResolutionInfoService) C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class)).J0();
    }

    public static String LJ() {
        return ((IResolutionInfoService) C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class)).LJJLIIIJJI();
    }

    public static String LJIIIZ() {
        return ((IResolutionInfoService) C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class)).LJJJJZI();
    }

    public static LiveMode LJIIJ() {
        return ((IResolutionInfoService) C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class)).i0();
    }

    public static ProbeResult LJIILJJIL() {
        return ((IResolutionInfoService) C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class)).k();
    }

    public static String LIZLLL() {
        List listSplit$default;
        String str;
        String value = ((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII().getValue();
        if (value == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{" "}, false, 0, 6, (Object) null)) == null || (str = (String) listSplit$default.get(0)) == null) {
            return "";
        }
        return str;
    }

    public static List LJIIIIZZ() {
        HashMap<Integer, List<Pair<Integer, Integer>>> map = LIZJ;
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Object objLIZIZ = C289870BHq.LIZIZ(pluginProperty);
        Intrinsics.checkNotNullExpressionValue(objLIZIZ, "getCommonValue(...)");
        return map.get(Integer.valueOf(((Number) objLIZIZ).intValue()));
    }

    public static String LJIILLIIL() {
        String lastProbeResolution = LivePluginProperties.LIVE_ANCHOR_PREVIEW_RESOLUTION_BW_PROBE.LIZ().getLastProbeResolution();
        if (lastProbeResolution.length() == 0) {
            C1447420nez c1447420nez = C1447420nez.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last probe key is null, use defalut ");
            sb.append(LJ());
            c1447420nez.LJFF(StringBuilderCache.release(sb));
            return LJ();
        }
        C1447420nez c1447420nez2 = C1447420nez.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("last probe key ");
        sb2.append(lastProbeResolution);
        c1447420nez2.LJFF(StringBuilderCache.release(sb2));
        return lastProbeResolution;
    }

    public static Pair LJII() {
        char c;
        char c2;
        Object next = null;
        if (Intrinsics.areEqual(LJII, "uhd")) {
            List listLJIIIIZZ = LJIIIIZZ();
            if (listLJIIIIZZ != null) {
                Iterator it = listLJIIIIZZ.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        if (((Number) ((Pair) next).getFirst()).intValue() >= 1440) {
                            c2 = 1;
                        } else {
                            c2 = 0;
                        }
                        do {
                            Object next2 = it.next();
                            if (((Number) ((Pair) next2).getFirst()).intValue() < 1440 && c2 > 0) {
                                next = next2;
                                c2 = 0;
                            }
                        } while (it.hasNext());
                    }
                }
                Pair pair = (Pair) next;
                if (pair != null) {
                    return pair;
                }
            }
            return new Pair(1440, 1920);
        }
        List listLJIIIIZZ2 = LJIIIIZZ();
        if (listLJIIIIZZ2 != null) {
            Iterator it2 = listLJIIIIZZ2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    if (((Number) ((Pair) next).getFirst()).intValue() >= 1080) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    do {
                        Object next3 = it2.next();
                        if (((Number) ((Pair) next3).getFirst()).intValue() < 1080 && c > 0) {
                            next = next3;
                            c = 0;
                        }
                    } while (it2.hasNext());
                }
            }
            Pair pair2 = (Pair) next;
            if (pair2 != null) {
                return pair2;
            }
        }
        return new Pair(1080, 1440);
    }

    public static void LJIIZILJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("anchor_resolution", msg);
    }

    public static String LJIILIIL(String key) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        C0ACJ c0acjLJIIL = LJIIL(key);
        if (c0acjLJIIL == null || (str = c0acjLJIIL.a) == null) {
            return "";
        }
        return str;
    }

    public static C0ACJ LJIIL(String str) {
        Object next;
        Iterator it = LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C0ACJ) next).b, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C0ACJ) next;
    }

    public static void LJIJJLI(String str) {
        InterfaceC912590ZkM featureManager;
        PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY;
        Map<String, String> mapLIZ = pluginProperty.LIZ();
        Map<String, String> map = mapLIZ;
        Intrinsics.checkNotNull(map);
        LIZ.getClass();
        map.put(LJIIJ().name(), str);
        C289910BHu.LJ(pluginProperty, mapLIZ);
        if (str.length() == 0) {
            str = "empty";
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("memory_broadcast_resolution_key", str, FeatureType.MONITOR);
        }
    }

    public static Pair LJIIJJI(boolean z) {
        if (z) {
            return LJII();
        }
        if (Intrinsics.areEqual(LJII, "uhd")) {
            return new Pair(1080, 1920);
        }
        if (Intrinsics.areEqual(LJII, "hd")) {
            return new Pair(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H));
        }
        return new Pair(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H));
    }

    public static boolean LJIILL(String resolutionKey) {
        Intrinsics.checkNotNullParameter(resolutionKey, "resolutionKey");
        List listLIZIZ = LIZIZ();
        if (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty()) {
            Iterator it = listLIZIZ.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C0ACJ) it.next()).b, resolutionKey)) {
                    if (Intrinsics.areEqual(resolutionKey, "uhd") && !C1447490nf6.LIZ.getValue().booleanValue()) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJIL(String value) {
        Object next;
        NextLiveData<String> nextLiveDataLLILII;
        Intrinsics.checkNotNullParameter(value, "value");
        LJII = value;
        Iterator it = LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C0ACJ) next).b, value)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0ACJ c0acj = (C0ACJ) next;
        if (c0acj != null) {
            C0WAJ c0waj = C1566205xx.LIZ;
            IMiddlewareAnchorVideoResolutionManager iMiddlewareAnchorVideoResolutionManager = (IMiddlewareAnchorVideoResolutionManager) c0waj.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class);
            if (iMiddlewareAnchorVideoResolutionManager != null && (nextLiveDataLLILII = iMiddlewareAnchorVideoResolutionManager.LLILII()) != null) {
                nextLiveDataLLILII.setValue(c0acj.a);
            }
            NextLiveData<String> nextLiveDataLLILII2 = ((IMiddlewareAnchorVideoResolutionManager) c0waj.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII();
            AnchorVideoResolutionManager anchorVideoResolutionManager = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            anchorVideoResolutionManager.getClass();
            sb.append(LJIIJ().name());
            sb.append(" update currentResolutionText : ");
            sb.append(nextLiveDataLLILII2.getValue());
            LJIIZILJ(StringBuilderCache.release(sb));
        }
        LJIIJJI.setValue(value);
    }

    public static void LJJI(List pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Object objLIZIZ = C289870BHq.LIZIZ(pluginProperty);
        Intrinsics.checkNotNullExpressionValue(objLIZIZ, "getCommonValue(...)");
        int iIntValue = ((Number) objLIZIZ).intValue();
        if (!LIZJ.containsKey(Integer.valueOf(iIntValue))) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(pairs, new Comparator() { // from class: X.02Be
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t2).getFirst(), (Integer) ((Pair) t3).getFirst());
                }
            });
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSortedWith) {
                Pair pair = (Pair) obj;
                if (((Number) pair.getFirst()).intValue() * 4 == ((Number) pair.getSecond()).intValue() * 3 && ((Number) pair.getFirst()).intValue() >= 1080) {
                    arrayList.add(obj);
                }
            }
            LIZJ.put(Integer.valueOf(iIntValue), arrayList);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLandScapeVideoCaptureResolutions pairs:");
        sb.append(pairs);
        ALogger.i("anchor_resolution", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04ca A[EDGE_INSN: B:252:0x04ca->B:210:0x04ca BREAK  A[LOOP:0: B:233:0x054e->B:254:?]] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0506  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJI(com.bytedance.android.livesdkapi.depend.model.live.LiveMode r25) {
        /*
            Method dump skipped, instructions count: 1447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager.LJI(com.bytedance.android.livesdkapi.depend.model.live.LiveMode):java.lang.String");
    }

    @JvmStatic
    public static final void LJIJ(Room room, String reason) {
        String str;
        StreamUrlExtra extra;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (room == null) {
            return;
        }
        NextLiveData<String> nextLiveDataLLILII = ((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("definition", nextLiveDataLLILII.getValue());
        pairArr[1] = TuplesKt.to("definition_reason", reason);
        StreamUrl streamUrl = room.getStreamUrl();
        if (streamUrl != null && (extra = streamUrl.getExtra()) != null && extra.isEnableH265()) {
            str = "265";
        } else {
            str = "264";
        }
        pairArr[2] = TuplesKt.to("encoding_format", str);
        pairArr[3] = TuplesKt.to("live_type", C0C7G.LIZ(room.getStreamType()));
        pairArr[4] = TuplesKt.to("is_anchor", ProfileManager.VERSION);
        pairArr[5] = TuplesKt.to("anchor_id", room.getOwnerUserIdString());
        iLiveLoggerLIZLLL.sendLog("performance_definition_monitor", MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }

    public static void LJIJJ(String str, String str2) {
        String currentUserIdStr;
        Object obj;
        List listSplit$default;
        List listSplit$default2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        NextLiveData<String> nextLiveDataLLILII = ((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("live_type", LJIIJ().name());
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        Object obj2 = null;
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        pairArr[1] = TuplesKt.to("anchor_id", currentUserIdStr);
        pairArr[2] = TuplesKt.to("event_page", "live_take_detail");
        pairArr[3] = TuplesKt.to("show_type", "toast");
        pairArr[4] = TuplesKt.to("definition", str2);
        String value = nextLiveDataLLILII.getValue();
        if (value != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{" "}, false, 0, 6, (Object) null)) != null) {
            obj = listSplit$default2.get(0);
        } else {
            obj = null;
        }
        pairArr[5] = TuplesKt.to("old_resolution", obj);
        if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{" "}, false, 0, 6, (Object) null)) != null) {
            obj2 = listSplit$default.get(0);
        }
        pairArr[6] = TuplesKt.to("new_resolution", obj2);
        iLiveLoggerLIZLLL.sendLog(str, MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }

    public static void LIZ(Context context, Room room, float f) {
        Disposable disposable;
        if (context != null && room != null) {
            HashMap map = new HashMap();
            map.put("resolution_key", LJII);
            String idStr = room.getIdStr();
            if (idStr == null) {
                idStr = "";
            }
            map.put("room_id", idStr);
            map.put("stream_id", room.getStreamIdStr());
            map.put("mode", "downgrade");
            map.put("bandwidth", String.valueOf((int) f));
            Disposable disposable2 = LJ;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = LJ) != null) {
                disposable.dispose();
            }
            LJ = ((ResolutionApi) LiveClient.get().getService(ResolutionApi.class)).queryRecommendResolution(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS488S0200000_15(context, room, 0), 21), new AConsumerS117S0100000_30((Function1) new ALambdaS899S0100000_15(room, 4), 21));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeResolutionByCatonInLiving with error context : ");
        sb.append(context);
        sb.append(", room : ");
        sb.append(room);
        LJIIZILJ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJJ(Context context, Room room, boolean z) {
        String str;
        boolean z2;
        IBroadcastService iBroadcastService;
        C0PLW liveByteCastSinkService;
        LIZ.getClass();
        if (!LIZIZ().isEmpty() && context != null) {
            boolean z3 = true;
            if (C06KB.LIZ.getValue().LIZLLL() && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null && liveByteCastSinkService.isConnected()) {
                LJIIZILJ("external camera isConnected");
                ToastUtil.centerToast("相机连接过程中暂不支持设置");
                return;
            }
            List<C0ACJ> listLIZIZ = LIZIZ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            for (C0ACJ c0acj : listLIZIZ) {
                boolean zAreEqual = Intrinsics.areEqual(c0acj.b, LJII);
                String str2 = c0acj.a;
                if (zAreEqual) {
                    str = "selected";
                } else {
                    str = "unselected";
                }
                if (room != null && room.isMergeVSRoom() == z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList.add(new AudienceResolutionItemInfo(str2, "", 0, str, z2, null, null, null, c0acj.b, null, 736, null));
                z3 = true;
            }
            LIZ.getClass();
            for (C0ACJ c0acj2 : LIZIZ()) {
                AnchorVideoResolutionManager anchorVideoResolutionManager = LIZ;
                String str3 = c0acj2.a;
                anchorVideoResolutionManager.getClass();
                LJIJI(room, "livesdk_anchor_definition_setting_show", str3, "");
            }
            LIZ.getClass();
            AudienceResolutionPickerDialog audienceResolutionPickerDialog = new AudienceResolutionPickerDialog(context, arrayList, LJIIJ(), new ALambdaS54S0210000_30(room, z, context, 1));
            if (LJIIJ() == LiveMode.SCREEN_RECORD && C1949407dZ.LIZ.getValue().getEnable()) {
                audienceResolutionPickerDialog.setProbeResult(LIZJ(), LJ(), AFLambdaS328S0000000_30.get$arr$(22), AFLambdaS388S0000000_30.get$arr$(11), AFLambdaS369S0000000_15.get$arr$(3), AFLambdaS328S0000000_30.get$arr$(23), null, null);
            } else if (LJIIJ() == LiveMode.VIDEO && C1949807dd.LIZ.getValue().getEnable() && !z) {
                audienceResolutionPickerDialog.setProbeResult(LJIILJJIL(), LJ(), AFLambdaS328S0000000_30.get$arr$(24), AFLambdaS388S0000000_30.get$arr$(12), AFLambdaS369S0000000_15.get$arr$(4), AFLambdaS328S0000000_30.get$arr$(25), LJIIIZ(), LJIIIZ);
            }
            audienceResolutionPickerDialog.setToastFunc(AFLambdaS380S0000000_22.get$arr$(23));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(audienceResolutionPickerDialog);
            return;
        }
        LJIIZILJ("showResolutionPicker failed");
    }

    public static void LJIJI(Room room, String str, String str2, String str3) {
        String currentUserIdStr;
        String str4;
        Object obj;
        List listSplit$default;
        List listSplit$default2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        NextLiveData<String> nextLiveDataLLILII = ((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("live_type", C0C7G.LIZ(LJIIJ()));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        Object obj2 = null;
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        pairArr[1] = TuplesKt.to("anchor_id", currentUserIdStr);
        if (room != null) {
            str4 = "live_take_detail";
        } else {
            str4 = "live_take_page";
        }
        pairArr[2] = TuplesKt.to("event_page", str4);
        pairArr[3] = TuplesKt.to("show_type", "icon");
        pairArr[4] = TuplesKt.to("definition", str2);
        String value = nextLiveDataLLILII.getValue();
        if (value != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{" "}, false, 0, 6, (Object) null)) != null) {
            obj = listSplit$default2.get(0);
        } else {
            obj = null;
        }
        pairArr[5] = TuplesKt.to("old_resolution", obj);
        if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{" "}, false, 0, 6, (Object) null)) != null) {
            obj2 = listSplit$default.get(0);
        }
        pairArr[6] = TuplesKt.to("new_resolution", obj2);
        pairArr[7] = TuplesKt.to("if_use_recommend_image", str3);
        iLiveLoggerLIZLLL.sendLog(str, MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }
}
