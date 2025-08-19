package com.bytedance.android.live.impl.service;

import X.C08EE;
import X.C261980A8j;
import X.C289860BHp;
import X.C289870BHq;
import X.C460901k4;
import X.C912810Zki;
import X.C918490Zts;
import X.C923830a2U;
import X.InterfaceC912590ZkM;
import X.InterfaceC912610ZkO;
import X.InterfaceC912620ZkP;
import X.InterfaceC912780Zkf;
import X.RunnableC917860Zsr;
import X.RunnableC918190ZtO;
import Y.AConsumerS109S0100000_22;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.config.LiveFeatureConfig;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.utils.KevaHelper;
import com.bytedance.android.live.impl.utils.SharedPrefHelper;
import com.bytedance.android.live.impl.utils.json.JsonHelper;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.CdnTrackerInfo;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS135S1200000_4;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeatureManager implements InterfaceC912590ZkM {
    public static final FeatureManager LIZ = new FeatureManager();
    public static final ConcurrentHashMap<String, Object> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Object> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C261980A8j> LIZLLL = new ConcurrentHashMap<>();
    public static final LiveFeatureConfig LJ;
    public static final int LJFF;
    public static final float LJI;
    public static final float LJII;
    public static final int LJIIIIZZ;
    public static final ConcurrentHashMap<InterfaceC912780Zkf, List<String>> LJIIIZ;
    public static final Map<String, InterfaceC912780Zkf> LJIIJ;
    public static InterfaceC912780Zkf LJIIJJI;
    public static final CopyOnWriteArrayList<InterfaceC912620ZkP> LJIIL;
    public static volatile long LJIILIIL;
    public static volatile ScheduledExecutorService LJIILJJIL;
    public static InterfaceC912610ZkO LJIILL;
    public static CdnTrackerInfo LJIILLIIL;
    public static final IKevaOrSpHelper LJIIZILJ;
    public static final Calendar LJIJ;
    public static final RunnableC917860Zsr LJIJI;
    public static final RunnableC918190ZtO LJIJJ;

    @Override // X.InterfaceC912590ZkM
    public final void LIZLLL() {
        LIZLLL.clear();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0Zsr] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0ZtO] */
    static {
        IKevaOrSpHelper iKevaOrSpHelper;
        LiveFeatureConfig value = LIVE_FEATURE_CONFIG.INSTANCE.getValue();
        LJ = value;
        LJFF = value.getRecentFrequencyValue();
        LJI = value.getRecentSessionValue();
        LJII = value.getWatchSessionThreshold();
        LJIIIIZZ = value.getDeadlineValue();
        LJIIIZ = new ConcurrentHashMap<>();
        LJIIJ = new LinkedHashMap();
        LJIIL = new CopyOnWriteArrayList<>();
        if (value.getKevaOptEnable()) {
            iKevaOrSpHelper = KevaHelper.LIZ;
        } else {
            iKevaOrSpHelper = SharedPrefHelper.LIZ;
        }
        LJIIZILJ = iKevaOrSpHelper;
        LJIJ = Calendar.getInstance();
        LJIJI = new Runnable() { // from class: X.0Zsr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, Object> featureTestMap = LIVE_FEATURE_CONFIG.INSTANCE.getValue().getFeatureTestMap();
                if (featureTestMap == null) {
                    return;
                }
                for (Map.Entry<String, Object> entry : featureTestMap.entrySet()) {
                    FeatureManager.LIZ.getFeature(entry.getKey(), entry.getValue());
                }
                GlobalHandler.LIZIZ().postDelayed(this, LIVE_FEATURE_CONFIG.INSTANCE.getValue().getFeatureTestFrequency());
            }
        };
        LJIJJ = new Runnable() { // from class: X.0ZtO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, Object> timerUpdateFeatureMap = LIVE_FEATURE_CONFIG.INSTANCE.getValue().getTimerUpdateFeatureMap();
                if (timerUpdateFeatureMap != null && !timerUpdateFeatureMap.isEmpty()) {
                    for (Map.Entry<String, Object> entry : timerUpdateFeatureMap.entrySet()) {
                        FeatureManager featureManager = FeatureManager.LIZ;
                        Object feature = featureManager.getFeature(entry.getKey(), entry.getValue());
                        if (!Intrinsics.areEqual(feature, entry.getValue())) {
                            featureManager.LJII(feature, entry.getKey());
                        }
                    }
                    FeatureManager.LIZ.getClass();
                    if (FeatureManager.LJIILJJIL == null) {
                        FeatureManager.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
                    }
                    ScheduledExecutorService scheduledExecutorService = FeatureManager.LJIILJJIL;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.schedule(this, LIVE_FEATURE_CONFIG.INSTANCE.getValue().getTimerUpdateFrequency(), TimeUnit.MILLISECONDS);
                    }
                }
            }
        };
    }

    public static void LJIJI() {
        Float fValueOf;
        Float fValueOf2;
        String currentUserIdStr;
        String serverDeviceId;
        int i;
        boolean zEquals;
        boolean zHasCellularPermission;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String channel;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        IUtilsCommonService iUtilsCommonService = (IUtilsCommonService) ServiceManager.getService(IUtilsCommonService.class);
        String lowerCase = null;
        if (iUtilsCommonService != null) {
            fValueOf = Float.valueOf(iUtilsCommonService.deviceScoreHelperGetScore(false));
        } else {
            fValueOf = null;
        }
        LJIJJ("device_score", fValueOf);
        IUtilsCommonService iUtilsCommonService2 = (IUtilsCommonService) ServiceManager.getService(IUtilsCommonService.class);
        if (iUtilsCommonService2 != null) {
            fValueOf2 = Float.valueOf(iUtilsCommonService2.deviceScoreHelperGetScore(true));
        } else {
            fValueOf2 = null;
        }
        LJIJJ("anchor_device_score", fValueOf2);
        LJIJJ("system_version", Integer.valueOf(Build.VERSION.SDK_INT));
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser2.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        LJIJJ("user_id", currentUserIdStr);
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext == null || (serverDeviceId = iMiddleWareHostContext.getServerDeviceId()) == null) {
            serverDeviceId = "";
        }
        LJIJJ("device_id", serverDeviceId);
        if (PadConfigUtils.LIZJ()) {
            i = 2;
        } else {
            i = 1;
        }
        LJIJJ("device_type", Integer.valueOf(i));
        LJIJJ("last_play_resolution_key", C289870BHq.LIZIZ(new C289860BHp("audience_resolution_last_play_resolution_key", "")));
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase2 = BRAND.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        LJIJJ("device_brand", lowerCase2);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String lowerCase3 = MODEL.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        LJIJJ("device_model", lowerCase3);
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.im.se.fea3", "ishar1os", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
            zEquals = StringsKt__StringsJVMKt.equals("harmony", objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString(), true);
        } else {
            zEquals = false;
        }
        LJIJJ("is_harmony", Boolean.valueOf(zEquals));
        IMiddleWareHostContext iMiddleWareHostContext2 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext2 != null && (channel = iMiddleWareHostContext2.getChannel()) != null) {
            Locale ROOT2 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
            lowerCase = channel.toLowerCase(ROOT2);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        LJIJJ("app_channel", lowerCase);
        LJIJJ("is_in_inner_live", Boolean.FALSE);
        LJIJJ("is_fold_device", Boolean.valueOf(FoldScreenUtils.LJFF()));
        LJIJJ("fold_type", Integer.valueOf(FoldScreenUtils.LIZ()));
        LJIJJ("watch_live_orientation", Boolean.valueOf(OrientationUtils.isUIPhysicalLandscape()));
        LJIJJ("aweme_live_preview_pcu", 0L);
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            zHasCellularPermission = iMiddlewareHostBusiness.hasCellularPermission();
        } else {
            zHasCellularPermission = false;
        }
        LJIJJ("has_cellular_permission", Boolean.valueOf(zHasCellularPermission));
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) != null) {
            FeatureManager featureManager = LIZ;
            int i2 = !iMiddlewareUserCenterUser.isLogin() ? 1 : 0;
            TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
            Integer numValueOf = Integer.valueOf(i2);
            featureManager.getClass();
            LJIJJ("user_login_status", numValueOf);
            JSONObject jSONObjectLIZ = LJIIZILJ.LIZ("user_features");
            if (jSONObjectLIZ != null) {
                featureManager.LJIILJJIL("user_features", jSONObjectLIZ);
            }
            iMiddlewareUserCenterUser.currentUserStateChange().LJJI().LJJIJ(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(39), 16));
        }
        LIVE_FEATURE_CONFIG live_feature_config = LIVE_FEATURE_CONFIG.INSTANCE;
        if (live_feature_config.getValue().getFeatureTestEnable()) {
            GlobalHandler.LIZIZ().post(LJIJI);
        }
        Map<String, Object> timerUpdateFeatureMap = live_feature_config.getValue().getTimerUpdateFeatureMap();
        if (timerUpdateFeatureMap != null && !timerUpdateFeatureMap.isEmpty()) {
            GlobalHandler.LIZIZ().postDelayed(LJIJJ, 5000L);
        }
    }

    @Override // X.InterfaceC912590ZkM
    public final void LIZ(C923830a2U listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIIJJI = listener;
    }

    @Override // X.InterfaceC912590ZkM
    public final void LJ(InterfaceC912610ZkO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIILL = listener;
    }

    @Override // X.InterfaceC912590ZkM
    public final void LJIIJ(InterfaceC912780Zkf interfaceC912780Zkf) {
        if (interfaceC912780Zkf != null) {
            LJIIIZ.remove(interfaceC912780Zkf);
        }
    }

    @Override // X.InterfaceC912590ZkM
    public final void LJFF(InterfaceC912620ZkP filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        LJIIL.add(filter);
    }

    @Override // X.InterfaceC912590ZkM
    public final boolean LJIIJJI(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return LIZIZ.containsKey(name);
    }

    @Override // X.InterfaceC912590ZkM
    public final void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        boolean z = C08EE.LIZ;
        C08EE.LIZ("LFM-FeatureManager", new ALambdaS105S1000000_7(name, 53));
        LJII(getFeature(name, new Object()), name);
    }

    @Override // X.InterfaceC912590ZkM
    public final void LIZJ(InterfaceC912780Zkf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((LinkedHashMap) LJIIJ).values().remove(listener);
    }

    @Override // X.InterfaceC912590ZkM
    public final void removeFeature(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        boolean z = C08EE.LIZ;
        C08EE.LIZ("LFM-FeatureManager", new ALambdaS105S1000000_7(name, 54));
        ConcurrentHashMap<String, Object> concurrentHashMap = LIZIZ;
        if (concurrentHashMap.containsKey(name)) {
            concurrentHashMap.remove(name);
        }
    }

    @Override // X.InterfaceC912590ZkM
    public final ConcurrentHashMap<String, Object> LJI(boolean z) {
        if (z) {
            LiveFeatureConfig liveFeatureConfig = LJ;
            if (liveFeatureConfig.getReacquireFeatureEnable() && System.currentTimeMillis() - LJIILIIL >= liveFeatureConfig.getReacquireFeatureInterval()) {
                for (String str : LJ.getReacquireFeatureList()) {
                    Iterator<InterfaceC912620ZkP> it = LJIIL.iterator();
                    while (it.hasNext()) {
                        it.next().getFeature(str);
                    }
                }
                LJIILIIL = System.currentTimeMillis();
            }
        }
        return LIZIZ;
    }

    @Override // X.InterfaceC912590ZkM
    public final JSONObject LJIIIZ(String anchorId) {
        String str;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        JSONObject jSONObject = null;
        if (StringsKt__StringsKt.isBlank(anchorId)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(anchorId);
        sb.append('_');
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, C261980A8j> concurrentHashMap = LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C261980A8j> entry : concurrentHashMap.entrySet()) {
            if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), strRelease, false, 2, null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!(!linkedHashMap.isEmpty())) {
            linkedHashMap = null;
        }
        if (linkedHashMap != null) {
            jSONObject = new JSONObject();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                C261980A8j c261980A8j = (C261980A8j) entry2.getValue();
                if (c261980A8j != null && (str = c261980A8j.c) != null) {
                    try {
                        Result.m1866constructorimpl(jSONObject.putOpt(StringsKt__StringsKt.removePrefix(str2, (CharSequence) strRelease), str));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.im.se.fea3", "grofea1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
        return jSONObject;
    }

    @Override // X.InterfaceC912590ZkM
    public final boolean LJII(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return LJIILL(name, obj, FeatureType.DYNAMIC_MONITOR);
    }

    @Override // X.InterfaceC912590ZkM
    public final void LJIIL(String names, InterfaceC912780Zkf listener) {
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIIJ.put(names, listener);
    }

    @Override // X.InterfaceC912590ZkM
    public final boolean LJIILLIIL(InterfaceC912780Zkf listener, List<String> list) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (list != null) {
            ConcurrentHashMap<InterfaceC912780Zkf, List<String>> concurrentHashMap = LJIIIZ;
            List<String> listEmptyList = concurrentHashMap.get(listener);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.containsAll(list)) {
                concurrentHashMap.put(listener, CollectionsKt___CollectionsKt.distinct(CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) listEmptyList)));
                return true;
            }
        }
        return false;
    }

    public static boolean LJIIZILJ(Object obj, String str) {
        if (obj != null) {
            if (!(obj instanceof Float)) {
                if (!(obj instanceof Double)) {
                    return true;
                }
            } else {
                float fFloatValue = ((Number) obj).floatValue();
                if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue)) {
                    return true;
                }
            }
            if (obj instanceof Double) {
                double dDoubleValue = ((Number) obj).doubleValue();
                if (!Double.isInfinite(dDoubleValue) && !Double.isNaN(dDoubleValue)) {
                    return true;
                }
            }
            boolean z = C08EE.LIZ;
            C08EE.LIZIZ("LFM-FeatureManager", new ALambdaS105S1000000_7(str, 52));
        }
        return false;
    }

    @Override // X.InterfaceC912590ZkM
    public final void LJIIIIZZ(String anchorId, Map<String, C261980A8j> map) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            C261980A8j c261980A8j = map.get(str);
            if (c261980A8j != null) {
                ConcurrentHashMap<String, C261980A8j> concurrentHashMap = LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(anchorId);
                sb.append('_');
                sb.append(str);
                concurrentHashMap.put(StringBuilderCache.release(sb), c261980A8j);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[putRoomFeatures] key is: ");
                sb2.append(str);
                sb2.append(", anchor_id is: ");
                sb2.append(anchorId);
                sb2.append(", value: ");
                sb2.append(c261980A8j.c);
                ALogger.i("strategy_tag", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // X.InterfaceC912590ZkM
    public final void LJIILJJIL(String name, JSONObject params) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof Object) {
            jSONObject = params;
        } else {
            jSONObject = null;
        }
        LJIJJ(name, jSONObject);
        Iterator<String> itKeys = params.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name);
            sb.append('_');
            sb.append(next);
            LJIJJ(StringBuilderCache.release(sb), params.get(next));
        }
    }

    public static Object LJIJ(Object obj, Object obj2) {
        Object objLIZ;
        if (obj2 == null) {
            return obj;
        }
        if (obj != null) {
            if (obj2 instanceof Number) {
                objLIZ = LJIJ(obj, obj2.toString());
            } else if (obj2 instanceof Boolean) {
                objLIZ = LJIJ(obj, String.valueOf(((Boolean) obj2).booleanValue()));
            } else if (obj2 instanceof String) {
                if (((CharSequence) obj2).length() == 0) {
                    return obj2;
                }
                if (obj instanceof Integer) {
                    objLIZ = Integer.valueOf(C918490Zts.LJ((String) obj2, ((Number) obj).intValue()));
                } else if (obj instanceof Boolean) {
                    objLIZ = C918490Zts.LIZ((String) obj2, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Long) {
                    objLIZ = Long.valueOf(C918490Zts.LJI((String) obj2, ((Number) obj).longValue()));
                } else if (obj instanceof Float) {
                    objLIZ = Float.valueOf(C918490Zts.LIZJ(((Number) obj).floatValue(), (String) obj2));
                } else {
                    if (!(obj instanceof Double)) {
                        return obj2;
                    }
                    objLIZ = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) obj2);
                }
            } else if (obj2 instanceof JSONObject) {
                if (!(obj instanceof Map)) {
                    return obj2;
                }
                objLIZ = JsonHelper.LIZIZ((JSONObject) obj2);
            } else {
                if (!(obj2 instanceof JSONArray) || !(obj instanceof List)) {
                    return obj2;
                }
                objLIZ = JsonHelper.LIZ((JSONArray) obj2);
            }
            if (objLIZ == null) {
                return null;
            }
            return objLIZ;
        }
        return obj2;
    }

    public static void LJIJJ(String str, Object obj) {
        if (!LJIIZILJ(obj, str)) {
            return;
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = LIZIZ;
        if (obj != null) {
            try {
                if (obj instanceof Collection) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                    concurrentHashMap.put(str, jSONArray);
                } else if (obj instanceof Map) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        Object key = entry.getKey();
                        C460901k4.LIZ(jSONObject, String.valueOf(key), entry.getValue());
                    }
                    concurrentHashMap.put(str, jSONObject);
                } else {
                    concurrentHashMap.put(str, obj);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.im.se.fea3", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                boolean z = C08EE.LIZ;
                C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(365));
            }
        }
        boolean z2 = C08EE.LIZ;
        C08EE.LIZ("LFM-FeatureManager", new ALambdaS181S1100000_4(str, obj, 0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0283, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.bytedance.android.live.impl.service.FeatureManager] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // X.InterfaceC912590ZkM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T getFeature(final java.lang.String r24, T r25) {
        /*
            Method dump skipped, instructions count: 1194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.service.FeatureManager.getFeature(java.lang.String, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC912590ZkM
    public final Object LJIILIIL(Object obj, String name, String anchorId) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        C261980A8j c261980A8j = LIZLLL.get(anchorId + '_' + name);
        if (c261980A8j != null && c261980A8j.c != null) {
            Long l = c261980A8j.e;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            if (jLongValue > 0 && jLongValue < System.currentTimeMillis()) {
                return obj;
            }
            if (obj != null) {
                if (obj instanceof Long) {
                    return Long.valueOf(C918490Zts.LJI(c261980A8j.c, ((Number) obj).longValue()));
                }
                if (obj instanceof Integer) {
                    return Integer.valueOf(C918490Zts.LJ(c261980A8j.c, ((Number) obj).intValue()));
                }
                if (obj instanceof Float) {
                    return Float.valueOf(C918490Zts.LIZJ(((Number) obj).floatValue(), c261980A8j.c));
                }
                if (obj instanceof Double) {
                    return Double.valueOf(C918490Zts.LIZIZ(c261980A8j.c));
                }
                if (obj instanceof Boolean) {
                    return C918490Zts.LIZ(c261980A8j.c, ((Boolean) obj).booleanValue());
                }
                if (obj instanceof String) {
                    return c261980A8j.c;
                }
                return c261980A8j.c;
            }
            try {
                String str = c261980A8j.b;
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1325958191:
                            if (str.equals("double")) {
                                String str2 = c261980A8j.c;
                                if (str2 != null) {
                                    return Double.valueOf(Double.parseDouble(str2));
                                }
                                return null;
                            }
                            break;
                        case -891985903:
                            if (str.equals("string")) {
                                return c261980A8j.c;
                            }
                            break;
                        case 104431:
                            if (str.equals("int")) {
                                String str3 = c261980A8j.c;
                                if (str3 != null) {
                                    return Integer.valueOf(Integer.parseInt(str3));
                                }
                                return null;
                            }
                            break;
                        case 3029738:
                            if (str.equals("bool")) {
                                String str4 = c261980A8j.c;
                                if (str4 != null) {
                                    return Boolean.valueOf(Boolean.parseBoolean(str4));
                                }
                                return null;
                            }
                            break;
                        case 97526364:
                            if (str.equals("float")) {
                                String str5 = c261980A8j.c;
                                if (str5 != null) {
                                    return Float.valueOf(Float.parseFloat(str5));
                                }
                                return null;
                            }
                            break;
                    }
                }
                return c261980A8j.c;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.im.se.fea3", "grofea1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return obj;
    }

    @Override // X.InterfaceC912590ZkM
    public final boolean LJIILL(String name, Object obj, FeatureType type) {
        Object obj2;
        InterfaceC912780Zkf key;
        InterfaceC912780Zkf key2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        if (obj == null || !LJIIZILJ(obj, name)) {
            return false;
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = LIZIZ;
        if (type != FeatureType.DYNAMIC_MONITOR && type != FeatureType.MONITOR) {
            obj2 = null;
        } else {
            obj2 = concurrentHashMap.get(name);
        }
        if (Intrinsics.areEqual(name, "player_monitor_features") && (obj instanceof JSONObject)) {
            ConcurrentHashMap<String, Object> concurrentHashMap2 = LIZJ;
            final ALambdaS959S0100000_22 aLambdaS959S0100000_22 = new ALambdaS959S0100000_22(obj, 10);
            concurrentHashMap2.forEach(new BiConsumer(aLambdaS959S0100000_22) { // from class: X.0ZtS
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS959S0100000_22, "function");
                    this.LIZ = aLambdaS959S0100000_22;
                }

                @Override // java.util.function.BiConsumer
                public final /* synthetic */ void accept(Object obj3, Object obj4) {
                    this.LIZ.invoke(obj3, obj4);
                }
            });
        }
        LJIJJ(name, obj);
        int i = C912810Zki.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                try {
                    boolean z = C08EE.LIZ;
                    C08EE.LIZLLL("LFM-FeatureManager", new ALambdaS135S1200000_4(name, obj, type, 1));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.im.se.fea3", "rea1pufea", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z2 = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeatureManager", new ALambdaS181S1100000_4(name, type, 2));
                }
                InterfaceC912780Zkf interfaceC912780Zkf = LJIIJJI;
                if (interfaceC912780Zkf != null) {
                    interfaceC912780Zkf.LIZJ(obj, name);
                }
                for (Map.Entry<InterfaceC912780Zkf, List<String>> entry : LJIIIZ.entrySet()) {
                    if (entry.getValue().contains(name) && (key2 = entry.getKey()) != null) {
                        key2.LIZJ(obj, name);
                    }
                }
            }
        } else if (!Intrinsics.areEqual(obj2, obj)) {
            try {
                boolean z3 = C08EE.LIZ;
                C08EE.LIZLLL("LFM-FeatureManager", new ALambdaS135S1200000_4(name, obj, type, 0));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.im.se.fea3", "rea1pufea", "java/lang/Exception", ProfileManager.VERSION);
                boolean z4 = C08EE.LIZ;
                C08EE.LIZIZ("LFM-FeatureManager", new ALambdaS181S1100000_4(name, type, 1));
            }
            InterfaceC912780Zkf interfaceC912780Zkf2 = LJIIJJI;
            if (interfaceC912780Zkf2 != null) {
                interfaceC912780Zkf2.LIZJ(obj, name);
            }
            for (Map.Entry<InterfaceC912780Zkf, List<String>> entry2 : LJIIIZ.entrySet()) {
                if (entry2.getValue().contains(name) && (key = entry2.getKey()) != null) {
                    key.LIZJ(obj, name);
                }
            }
        }
        return true;
    }
}
