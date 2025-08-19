package com.bytedance.android.ec.core.hybrid.prefetch;

import X.C0NHP;
import X.C0NIM;
import X.C1886380z4z;
import X.C2004207mP;
import X.C337620D5h;
import X.C412680Fzz;
import X.C613940Nvp;
import X.C613950Nvq;
import X.C613970Nvs;
import X.C613990Nvu;
import X.C614000Nvv;
import X.C614010Nvw;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS195S0300000_14;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS19S1400000_14;
import kotlin.jvm.internal.ALambdaS38S2200000_14;
import kotlin.jvm.internal.ALambdaS84S1300000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class NativePrefetch {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public JSONObject LIZ;
    public Map<String, String> LIZIZ;
    public Long LIZLLL;
    public String LJFF;
    public boolean LJII;
    public final Map<String, C613970Nvs> LIZJ = new LinkedHashMap();
    public final long LJ = 60000;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(14));

    public final Map<String, C613950Nvq> LJ() {
        return (Map) this.LJI.getValue();
    }

    public void LJIILL() {
        this.LIZLLL = Long.valueOf(System.currentTimeMillis());
    }

    public final boolean LJIIJJI() {
        Object value;
        Object value2;
        C613950Nvq c613950Nvq = LJ().get(this.LJFF);
        if (c613950Nvq == null) {
            return false;
        }
        Boolean bool = c613950Nvq.LJI;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        String str = c613950Nvq.LJFF;
        if (str == null || str.length() <= 0) {
            return false;
        }
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue(str, hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings(str, value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue(str, hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    public synchronized void LIZIZ(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        this.LIZJ.remove(apiKey);
    }

    public void LJIIJ(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        this.LIZJ.put(apiKey, new C613970Nvs(0));
    }

    public static JsonObject LJIIL(Map map) {
        Set<String> setKeySet;
        JsonObject jsonObject = new JsonObject();
        if (map != null && (setKeySet = map.keySet()) != null) {
            for (String str : setKeySet) {
                jsonObject.addProperty(str, (String) map.get(str));
            }
        }
        return jsonObject;
    }

    public final synchronized JSONObject LJFF(String apiKey) {
        JSONObject jSONObjectLJJII;
        C614010Nvw c614010Nvw;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        jSONObjectLJJII = null;
        if (this.LIZJ.containsKey(apiKey)) {
            C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
            if (c613970Nvs != null) {
                c614010Nvw = c613970Nvs.LIZIZ;
            } else {
                c614010Nvw = null;
            }
            boolean z = false;
            if (c614010Nvw != null && c614010Nvw.LIZIZ == 1) {
                z = true;
            }
            if (z) {
                jSONObjectLJJII = LJJII(c614010Nvw, apiKey);
            }
        }
        return jSONObjectLJJII;
    }

    public final C0NHP LJII(String str) {
        C0NHP c0nhp;
        C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(str);
        if (c613970Nvs == null || (c0nhp = c613970Nvs.LIZJ) == null) {
            c0nhp = new C0NHP(null, null, null, null, null, null, null, null, null, null);
        }
        c0nhp.LJI(this.LIZLLL);
        c0nhp.LJII(this.LIZLLL);
        return c0nhp;
    }

    public void LJIILIIL(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        C0NHP c0nhpLJII = LJII(apiKey);
        c0nhpLJII.LJFF(Long.valueOf(System.currentTimeMillis()));
        C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
        if (c613970Nvs != null) {
            c613970Nvs.LIZJ = c0nhpLJII;
        }
    }

    public void LJIILJJIL(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        C0NHP c0nhpLJII = LJII(apiKey);
        c0nhpLJII.LJIIIIZZ(Long.valueOf(System.currentTimeMillis()));
        C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
        if (c613970Nvs != null) {
            c613970Nvs.LIZJ = c0nhpLJII;
        }
    }

    public final JSONObject LJIIZILJ(C613990Nvu c613990Nvu) {
        String strTakeIfNotBlank;
        String str;
        GeckoConfig geckoConfig;
        String accessKey;
        String strTakeIfNotBlank2;
        C613950Nvq c613950Nvq;
        String str2;
        String strTakeIfNotBlank3;
        GeckoConfig geckoConfig2;
        String offlineDir;
        String strTakeIfNotBlank4;
        Object objCreateFailure;
        File file;
        boolean z;
        Object value;
        Object value2;
        String strLIZLLL;
        if (c613990Nvu == null || (strLIZLLL = c613990Nvu.LIZLLL()) == null || (strTakeIfNotBlank = StringUtilsKt.takeIfNotBlank(strLIZLLL)) == null) {
            C613950Nvq c613950Nvq2 = LJ().get(this.LJFF);
            if (c613950Nvq2 != null && (str = c613950Nvq2.LJIIJJI) != null) {
                strTakeIfNotBlank = StringUtilsKt.takeIfNotBlank(str);
            } else {
                strTakeIfNotBlank = null;
            }
            if (strTakeIfNotBlank == null) {
                return null;
            }
        }
        Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
        if (liveForest != null && (geckoConfig = liveForest.getConfig().getGeckoConfig()) != null && (accessKey = geckoConfig.getAccessKey()) != null && (strTakeIfNotBlank2 = StringUtilsKt.takeIfNotBlank(accessKey)) != null && (c613950Nvq = LJ().get(this.LJFF)) != null && (str2 = c613950Nvq.LIZIZ) != null && (strTakeIfNotBlank3 = StringUtilsKt.takeIfNotBlank(str2)) != null && (geckoConfig2 = liveForest.getConfig().getGeckoConfig()) != null && (offlineDir = geckoConfig2.getOfflineDir()) != null && (strTakeIfNotBlank4 = StringUtilsKt.takeIfNotBlank(offlineDir)) != null) {
            try {
                file = new File(strTakeIfNotBlank4);
                if (!file.exists() || !file.isDirectory()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    file = null;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat1", "readConfigBySetting", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (file == null) {
                return null;
            }
            if (!ResLoadUtils.checkExist(file, strTakeIfNotBlank2, strTakeIfNotBlank3)) {
                Object c412680Fzz = new C412680Fzz(null, null);
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue(strTakeIfNotBlank, c412680Fzz, true)) == null) {
                        value2 = c412680Fzz;
                    }
                    c412680Fzz = OptSettingManager.getHostSettings(strTakeIfNotBlank, value2, c412680Fzz);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue(strTakeIfNotBlank, c412680Fzz, true)) != null) {
                        c412680Fzz = value;
                    }
                }
                JsonObject jsonObjectLIZ = ((C412680Fzz) c412680Fzz).LIZ();
                if (jsonObjectLIZ == null) {
                    return null;
                }
                return ECHybridGsonUtilKt.toJSONObject(jsonObjectLIZ);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1865boximpl(objCreateFailure);
        }
        return null;
    }

    public void LJIJJ(String apiKey, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        C0NHP c0nhpLJII = LJII(apiKey);
        c0nhpLJII.LJIIIIZZ = jSONObject;
        C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
        if (c613970Nvs != null) {
            c613970Nvs.LIZJ = c0nhpLJII;
        }
    }

    public synchronized void LJIJ(String str, String apiKey) {
        boolean z;
        NativePrefetch nativePrefetch;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (str == null) {
            return;
        }
        Map<String, C613970Nvs> map = this.LIZJ;
        NativePrefetchUtil.INSTANCE.getClass();
        if (!StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        C613970Nvs c613970Nvs = null;
        if (!z && (nativePrefetch = NativePrefetchUtil.LIZ.get(str)) != null) {
            c613970Nvs = (C613970Nvs) ((LinkedHashMap) nativePrefetch.LIZJ).get(apiKey);
        }
        map.put(apiKey, c613970Nvs);
    }

    public void LJIJI(int i, String apiKey) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        try {
            C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
            if (c613970Nvs != null) {
                C613970Nvs c613970Nvs2 = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
                if (c613970Nvs2 == null || (jSONObject = c613970Nvs2.LIZLLL) == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.putOpt("na_prefetch_config_from", Integer.valueOf(i));
                c613970Nvs.LIZLLL = jSONObject;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat1", "setConfigFrom", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public synchronized void LJIJJLI(C614010Nvw data, String apiKey) {
        ECBaseBridgeMethod.IReturn iReturn;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (this.LIZJ.containsKey(apiKey)) {
            C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
            if (c613970Nvs != null && (iReturn = c613970Nvs.LIZ) != null) {
                int i = data.LIZIZ;
                if (i != 1) {
                    if (i == 2) {
                        LIZLLL(apiKey, i, iReturn, "");
                    }
                } else {
                    LJJIFFI(apiKey, data, iReturn);
                }
                C613970Nvs c613970Nvs2 = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
                if (c613970Nvs2 != null) {
                    c613970Nvs2.LIZ = null;
                }
            } else {
                C613970Nvs c613970Nvs3 = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
                if (c613970Nvs3 != null) {
                    c613970Nvs3.LIZIZ = data;
                }
            }
        }
    }

    public void LJIL(String apiKey, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (jSONObject == null) {
            return;
        }
        try {
            C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
            if (c613970Nvs != null) {
                C613970Nvs c613970Nvs2 = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(apiKey);
                if (c613970Nvs2 == null || (jSONObject2 = c613970Nvs2.LIZLLL) == null) {
                    jSONObject2 = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.putOpt(next, jSONObject.opt(next));
                }
                c613970Nvs.LIZLLL = jSONObject2;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat1", "setPrefetchExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final JSONObject LJJII(C614010Nvw c614010Nvw, String str) {
        Object obj;
        JSONObject jSONObject;
        C0NHP c0nhp;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("raw", new JSONObject(c614010Nvw.LIZ));
            C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(str);
            if (c613970Nvs != null && (c0nhp = c613970Nvs.LIZJ) != null) {
                jSONObject2.putOpt("perf_timing", c0nhp.LIZ());
                jSONObject2.putOpt("net_detail", c0nhp.LJIIIIZZ);
            }
            C613970Nvs c613970Nvs2 = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(str);
            if (c613970Nvs2 != null && (jSONObject = c613970Nvs2.LIZLLL) != null) {
                jSONObject2.putOpt("extra_info", jSONObject);
            }
            Result.m1866constructorimpl(jSONObject2);
            obj = jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat1", "wrapre3d", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        JSONObject jSONObject3 = new JSONObject();
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = jSONObject3;
        }
        return (JSONObject) obj2;
    }

    public final void LJJ(Uri uri, String str, JSONObject jSONObject) {
        LJIILL();
        Ref.IntRef intRef = new Ref.IntRef();
        Observable observableCreate = Observable.create(new AOSubscribeS195S0300000_14(this, intRef, uri, 3));
        if (!this.LJII) {
            observableCreate = observableCreate.subscribeOn(Schedulers.io());
        }
        observableCreate.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS19S1400000_14(this, uri, intRef, str, jSONObject, 0), 0), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(uri, 1), 0));
    }

    public final void LJIIIZ(Object obj, C613940Nvp c613940Nvp, String str) {
        if (obj instanceof String) {
            ThreadUtilKt.LIZIZ(new ALambdaS84S1300000_14(this, obj, c613940Nvp, str, 0));
            LJIJJLI(new C614010Nvw((String) obj, 1, null), str);
        } else {
            if (obj instanceof NativePrefetchResponse) {
                NativePrefetchResponse nativePrefetchResponse = (NativePrefetchResponse) obj;
                LJIJJ(str, nativePrefetchResponse.getEcNetReportJSON());
                String data = nativePrefetchResponse.getData();
                if (data == null) {
                    data = "";
                }
                ThreadUtilKt.LIZIZ(new ALambdaS38S2200000_14(this, data, c613940Nvp, str, 0));
                LJIJJLI(new C614010Nvw(data, 1, null), str);
                return;
            }
            ECExceptionMonitor.ensureNotReachHere("invalid resp of na-prefetch");
        }
    }

    public final void LJJIFFI(String str, C614010Nvw c614010Nvw, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        C0NHP c0nhp;
        try {
            C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(str);
            if (c613970Nvs != null && (c0nhp = c613970Nvs.LIZJ) != null) {
                c0nhp.LIZLLL(Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObjectLJJII = LJJII(c614010Nvw, str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("code", 1);
            jSONObject.putOpt("data", jSONObjectLJJII);
            jSONObject.putOpt("status", Integer.valueOf(c614010Nvw.LIZIZ));
            iReturn.onRawSuccess(jSONObject);
            C613970Nvs c613970Nvs2 = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(str);
            if (c613970Nvs2 != null) {
                c613970Nvs2.LIZJ = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.pre3.nat1", "su", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL(str, 2, iReturn, "");
        }
    }

    public static String LJI(String str, String str2, String str3) {
        if (str2 != null && str3 != null && str != null) {
            try {
                Uri uri = Uri.parse(str);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int size = pathSegments.size() - 1; -1 < size && !Intrinsics.areEqual(pathSegments.get(size), str2); size--) {
                        String str4 = pathSegments.get(size);
                        Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                        arrayList.add(str4);
                    }
                    CollectionsKt___CollectionsJvmKt.reverse(arrayList);
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "/", null, null, 0, null, null, 62, null);
                    String string = uri.buildUpon().clearQuery().build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return StringsKt__StringsJVMKt.replace$default(string, strJoinToString$default, str3, false, 4, (Object) null);
                }
                Result.m1866constructorimpl(null);
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat1", "gres2stcha2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void LJIILLIIL(String str, C2004207mP c2004207mP, String str2) {
        JSONObject jSONObjectOptJSONObject;
        if (c2004207mP != null) {
            try {
                List<C614000Nvv> listLIZ = c2004207mP.LIZ();
                if (listLIZ != null) {
                    int i = 1;
                    if (!listLIZ.isEmpty()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject = new JSONObject(str);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        for (C614000Nvv c614000Nvv : listLIZ) {
                            String strLIZIZ = c614000Nvv.LIZIZ();
                            if (strLIZIZ != null) {
                                char[] cArr = new char[i];
                                cArr[0] = '.';
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZIZ, cArr, false, 0, 6, (Object) null);
                                if (listSplit$default != null && (!listSplit$default.isEmpty())) {
                                    int size = listSplit$default.size() - i;
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 < size) {
                                            String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, i2);
                                            if (str3 == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str3)) == null) {
                                                break;
                                            }
                                            i2++;
                                            jSONObject = jSONObjectOptJSONObject;
                                        } else {
                                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray((String) CollectionsKt___CollectionsKt.last(listSplit$default));
                                            if (jSONArrayOptJSONArray != null) {
                                                int length = jSONArrayOptJSONArray.length();
                                                for (int i3 = 0; i3 < length; i3++) {
                                                    String strOptString = jSONArrayOptJSONArray.optString(i3);
                                                    if (strOptString != null) {
                                                        String strLIZ = c614000Nvv.LIZ();
                                                        String str4 = "";
                                                        if (strLIZ == null) {
                                                            strLIZ = "";
                                                        }
                                                        String strLIZJ = c614000Nvv.LIZJ();
                                                        if (strLIZJ != null) {
                                                            str4 = strLIZJ;
                                                        }
                                                        ImageExtensionsKt.LJJIFFI(null, null, new C1886380z4z(strLIZ, str4), strOptString, null, null, null, null, true);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i = 1;
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        ECEventService eCEventService = ECEventService.INSTANCE;
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.putOpt("page_path", this.LJFF);
                            jSONObject2.putOpt("api_key", str2);
                            jSONObject2.putOpt("na_prefetch_api_img_start", Long.valueOf(jCurrentTimeMillis));
                            jSONObject2.putOpt("na_prefetch_api_img_parsed", Long.valueOf(jCurrentTimeMillis2));
                            jSONObject2.putOpt("na_prefetch_api_img_end", Long.valueOf(jCurrentTimeMillis3));
                            Result.m1866constructorimpl(jSONObject2.putOpt("resp_size", Integer.valueOf(str.length())));
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat1", "preapiim", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            } catch (Throwable th2) {
                                th = th2;
                                CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat1", "preapiim", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                return;
                            }
                        }
                        eCEventService.logV3("na_prefetch_api_img_timing", jSONObject2);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final void LIZ(C613940Nvp c613940Nvp, Uri uri, String str, JSONObject jSONObject) {
        String str2 = this.LJFF;
        if (str2 == null) {
            return;
        }
        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
        NativeRequestCache nativeRequestCache = new NativeRequestCache(c613940Nvp, str, jSONObject);
        nativePrefetchUtil.getClass();
        ConcurrentHashMap<String, CopyOnWriteArrayList<NativeRequestCache>> concurrentHashMap = NativePrefetchUtil.LIZIZ;
        CopyOnWriteArrayList<NativeRequestCache> copyOnWriteArrayList = concurrentHashMap.get(str2);
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            CopyOnWriteArrayList<NativeRequestCache> copyOnWriteArrayList2 = concurrentHashMap.get(str2);
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.add(nativeRequestCache);
            }
        } else {
            concurrentHashMap.put(str2, new CopyOnWriteArrayList<>(CollectionsKt__CollectionsJVMKt.listOf(nativeRequestCache)));
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("NativePrefetch");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addRequestPool apiKey: ");
        sb.append(c613940Nvp.LJIIIIZZ);
        sb.append(",enter_from:");
        sb.append(uri.getQueryParameter("enter_from"));
        sb.append(",path:");
        sb.append(str2);
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }

    public final void LIZLLL(String str, int i, ECBaseBridgeMethod.IReturn iReturn, String str2) throws JSONException {
        JSONObject jSONObject;
        C0NHP c0nhp;
        C0NHP c0nhp2;
        C613970Nvs c613970Nvs = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(str);
        if (c613970Nvs != null && (c0nhp2 = c613970Nvs.LIZJ) != null) {
            c0nhp2.LIZLLL(Long.valueOf(System.currentTimeMillis()));
        }
        JSONObject jSONObject2 = new JSONObject();
        C613970Nvs c613970Nvs2 = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(str);
        if (c613970Nvs2 != null && (c0nhp = c613970Nvs2.LIZJ) != null) {
            jSONObject2.putOpt("perf_timing", c0nhp.LIZ());
            jSONObject2.putOpt("net_detail", c0nhp.LJIIIIZZ);
        }
        C613970Nvs c613970Nvs3 = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(str);
        if (c613970Nvs3 != null && (jSONObject = c613970Nvs3.LIZLLL) != null) {
            jSONObject2.putOpt("extra_info", jSONObject);
        }
        C613970Nvs c613970Nvs4 = (C613970Nvs) ((LinkedHashMap) this.LIZJ).get(str);
        if (c613970Nvs4 != null) {
            c613970Nvs4.LIZJ = null;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("code", 0);
        jSONObject3.put("status", i);
        jSONObject3.put("errorMessage", str2);
        jSONObject3.putOpt("data", jSONObject2);
        iReturn.onRawSuccess(jSONObject3);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0452 A[Catch: all -> 0x046d, TryCatch #4 {all -> 0x046d, blocks: (B:136:0x0429, B:138:0x0452, B:139:0x0458, B:141:0x045f, B:142:0x0465), top: B:159:0x0429 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x045f A[Catch: all -> 0x046d, TryCatch #4 {all -> 0x046d, blocks: (B:136:0x0429, B:138:0x0452, B:139:0x0458, B:141:0x045f, B:142:0x0465), top: B:159:0x0429 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x046b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.C613940Nvp r38, android.net.Uri r39, java.lang.String r40, org.json.JSONObject r41) {
        /*
            Method dump skipped, instructions count: 1159
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch.LIZJ(X.0Nvp, android.net.Uri, java.lang.String, org.json.JSONObject):boolean");
    }

    public final Pair<String, String> LJIIIIZZ(String url, JSONObject jSONObject, String str, boolean z, JSONObject jSONObject2) {
        Uri uri;
        boolean z2;
        String strJoinToString$default;
        Boolean bool;
        String strJoinToString$default2;
        boolean z3;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri2 = Uri.parse(url);
            Intrinsics.checkNotNull(uri2);
            String string = uri2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(string, "http", false, 2, null)) {
                uri = uri2;
            } else {
                uri = Uri.parse(uri2.getQueryParameter("url"));
            }
            this.LJFF = uri.getPath();
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri2, "ec_request_id");
            final String queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(uri2, "na_prefetch_cert");
            if (queryParameterSafely != null || !C337620D5h.LIZJ(queryParameterSafely2)) {
                queryParameterSafely2 = null;
            }
            if (str == null) {
                if (queryParameterSafely2 == null) {
                    queryParameterSafely2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(queryParameterSafely2, "toString(...)");
                }
            } else {
                queryParameterSafely2 = str;
            }
            NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generate request id is ");
            sb.append(queryParameterSafely2);
            String strRelease = StringBuilderCache.release(sb);
            nativePrefetchUtil.getClass();
            NativePrefetchUtil.LJIIJ("NativePrefetch", strRelease);
            this.LIZ = jSONObject;
            this.LIZIZ = new LinkedHashMap();
            List<String> list = NativePrefetchUtil.LJFF.get(this.LJFF);
            if (list == null) {
                list = (List) NativePrefetchUtil.LJIIIZ(url).getFirst();
            }
            if (!StringsKt__StringsKt.isBlank(queryParameterSafely2)) {
                if (NativePrefetchUtil.LIZ.putIfAbsent(queryParameterSafely2, this) == null) {
                    NativePrefetchUtil.LIZJ.postDelayed(new Runnable() { // from class: X.0Nvx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            NativePrefetchUtil.LIZ.remove(queryParameterSafely2);
                        }
                    }, 60000L);
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if (z) {
                if (!z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C0NIM.LIZIZ(url, z3);
            }
            if (z2) {
                if (list == null) {
                    strJoinToString$default2 = null;
                } else {
                    strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list, "_", null, null, 0, null, null, 62, null);
                }
                return TuplesKt.to(queryParameterSafely2, strJoinToString$default2);
            }
            C613950Nvq c613950Nvq = LJ().get(this.LJFF);
            if (c613950Nvq == null || (bool = c613950Nvq.LJII) == null || !bool.booleanValue() || list == null || list.isEmpty() || (list.size() == 1 && list.contains("default"))) {
                LJJ(uri2, queryParameterSafely2, jSONObject2);
                if (list == null) {
                    strJoinToString$default = null;
                }
                return TuplesKt.to(queryParameterSafely2, strJoinToString$default);
            }
            LJIILL();
            final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NativePrefetch$startPrefetchWithMultipleConfig$job$1(list, this, uri2, queryParameterSafely2, jSONObject2, null), 2, null);
            NativePrefetchUtil.LIZJ.postDelayed(new Runnable() { // from class: X.0LPq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                }
            }, this.LJ);
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "_", null, null, 0, null, null, 62, null);
            return TuplesKt.to(queryParameterSafely2, strJoinToString$default);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat1", "hpre3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return TuplesKt.to("", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x012c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x021f  */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(org.json.JSONObject r25, android.net.Uri r26, int r27, java.lang.String r28, org.json.JSONObject r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch.LJJI(org.json.JSONObject, android.net.Uri, int, java.lang.String, org.json.JSONObject):void");
    }
}
