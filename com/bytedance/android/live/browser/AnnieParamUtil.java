package com.bytedance.android.live.browser;

import X.C0E5W;
import X.C1439530nSG;
import X.C1482130oYy;
import X.C1527080pjT;
import X.C1621630sBy;
import X.C1708206fl;
import X.C1756906nc;
import X.C18D2;
import X.C2399231IpK;
import X.C313670CBe;
import X.C937180aO1;
import X.C937190aO2;
import X.C966360b95;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1481650oYC;
import X.InterfaceC1725406iX;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnnieParamUtil {
    public static final String[] LIZ = {"568863", "615883", "1349"};
    public static final Boolean LIZIZ = new SSettingKey<Boolean>() { // from class: X.0Oqg
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();
    public static final ConcurrentHashMap<String, Pair<Object, Boolean>> LIZJ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final Map<String, String> LJIIIIZZ() {
        HashMap map = new HashMap();
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        ILiveLogFilter filter = middlewareLiveLoggerInst.getFilter(IMiddlewarePageFilter.class);
        if (filter != null) {
            filter.filter(map);
        }
        ILiveLogFilter filter2 = middlewareLiveLoggerInst.getFilter(IRoom.class);
        if (filter2 != null) {
            filter2.filter(map);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) entry.getKey(), (CharSequence) "vs", false, 2, (Object) null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return MapsKt__MapsKt.toMutableMap(linkedHashMap);
    }

    public static JsonElement LJ(Object obj) {
        Gson gson = GsonHelper.get();
        if (obj instanceof JSONObject) {
            return GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) obj), Object.class));
        }
        if (obj instanceof JSONArray) {
            return GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, ((JSONArray) obj).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01iq
            }.getType()));
        }
        return GsonProtectorUtils.toJsonTree(gson, obj);
    }

    @JvmStatic
    public static final Object LJII(String str) {
        boolean z;
        Pair<Object, Boolean> pair;
        Boolean bool = LIZIZ;
        if (bool.booleanValue() && (pair = LIZJ.get(str)) != null) {
            return pair.getFirst();
        }
        Gson gson = C937190aO2.LIZ;
        Object objLIZLLL = C937180aO1.LIZLLL(str);
        if (bool.booleanValue()) {
            ConcurrentHashMap<String, Pair<Object, Boolean>> concurrentHashMap = LIZJ;
            if (objLIZLLL == null) {
                z = true;
            } else {
                z = false;
            }
            concurrentHashMap.put(str, TuplesKt.to(objLIZLLL, Boolean.valueOf(z)));
        }
        return objLIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.C2399231IpK r3) {
        /*
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext> r0 = com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext r2 = (com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext) r2
            if (r2 == 0) goto L54
            int r0 = r2.getUpdateVersionCode()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.LLLIL(r0)
            boolean r0 = r2.isNeedProtectUnderage()
            r3.LLLIIL(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AnnieParamUtil is_teen_mode = "
            r1.append(r0)
            int r0 = r3.LJLLLL()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "HybridParamUtil"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            boolean r0 = X.C0DT6.LIZ()
            if (r0 != 0) goto L4f
            java.lang.Boolean r1 = r2.isDarkMode()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6a
        L4f:
            java.lang.String r0 = "light"
        L51:
            r3.LLFZ(r0)
        L54:
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L69
            boolean r0 = r0.isLogin()
            r3.LLJILJILJ(r0)
        L69:
            return
        L6a:
            java.lang.String r0 = "dark"
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.AnnieParamUtil.LIZIZ(X.1IpK):void");
    }

    @JvmStatic
    public static final void LIZ(final C2399231IpK param) {
        boolean zBooleanValue;
        Map<String, String> commonParams;
        Intrinsics.checkNotNullParameter(param, "param");
        C1439530nSG.LIZ(new ALambdaS861S0100000_30(param, 447));
        C1439530nSG.LIZ(new Function0<Unit>() { // from class: com.bytedance.android.live.browser.AnnieParamUtil$appendAllFinalParams$2
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x0117  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 369
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.AnnieParamUtil$appendAllFinalParams$2.invoke():java.lang.Object");
            }
        });
        C1439530nSG.LIZ(new ALambdaS861S0100000_30(param, 448));
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OmZ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        param.LLILII(zBooleanValue);
        Object objValueOf = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).hostAppId());
        if (objValueOf == null) {
            objValueOf = 0;
        }
        if (ArraysKt___ArraysKt.contains(LIZ, objValueOf)) {
            param.LLJI();
        }
        IMiddlewareNetworkService iMiddlewareNetworkService = (IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class);
        if (iMiddlewareNetworkService != null && (commonParams = iMiddlewareNetworkService.getCommonParams()) != null) {
            String str = commonParams.get("ac");
            if (str != null) {
                param.LJLZ(str);
            }
            String str2 = commonParams.get("current_network_quality_info");
            if (str2 != null) {
                param.LLIIJI(str2);
            }
            C1439530nSG.LIZ(new ALambdaS578S0200000_53(param, (C2399231IpK) commonParams, (Map<String, String>) 3));
        }
    }

    @JvmStatic
    public static final Map<String, Object> LJI(String str) throws IOException {
        if (str == null) {
            return new HashMap();
        }
        WebResourceResponse webResourceResponseInterceptRequest = LiveResourcesDistribution.INSTANCE.interceptRequest(null, str);
        if (webResourceResponseInterceptRequest == null) {
            return new HashMap();
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(webResourceResponseInterceptRequest.getData()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(line);
                sb2.append('\n');
                sb.append(StringBuilderCache.release(sb2));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject_json = ");
                sb3.append((Object) sb);
                ALogger.i("HybridParamUtil", StringBuilderCache.release(sb3));
                try {
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    Lazy lazy = UtilsKt.LIZ;
                    return new ReadonlyJSONObjectMap(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.ann6", "ggeci", "org/json/JSONException", ProfileManager.VERSION);
                    ALogger.e("HybridParamUtil", "inject_json parse error");
                    return new HashMap();
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZLLL(C2399231IpK c2399231IpK, Context context) throws Resources.NotFoundException {
        int realNavigationBarHeight;
        Configuration configuration;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && AnnieConfigSettingKeys.AVOID_WORKER_THREAD_INVOKE_DECORVIEW.LIZ().booleanValue()) {
            realNavigationBarHeight = 0;
        } else {
            Iterator<String> it = AnnieConfigSettingKeys.TRY_FIX_NATIVIGATION_BAR_HEIGHT_DEVICE.LIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), Build.MODEL)) {
                        if (context != null) {
                            Resources resources = context.getResources();
                            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
                            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                                realNavigationBarHeight = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                            } else {
                                realNavigationBarHeight = 0;
                            }
                            Rect rect = new Rect();
                            if (context instanceof Activity) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), rect);
                                int iHeight = rect.height();
                                if (iHeight == ScreenUtils.getFullScreenHeight(context) - realNavigationBarHeight) {
                                    iHeight -= C1621630sBy.LJJII();
                                }
                                realNavigationBarHeight = Math.min(Math.max((ScreenUtils.getFullScreenHeight(context) - C1621630sBy.LJJII()) - iHeight, 0), realNavigationBarHeight);
                            } else if (!ScreenUtils.checkDeviceHasNavigationBar(context)) {
                            }
                        }
                    }
                } else {
                    realNavigationBarHeight = ScreenUtils.getRealNavigationBarHeight(context);
                    break;
                }
            }
        }
        int i = C1621630sBy.LJIILL(context).heightPixels - realNavigationBarHeight;
        c2399231IpK.LLJZIJLIL(C1621630sBy.LJJIJ(i));
        c2399231IpK.LLL(i);
        Resources resourcesLJIJI = C1621630sBy.LJIJI();
        if (resourcesLJIJI != null && (configuration = resourcesLJIJI.getConfiguration()) != null) {
            int i2 = configuration.orientation;
            if (i2 == 1) {
                c2399231IpK.LLJJJ(0);
            } else if (i2 == 2) {
                c2399231IpK.LLJJJ(1);
            }
        }
        c2399231IpK.LLLFF(C1621630sBy.LJJIJ(C1621630sBy.LJJI()));
        c2399231IpK.LLJLILLLLZIIL(C1621630sBy.LJJIJ(C1621630sBy.LJIILL(context).heightPixels));
        c2399231IpK.LLLFFI(C1621630sBy.LJJI());
    }

    public static void LIZJ(C2399231IpK c2399231IpK, String str, String str2) throws JSONException {
        IRoom value;
        Uri uri;
        Uri uri2;
        String queryParameter;
        Uri uri3;
        String queryParameter2;
        JsonElement jsonElementLJ;
        Uri uri4;
        String queryParameter3;
        JsonElement jsonElementLJ2;
        Uri uri5;
        String queryParameter4;
        List<String> listSplit$default;
        InterfaceC1725406iX interfaceC1725406iXLIZLLL;
        InterfaceC1162704Zy<Episode> episode;
        Episode value2;
        String secUid;
        String secUid2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            String currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            if (currentUserIdStr != null) {
                c2399231IpK.LLLILZ(currentUserIdStr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("userID = ");
                sb.append(currentUserIdStr);
                ALogger.i("HybridParamUtil", StringBuilderCache.release(sb));
            }
            String secUid3 = iMiddlewareUserCenterUser.getCurrentUser().getSecUid();
            if (secUid3 != null) {
                c2399231IpK.LLLI(secUid3);
            }
        }
        if (value != null) {
            String idStr = value.getIdStr();
            if (idStr != null) {
                c2399231IpK.LLJLLIL(idStr);
            }
            String ownerUserIdString = value.getOwnerUserIdString();
            if (ownerUserIdString != null) {
                c2399231IpK.LLD(ownerUserIdString);
            }
            IBaseUser owner = value.getOwner();
            if (owner != null && (secUid2 = owner.getSecUid()) != null) {
                c2399231IpK.LLLFZ(secUid2);
            }
        }
        VSScopeUtil.INSTANCE.getClass();
        if (VSScopeUtil.LIZ && (interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(null)) != null && (episode = ((ReplayDataContext) interfaceC1725406iXLIZLLL).getEpisode()) != null && (value2 = episode.getValue()) != null) {
            c2399231IpK.LLJLLIL(String.valueOf(value2.getIdExt()));
            c2399231IpK.LLD(C1708206fl.LIZ(value2));
            IBaseUser owner2 = value2.getOwner();
            if (owner2 != null && (secUid = owner2.getSecUid()) != null) {
                c2399231IpK.LLLFZ(secUid);
            }
        }
        JsonObject jsonObject = new JsonObject();
        if (!TextUtils.isEmpty(str) && (uri5 = Uri.parse(str)) != null && (queryParameter4 = uri5.getQueryParameter("settings_keys")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty()) {
            for (String str3 : listSplit$default) {
                Object objLJII = LJII(str3);
                if (objLJII != null) {
                    jsonObject.add(str3, GsonProtectorUtils.toJsonTree(new Gson(), objLJII));
                }
            }
        }
        c2399231IpK.LLLII(jsonObject);
        JsonObject jsonObject2 = new JsonObject();
        try {
            if (!TextUtils.isEmpty(str) && (uri4 = Uri.parse(str)) != null && (queryParameter3 = uri4.getQueryParameter("activity_settings")) != null) {
                JSONArray jSONArray = new JSONArray(queryParameter3);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArray.get(i);
                    if (obj != null && obj.toString().length() > 0) {
                        Object ugSettingsByKey = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getUgSettingsByKey(0, "data.common_info.extra." + obj);
                        if (ugSettingsByKey != null && (jsonElementLJ2 = LJ(ugSettingsByKey)) != null) {
                            jsonObject2.add(jSONArray.get(i).toString(), jsonElementLJ2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.ann6", "gacset1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HybridParamUtil", e);
        }
        c2399231IpK.LJZI(jsonObject2);
        JsonObject jsonObject3 = new JsonObject();
        try {
            if (!TextUtils.isEmpty(str) && (uri3 = Uri.parse(str)) != null && (queryParameter2 = uri3.getQueryParameter("dynamic_settings")) != null) {
                JSONArray jSONArray2 = new JSONArray(queryParameter2);
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    Object obj2 = jSONArray2.get(i2);
                    if (obj2 != null && obj2.toString().length() > 0) {
                        Object ugSettingsByKey2 = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getUgSettingsByKey(1, "data." + obj2);
                        if (ugSettingsByKey2 != null && (jsonElementLJ = LJ(ugSettingsByKey2)) != null) {
                            jsonObject3.add(jSONArray2.get(i2).toString(), jsonElementLJ);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.ann6", "gacdyset1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HybridParamUtil", e2);
        }
        c2399231IpK.LLILL(jsonObject3);
        Map<String, ? extends Object> map = new HashMap<>();
        if (!TextUtils.isEmpty(str) && (uri2 = Uri.parse(str)) != null && (queryParameter = uri2.getQueryParameter("ab_params")) != null && queryParameter.length() != 0) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray3 = new JSONArray(queryParameter);
            int length3 = jSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                arrayList.add(jSONArray3.get(i3).toString());
            }
            Map<String, Object> settings = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getSettings(arrayList);
            if (settings != null && !settings.isEmpty()) {
                JSONObject jSONObject = new JSONObject(settings.toString());
                Lazy lazy = UtilsKt.LIZ;
                map = new ReadonlyJSONObjectMap(jSONObject);
                c2399231IpK.LJLLLLLL(map);
            }
        } else {
            c2399231IpK.LJLLLLLL(map);
        }
        if (str != null) {
            uri = Uri.parse(str);
        } else {
            uri = null;
        }
        c2399231IpK.LLJ(LJI((String) new C18D2(str2, uri, null).LIZ("", "inject_json_url")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(C2399231IpK param, Context context, String str, String url, InterfaceC1481650oYC interfaceC1481650oYC) {
        String str2;
        JSONObject jSONObjectOptJSONObject;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(url, "url");
        AFLambdaS388S0000000_30 prefetchProvider = AFLambdaS388S0000000_30.get$arr$(167);
        AFLambdaS388S0000000_30 storageProvider = AFLambdaS388S0000000_30.get$arr$(168);
        final ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(param, 745);
        final ALambdaS914S0100000_30 aLambdaS914S0100000_302 = new ALambdaS914S0100000_30(param, 746);
        ALambdaS967S0100000_30 aLambdaS967S0100000_30 = new ALambdaS967S0100000_30(interfaceC1481650oYC, 76);
        Intrinsics.checkNotNullParameter(prefetchProvider, "prefetchProvider");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        if (str != null) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("inject_config_channel");
                if (queryParameter != null) {
                    JSONObject jSONObjectLIZJ = C1527080pjT.LIZJ(url, queryParameter, "inject_data.json");
                    if (jSONObjectLIZJ == null) {
                        str2 = "inject_json_miss";
                    } else {
                        str2 = null;
                    }
                    Uri uri = Uri.parse(url);
                    String path = uri.getPath();
                    if (path != null && jSONObjectLIZJ != null) {
                        str2 = "parse_detail_failed";
                        String queryParameter2 = uri.getQueryParameter("inject_scene");
                        if (queryParameter2 == null) {
                            queryParameter2 = "default";
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZJ.optJSONObject(path);
                        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(queryParameter2)) != null) {
                            if (jSONObjectOptJSONObject.optInt("disable_prefetch_inject") == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            try {
                                if (jSONObjectOptJSONObject.optInt("disable_storage_inject") == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ArrayList arrayList = new ArrayList();
                                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("api_storage_key");
                                if (jSONArrayOptJSONArray != null) {
                                    try {
                                        int length = jSONArrayOptJSONArray.length();
                                        for (int i = 0; i < length; i++) {
                                            String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                            arrayList.add(string);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.cac4", "reacon", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        return;
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList();
                                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("local_storage_key");
                                if (jSONArrayOptJSONArray2 != null) {
                                    int length2 = jSONArrayOptJSONArray2.length();
                                    for (int i2 = 0; i2 < length2; i2++) {
                                        try {
                                            String string2 = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i2);
                                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                            arrayList2.add(string2);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.cac4", "reacon", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            return;
                                        }
                                    }
                                }
                                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("dynamic_storage_keys");
                                if (jSONArrayOptJSONArray3 != null) {
                                    int length3 = jSONArrayOptJSONArray3.length();
                                    for (int i3 = 0; i3 < length3; i3++) {
                                        String string3 = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray3, i3);
                                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                        String strLIZ = C1482130oYy.LIZ(Uri.parse(str), string3);
                                        if (strLIZ != null) {
                                            arrayList2.add(strLIZ);
                                        }
                                    }
                                }
                                C966360b95 c966360b95 = new C966360b95(z, z2, arrayList, arrayList2);
                                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                Function1<Map<String, ? extends Object>, Unit> function1 = new Function1<Map<String, ? extends Object>, Unit>() { // from class: com.bytedance.android.live.browser.CacheParamUtil$injectCacheParam$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map) {
                                        Map<String, ? extends Object> it = map;
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        booleanRef.element = true;
                                        aLambdaS914S0100000_30.invoke(it);
                                        return Unit.INSTANCE;
                                    }
                                };
                                try {
                                    if (!c966360b95.LIZ) {
                                        String string4 = Uri.parse(url).buildUpon().clearQuery().build().toString();
                                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                                        JsonElement jsonElement = (JsonElement) prefetchProvider.invoke(string4);
                                        if (jsonElement != null && (jsonElement instanceof JsonObject) && ((JsonObject) jsonElement).size() > 0) {
                                            Object objFromJson = C0E5W.LIZJ.fromJson((JsonObject) jsonElement, new TypeToken<HashMap<String, Object>>() { // from class: X.01ir
                                            }.getType());
                                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                                            function1.invoke(objFromJson);
                                        }
                                    }
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.a.l.bro1.cac4", "injpre3d", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                                }
                                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                                boolean z4 = booleanRef.element;
                                Function2<Map<String, ? extends Object>, Boolean, Unit> function2 = new Function2<Map<String, ? extends Object>, Boolean, Unit>() { // from class: com.bytedance.android.live.browser.CacheParamUtil$injectCacheParam$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map, Boolean bool) {
                                        Map<String, ? extends Object> storageMap = map;
                                        boolean zBooleanValue = bool.booleanValue();
                                        Intrinsics.checkNotNullParameter(storageMap, "storageMap");
                                        booleanRef2.element = zBooleanValue;
                                        aLambdaS914S0100000_302.invoke(storageMap);
                                        return Unit.INSTANCE;
                                    }
                                };
                                if (context != null) {
                                    try {
                                        if (!c966360b95.LIZIZ) {
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            if (!z4) {
                                                Iterator<T> it = c966360b95.LIZJ.iterator();
                                                while (it.hasNext()) {
                                                    C1482130oYy.LIZIZ(context, (String) it.next(), linkedHashMap, storageProvider);
                                                }
                                                z3 = !linkedHashMap.isEmpty();
                                            } else {
                                                z3 = false;
                                            }
                                            Iterator<T> it2 = c966360b95.LIZLLL.iterator();
                                            while (it2.hasNext()) {
                                                C1482130oYy.LIZIZ(context, (String) it2.next(), linkedHashMap, storageProvider);
                                            }
                                            if (!linkedHashMap.isEmpty()) {
                                                function2.invoke(linkedHashMap, Boolean.valueOf(z3));
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        CatcherTrace.reportThrowable(th4, "c.b.a.l.bro1.cac4", "injsto2d", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th4));
                                    }
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                                C1482130oYy.LIZJ(booleanRef.element, booleanRef2.element, url, null, aLambdaS967S0100000_30);
                                return;
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                    }
                    if (str2 != null) {
                        try {
                            C1482130oYy.LIZJ(false, false, url, str2, aLambdaS967S0100000_30);
                        } catch (Throwable th6) {
                            th = th6;
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.cac4", "reacon", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }
}
