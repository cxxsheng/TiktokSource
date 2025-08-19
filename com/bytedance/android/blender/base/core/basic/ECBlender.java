package com.bytedance.android.blender.base.core.basic;

import X.AnonymousClass0292;
import X.AnonymousClass0293;
import X.AnonymousClass0294;
import X.C023N;
import X.C0CZV;
import X.C0O4L;
import X.C0O4N;
import X.C0O6V;
import X.C1031910cqo;
import X.C1899410zQ0;
import X.C18BL;
import X.C19897712mS;
import X.C1AKX;
import X.C1ECZ;
import X.C1EGC;
import X.C1EGH;
import X.C1EGI;
import X.C1EGJ;
import X.C1EGM;
import X.C1EGN;
import X.C1EGO;
import X.C1EGP;
import X.C1EGS;
import X.C1EGU;
import X.C1EGV;
import X.C1EGX;
import X.C20306614Qz;
import X.C2219771BnY;
import X.C2282541EFt;
import X.C2282551EFu;
import X.C358040Du3;
import X.C5807028c;
import X.C5810028f;
import X.C5811028g;
import X.C590420Myz;
import X.InterfaceC1899400zPz;
import X.InterfaceC1899420zQ1;
import X.InterfaceC2282691EGi;
import X.InterfaceC2282711EGk;
import X.InterfaceC2282811EGu;
import X.InterfaceC2282831EGw;
import X.InterfaceC5809028e;
import X.InterfaceC616802Lz;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.LruCache;
import bolts.Task;
import com.bytedance.android.blender.base.core.basic.ECBlender;
import com.bytedance.android.blender.base.core.connection.BlenderWsConnectionService;
import com.bytedance.android.blender.base.core.container.ContainerType;
import com.bytedance.android.blender.base.core.container.GravityType;
import com.bytedance.android.blender.base.core.network.prefetch.BlenderPrefetchService;
import com.bytedance.android.blender.base.core.network.prefetch.BlenderSettingsPrefetchService;
import com.bytedance.android.blender.base.core.network.prefetch.BlenderSettingsPrefetchService$prefetch$1$2$1;
import com.bytedance.android.blender.base.core.network.prefetch.DslFetchResult;
import com.bytedance.android.blender.base.core.network.prefetch.DslLoadType;
import com.bytedance.android.blender.base.core.preload.BlenderLynxTemplateService;
import com.bytedance.android.blender.base.core.render.BlenderLynxLoadPattern;
import com.bytedance.android.blender.base.core.render.BlenderRegister;
import com.bytedance.android.blender.base.core.render.BlenderStateService;
import com.bytedance.android.blender.base.core.render.BlenderViewService;
import com.bytedance.android.blender.base.core.render.ECBlenderRenderService;
import com.bytedance.android.blender.base.core.render.LoadPattern;
import com.bytedance.android.blender.base.core.util.BlenderFetchUtil;
import com.bytedance.android.blender.base.core.util.BlenderPreloadUtil;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderErrorResponse;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS129S1200000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class ECBlender {
    public final Uri LIZ;
    public final C2282551EFu LIZIZ;
    public final String LIZJ;
    public final C0CZV LIZLLL;
    public final C1EGS LJ;
    public final String LJFF;
    public final Context LJI;
    public final C1ECZ LJII;
    public C1EGP LJIIIIZZ;
    public final C2282551EFu LJIIIZ;
    public BlenderPrefetchService LJIIJ;
    public BlenderSettingsPrefetchService LJIIJJI;
    public C1EGJ LJIIL;
    public C5807028c LJIILIIL;
    public BlenderStateService LJIILJJIL;
    public BlenderViewService LJIILL;
    public C1EGH LJIILLIIL;
    public BlenderLynxTemplateService LJIIZILJ;
    public long LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public final C1EGX LJIJJLI;

    public final void LIZLLL(Map<String, C1EGM> map) {
        Regex regex = BlenderFetchUtil.LIZ;
        BlenderFetchUtil.LIZLLL(new ECBlender$startPrefetch$1(C1EGN.LIZ), CollectionsKt___CollectionsKt.toList(map.values()), new ALambdaS933S0100000_49(this, 5), new Function4<Boolean, BlenderResponse, Throwable, C1EGM, Unit>() { // from class: com.bytedance.android.blender.base.core.basic.ECBlender$startPrefetch$3
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, BlenderResponse blenderResponse, Throwable th, C1EGM c1egm) {
                String str;
                String message;
                JSONObject data;
                String message2;
                Object ttNetExtraInfo;
                C358040Du3 c358040Du3;
                boolean zBooleanValue = bool.booleanValue();
                BlenderResponse blenderErrorResponse = blenderResponse;
                Throwable th2 = th;
                C1EGM requestParams = c1egm;
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                String str2 = Logger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[framework][first api] ");
                sb.append(requestParams.LIZIZ);
                sb.append(" request end, state = ");
                if (zBooleanValue) {
                    str = "success";
                } else {
                    str = "error";
                }
                sb.append(str);
                sb.append(" , error: ");
                String str3 = "";
                if (th2 == null) {
                    message = "";
                } else {
                    message = th2.getMessage();
                }
                sb.append(message);
                sb.append(", scene=first screen，response=");
                if (blenderErrorResponse != null) {
                    data = blenderErrorResponse.getData();
                } else {
                    data = null;
                }
                sb.append(data);
                sb.append(" logid: ");
                Logger.LJ(StringBuilderCache.release(sb), "PrefetchApiEnd");
                C1EGH c1egh = this.this$0.LJIILLIIL;
                if (c1egh != null) {
                    String str4 = requestParams.LIZIZ;
                    if (blenderErrorResponse != null) {
                        ttNetExtraInfo = blenderErrorResponse.getTtNetExtraInfo();
                    } else {
                        ttNetExtraInfo = null;
                    }
                    if (ttNetExtraInfo instanceof C358040Du3) {
                        c358040Du3 = (C358040Du3) ttNetExtraInfo;
                    } else {
                        c358040Du3 = null;
                    }
                    c1egh.LJJJLL(str4, "gecko", c358040Du3);
                }
                if (zBooleanValue && blenderErrorResponse != null) {
                    this.this$0.getClass();
                } else {
                    if (th2 != null && (message2 = th2.getMessage()) != null) {
                        str3 = message2;
                    }
                    blenderErrorResponse = new BlenderErrorResponse(-1, str3);
                }
                BlenderPrefetchService blenderPrefetchService = this.this$0.LJIIJ;
                if (blenderPrefetchService != null) {
                    blenderPrefetchService.LJIJJLI(new C1EGV(requestParams.LIZIZ, zBooleanValue, blenderErrorResponse, requestParams.LJIIIIZZ), this.this$0.LJIJ);
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [X.1EGG] */
    public final void LIZIZ(Context context) {
        boolean z;
        boolean z2;
        C1EGJ c1egj;
        C20306614Qz c20306614Qz;
        InterfaceC2282691EGi interfaceC2282691EGiLJ;
        final BlenderLynxTemplateService blenderLynxTemplateService;
        Object obj;
        Object objFromJson;
        long jOptLong;
        JSONObject jSONObject;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(context, "context");
        C1EGH c1egh = this.LJIILLIIL;
        if (c1egh != null && (map = c1egh.LIZIZ) != null) {
            C18BL c18bl = c1egh.LIZJ;
            c18bl.getClass();
            c18bl.LIZ.putAll(map);
            String str = Logger.LIZ;
        }
        final BlenderSettingsPrefetchService blenderSettingsPrefetchService = this.LJIIJJI;
        if (blenderSettingsPrefetchService != null) {
            C0CZV c0czv = this.LIZLLL;
            if (c0czv != null && (jSONObject = c0czv.LIZIZ) != null) {
                jOptLong = jSONObject.optLong("settingsPrefetchDelayMs");
            } else {
                jOptLong = 30;
            }
            blenderSettingsPrefetchService.LIZLLL = C023N.LIZ(jOptLong, new Runnable() { // from class: X.1EGE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject2;
                    C1EGF c1egf;
                    JSONObject jSONObject3;
                    Map<String, C1EGM> mapLIZ;
                    C1EGP c1egp;
                    final BlenderSettingsPrefetchService blenderSettingsPrefetchService2 = blenderSettingsPrefetchService;
                    blenderSettingsPrefetchService2.getClass();
                    Logger.LJ("[framework][settings-prefetch] settings initial config start parse", "SettingsPrefetchConfigParseStart");
                    C1EGW c1egw = blenderSettingsPrefetchService2.LIZIZ;
                    if (c1egw != null && (jSONObject2 = c1egw.LIZIZ) != null) {
                        JSONObject jSONObject4 = c1egw.LIZJ;
                        WeakReference<C1EGP> weakReference = blenderSettingsPrefetchService2.LIZ;
                        if (weakReference != null && (c1egp = weakReference.get()) != null) {
                            c1egf = new C1EGF(jSONObject2, jSONObject4, c1egp);
                        } else {
                            c1egf = null;
                        }
                        C1EGU c1egu = (C1EGU) blenderSettingsPrefetchService2.LJI.getValue();
                        if (c1egu == null || (jSONObject3 = c1egu.LJJJ()) == null) {
                            jSONObject3 = new JSONObject();
                        }
                        if (c1egf != null && (mapLIZ = c1egf.LIZ(jSONObject3)) != null) {
                            C1EGI c1egi = (C1EGI) blenderSettingsPrefetchService2.LJII.getValue();
                            if (c1egi != null) {
                                c1egi.LJJIFFI(c1egf.LIZLLL, mapLIZ, c1egf.LJ);
                            }
                            C1EGW c1egw2 = blenderSettingsPrefetchService2.LIZIZ;
                            if (c1egw2 != null && c1egw2.LIZIZ != null) {
                                Regex regex = BlenderFetchUtil.LIZ;
                                BlenderFetchUtil.LIZLLL(new BlenderSettingsPrefetchService$prefetch$1$2$1(C1EGN.LIZ), CollectionsKt___CollectionsKt.toList(mapLIZ.values()), new ALambdaS933S0100000_49(blenderSettingsPrefetchService2, 6), new Function4<Boolean, BlenderResponse, Throwable, C1EGM, Unit>() { // from class: com.bytedance.android.blender.base.core.network.prefetch.BlenderSettingsPrefetchService$prefetch$1$2$3
                                    {
                                        super(4);
                                    }

                                    @Override // kotlin.jvm.functions.Function4
                                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, BlenderResponse blenderResponse, Throwable th, C1EGM c1egm) {
                                        String message;
                                        JSONObject data;
                                        String message2;
                                        Object ttNetExtraInfo;
                                        C358040Du3 c358040Du3;
                                        boolean zBooleanValue = bool.booleanValue();
                                        BlenderResponse blenderErrorResponse = blenderResponse;
                                        Throwable th2 = th;
                                        C1EGM requestParams = c1egm;
                                        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                                        String str2 = Logger.LIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("[framework][settings-prefetch] settings ");
                                        sb.append(requestParams.LIZIZ);
                                        sb.append(" request end, success: ");
                                        sb.append(zBooleanValue);
                                        sb.append(", error: ");
                                        if (th2 != null) {
                                            message = th2.getMessage();
                                        } else {
                                            message = null;
                                        }
                                        sb.append(message);
                                        sb.append(", scene=first screen，response=");
                                        if (blenderErrorResponse != null) {
                                            data = blenderErrorResponse.getData();
                                        } else {
                                            data = null;
                                        }
                                        sb.append(data);
                                        Logger.LJ(StringBuilderCache.release(sb), "SettingsPrefetchApiEnd");
                                        C1EGO c1ego = (C1EGO) blenderSettingsPrefetchService2.LJ.getValue();
                                        if (c1ego != null) {
                                            String str3 = requestParams.LIZ;
                                            if (blenderErrorResponse != null) {
                                                ttNetExtraInfo = blenderErrorResponse.getTtNetExtraInfo();
                                            } else {
                                                ttNetExtraInfo = null;
                                            }
                                            if (ttNetExtraInfo instanceof C358040Du3) {
                                                c358040Du3 = (C358040Du3) ttNetExtraInfo;
                                            } else {
                                                c358040Du3 = null;
                                            }
                                            c1ego.LJJJLL(str3, "settings", c358040Du3);
                                        }
                                        if (!zBooleanValue || blenderErrorResponse == null) {
                                            if (th2 == null || (message2 = th2.getMessage()) == null) {
                                                message2 = "";
                                            }
                                            blenderErrorResponse = new BlenderErrorResponse(-1, message2);
                                        }
                                        C1EGV c1egv = new C1EGV(requestParams.LIZIZ, zBooleanValue, blenderErrorResponse, requestParams.LJIIIIZZ);
                                        BlenderSettingsPrefetchService blenderSettingsPrefetchService3 = blenderSettingsPrefetchService2;
                                        if (blenderSettingsPrefetchService3.LIZJ) {
                                            Logger.LJ("[framework][settings-prefetch] settings upToWork right now", "SettingsPrefetchApiUpToWorkRT");
                                            blenderSettingsPrefetchService3.LIZIZ(c1egv, System.currentTimeMillis());
                                        }
                                        if (!blenderSettingsPrefetchService3.LIZJ) {
                                            Logger.LJ("[framework][settings-prefetch] settings upToWork delay", "SettingsPrefetchApiUpToWorkDelay");
                                            ArraysKt___ArraysJvmKt.plus(blenderSettingsPrefetchService3.LJIIIIZZ, new C2219771BnY(c1egv, System.currentTimeMillis()));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }
                    }
                }
            });
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("main_url", this.LJII.LIZIZ);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str2 = this.LJII.LJI;
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = null;
        if (!z) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "js_kv_methods_20191113", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            String str4 = (String) sharedPreferences.getAll().get(str2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (str4 != null && str4.length() > 0) {
                objFromJson = GsonProtectorUtils.fromJson(new Gson(), str4, new TypeToken<HashMap<String, Object>>() { // from class: X.01iX
                }.getType());
            } else {
                objFromJson = null;
            }
            linkedHashMap3.put(str2, objFromJson);
            linkedHashMap2.put("storage_data", linkedHashMap3);
        }
        C5807028c c5807028c = this.LJIILIIL;
        if (c5807028c != null) {
            Uri uri = this.LIZ;
            Intrinsics.checkNotNullParameter(uri, "uri");
            C590420Myz c590420Myz = C590420Myz.LIZ;
            Map<String, Object> map2 = c5807028c.LIZLLL;
            c590420Myz.getClass();
            Map<? extends String, ? extends Object> mapLIZIZ = C590420Myz.LIZIZ("", map2, null);
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            try {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str5 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str5);
                    if (queryParameter != null) {
                        linkedHashMap4.put(str5, queryParameter);
                    }
                }
                linkedHashMap4.putAll(linkedHashMap);
                Result.m1866constructorimpl(linkedHashMap);
                obj = linkedHashMap;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.hy.ble4", "inglpro7", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
            if (thM1869exceptionOrNullimpl != null) {
                Logger.LIZIZ("[block][state] initGlobalProps", thM1869exceptionOrNullimpl);
            }
            Map<String, Object> map3 = c5807028c.LIZJ;
            map3.putAll(mapLIZIZ);
            map3.putAll(linkedHashMap2);
            map3.put("queryItems", linkedHashMap4);
        }
        Logger.LJ("[framework][initial config] load initial config start", "LoadInitialConfigStart");
        C1EGH c1egh2 = this.LJIILLIIL;
        if (c1egh2 != null) {
            c1egh2.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "fetch_initial_config_start");
        }
        final String str6 = this.LJII.LJ;
        Observable.create(new ObservableOnSubscribe() { // from class: X.02Rv
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Response> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                BlenderPreloadUtil blenderPreloadUtil = BlenderPreloadUtil.LIZ;
                String str7 = str6;
                final ECBlender eCBlender = this;
                InterfaceC631502Rq interfaceC631502Rq = new InterfaceC631502Rq() { // from class: X.02Ru
                    @Override // X.InterfaceC631502Rq
                    public final void LIZ(Response res) {
                        Intrinsics.checkNotNullParameter(res, "res");
                        if (res.isSucceed()) {
                            emitter.onNext(res);
                        } else {
                            emitter.onError(new Throwable(res.getErrorInfo().toString(), new Throwable(String.valueOf(res.getFrom()))));
                        }
                    }

                    @Override // X.InterfaceC631502Rq
                    public final boolean LIZIZ(String sourceUrl, RequestParams params) {
                        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
                        Intrinsics.checkNotNullParameter(params, "params");
                        BlenderPreloadUtil blenderPreloadUtil2 = BlenderPreloadUtil.LIZ;
                        ArrayList<String> arrayList = eCBlender.LIZIZ.LJFF;
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        blenderPreloadUtil2.getClass();
                        boolean zLJ = BlenderPreloadUtil.LJ(sourceUrl, arrayList);
                        if (!zLJ) {
                            eCBlender.LJIJI = true;
                        }
                        return zLJ;
                    }
                };
                blenderPreloadUtil.getClass();
                BlenderPreloadUtil.LIZ(str7, null, interfaceC631502Rq);
            }
        }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS136S0100000_49((Function1) new Function1<Response, Unit>() { // from class: com.bytedance.android.blender.base.core.basic.ECBlender$preloadInitialConfig$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                Response response2 = response;
                ECBlender eCBlender = this.this$0;
                eCBlender.LJIJI = true;
                if (eCBlender.LJIJJ) {
                    Logger.LJ("[framework][initial config] already use default initialConfig", "UseDefaultInitialConfig");
                } else {
                    String str7 = Logger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[framework][initial config] load initial config end, res: success , resource_type: ");
                    sb.append(response2.getFrom());
                    Logger.LJ(StringBuilderCache.release(sb), "LoadInitialConfigSuccess");
                    BlenderPreloadUtil blenderPreloadUtil = BlenderPreloadUtil.LIZ;
                    Intrinsics.checkNotNull(response2);
                    blenderPreloadUtil.getClass();
                    String strLIZJ = BlenderPreloadUtil.LIZJ(response2);
                    if (strLIZJ != null) {
                        ECBlender eCBlender2 = this.this$0;
                        String lowerCase = String.valueOf(response2.getFrom()).toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        eCBlender2.LIZ(strLIZJ, lowerCase);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 2), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 4), 2));
        C1EGH c1egh3 = this.LJIILLIIL;
        if (c1egh3 != null) {
            c1egh3.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "fetch_page_dsl_start");
        }
        Logger.LJ("[framework][dsl api] request dsl api start", "RequestServerDslStart");
        String str7 = this.LJII.LIZLLL;
        if (!Intrinsics.areEqual(str7, "")) {
            C1EGN c1egn = C1EGN.LIZ;
            ?? r0 = new InterfaceC616802Lz() { // from class: X.1EGG
                @Override // X.InterfaceC616802Lz
                public final void onError(Throwable th2) {
                    String message;
                    String str8 = Logger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[framework][dsl api] dsl api request end, state = error , error: ");
                    if (th2 != null) {
                        message = th2.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    sb.append(", logid: ");
                    Logger.LJ(StringBuilderCache.release(sb), "RequestServerDslError");
                    C1EGH c1egh4 = this.LIZ.LJIILLIIL;
                    if (c1egh4 != null) {
                        c1egh4.LIZJ.LIZJ(Integer.valueOf(DslFetchResult.ERROR.getValue()), "fetch_page_dsl_result");
                    }
                }

                @Override // X.InterfaceC616802Lz
                public final void LIZ(BlenderResponse response) {
                    String strOptString;
                    Intrinsics.checkNotNullParameter(response, "response");
                    C1EGH c1egh4 = this.LIZ.LJIILLIIL;
                    if (c1egh4 != null) {
                        c1egh4.LIZJ.LIZJ(Integer.valueOf(DslFetchResult.SUCCESS.getValue()), "fetch_page_dsl_result");
                        String str8 = Logger.LIZ;
                    }
                    Logger.LJ("[framework][dsl api] dsl api request end, state = success, logid: ", "RequestServerDslSuccess");
                    try {
                        JSONObject data = response.getData();
                        if (data == null || (strOptString = data.optString("config_data")) == null) {
                            strOptString = "";
                        }
                        this.LIZ.LIZJ(DslLoadType.SERVER.getValue(), new JSONObject(strOptString));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.bl.ba.co.bas1.ECBlender$preloadRealDsl$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger.LIZIZ("[engine] [dsl api] dslApi error", th2);
                        C1EGH c1egh5 = this.LIZ.LJIILLIIL;
                        if (c1egh5 != null) {
                            c1egh5.LIZJ.LIZJ(Integer.valueOf(DslFetchResult.ERROR.getValue()), "fetch_page_dsl_result");
                        }
                    }
                }
            };
            c1egn.getClass();
            C1EGN.LIZJ(str7, r0);
        }
        final String schema = this.LJII.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[framework][preload] preloadMapreloadMainUrlinUrl start: ");
        sb.append(schema);
        Logger.LJ(StringBuilderCache.release(sb), "PreloadMainUrlStart");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(this.LJFF);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("main_url: ");
        sb2.append(schema);
        eCLoggerTag.i(StringBuilderCache.release(sb2));
        BlenderLynxLoadPattern blenderLynxLoadPattern = this.LJIIIZ.LJ;
        if (blenderLynxLoadPattern != null && ((Intrinsics.areEqual(blenderLynxLoadPattern.LIZIZ, LoadPattern.LOAD_AFTER_FIRST_PREFETCH_END.getValue()) || Intrinsics.areEqual(blenderLynxLoadPattern.LIZIZ, LoadPattern.LOAD_AFTER_ALL_PREFETCH_END.getValue()) || Intrinsics.areEqual(blenderLynxLoadPattern.LIZIZ, LoadPattern.LOAD_AFTER_TEMPLATE_BUNDLE.getValue()) || Intrinsics.areEqual(blenderLynxLoadPattern.LIZIZ, LoadPattern.LOAD_AFTER_TEMPLATE_BUNDLE_AND_BOTH_API_COMPLETE.getValue())) && (blenderLynxTemplateService = this.LJIIZILJ) != null)) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            Task.call(new Callable() { // from class: X.01yY
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object objCreateFailure2;
                    try {
                        blenderLynxTemplateService.LJJLIIIJLJLI(schema);
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.bl.ba.co.pre1.BlenderLynxTemplateService$preload$callable$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                    if (thM1869exceptionOrNullimpl2 != null) {
                        Logger.LIZIZ("preload failure", thM1869exceptionOrNullimpl2);
                    }
                    return Result.m1865boximpl(objCreateFailure2);
                }
            }, blenderLynxTemplateService.LIZLLL);
        }
        C1EGS c1egsLJI = this.LJIIIIZZ.LJI();
        if (c1egsLJI != null && (interfaceC2282691EGiLJ = c1egsLJI.LJ()) != null && interfaceC2282691EGiLJ.LIZIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (LoaderUtils.INSTANCE.isNotNullOrEmpty(schema) && z2) {
            str3 = schema;
        }
        if (str3 != null) {
            C1EGJ c1egj2 = this.LJIIL;
            if (c1egj2 != null) {
                C2282551EFu c2282551EFu = this.LIZIZ;
                c1egj2.LIZIZ = new C20306614Qz(schema, c2282551EFu.LIZLLL, c2282551EFu.LIZJ);
            }
            if (this.LIZIZ.LIZJ && (c1egj = this.LJIIL) != null && (c20306614Qz = c1egj.LIZIZ) != null) {
                C1EGH c1egh4 = this.LJIILLIIL;
                if (c1egh4 != null) {
                    c1egh4.LJIJI("preload_main_lynx", ProfileManager.VERSION);
                }
                C0O4L.LIZIZ(this.LJI, schema, c20306614Qz.LIZIZ, new ALambdaS129S1200000_49(c20306614Qz, this, schema, 0), this.LIZJ, this.LJIJJLI);
            }
        } else {
            C1EGH c1egh5 = this.LJIILLIIL;
            if (c1egh5 != null) {
                c1egh5.LJIJI("preload_main_lynx", "0");
            }
        }
        C023N.LIZ(350L, new Runnable() { // from class: X.1EGK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC2282701EGj interfaceC2282701EGjLIZLLL;
                String strLIZ;
                ECBlender eCBlender = this.a;
                try {
                    if (!eCBlender.LJIJI) {
                        eCBlender.LJIJJ = true;
                        Logger.LJ("[framework][initial config] handle with default initialConfig", "DefaultInitialConfig");
                        C1EGS c1egsLJI2 = eCBlender.LJIIIIZZ.LJI();
                        if (c1egsLJI2 != null && (interfaceC2282701EGjLIZLLL = c1egsLJI2.LIZLLL()) != null && (strLIZ = interfaceC2282701EGjLIZLLL.LIZ()) != null) {
                            eCBlender.LIZ(strLIZ, "default");
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.bl.ba.co.bas1.ECBlender$startWaitConfigResults$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(String sourceType, JSONObject jSONObject) {
        String value;
        C1EGH c1egh = this.LJIILLIIL;
        if (c1egh != null) {
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            C18BL c18bl = c1egh.LIZJ;
            String lowerCase = sourceType.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            c18bl.LIZIZ(lowerCase, "dsl_source_type");
            String str = Logger.LIZ;
            if (Intrinsics.areEqual(sourceType, DslLoadType.SERVER.getValue())) {
                c1egh.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "fetch_page_dsl_end");
            }
        }
        DslLoadType dslLoadType = DslLoadType.SERVER;
        if (Intrinsics.areEqual(sourceType, dslLoadType.getValue())) {
            value = dslLoadType.getValue();
        } else {
            value = DslLoadType.GECKO.getValue();
        }
        BlenderPrefetchService blenderPrefetchService = this.LJIIJ;
        if (blenderPrefetchService != null) {
            Pair pair = new Pair(value, jSONObject);
            blenderPrefetchService.LJII.put(pair.getFirst(), pair);
            Function1<? super Pair<String, ? extends JSONObject>, Unit> function1 = blenderPrefetchService.LJIIIZ;
            if (function1 != null) {
                function1.invoke(pair);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.blender.base.core.basic.ECBlender.LIZ(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [X.1EGX] */
    public ECBlender(Uri uri, C2282551EFu blenderParams, String sessionId, C0CZV c0czv, C1EGS abilityProvider) {
        int clientValue;
        float fFloatValue;
        Object obj;
        Map<String, String> map;
        BlenderLynxLoadPattern blenderLynxLoadPattern;
        String str;
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(blenderParams, "blenderParams");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(abilityProvider, "abilityProvider");
        this.LIZ = uri;
        this.LIZIZ = blenderParams;
        this.LIZJ = sessionId;
        this.LIZLLL = c0czv;
        this.LJ = abilityProvider;
        this.LJFF = "ECBlender";
        Context mainActivity = ActivityStack.getMainActivity();
        this.LJI = mainActivity == null ? AppContextManager.INSTANCE.getApplicationContext() : mainActivity;
        final C1ECZ c1ecz = new C1ECZ(blenderParams);
        String value = ContainerType.FULLSCREEN.getValue();
        String queryParameter = uri.getQueryParameter("type");
        c1ecz.LJFF = queryParameter != null ? queryParameter : value;
        c1ecz.LIZ.getClass();
        int i = 0;
        c1ecz.LIZIZ = C1031910cqo.LIZJ(uri, "url", false);
        c1ecz.LIZ.getClass();
        String queryParameter2 = uri.getQueryParameter("dsl_api_config");
        c1ecz.LIZLLL = queryParameter2 == null ? "" : queryParameter2;
        c1ecz.LIZ.getClass();
        c1ecz.LJ = C1031910cqo.LIZJ(uri, "initial_config", true);
        String value2 = LoadPattern.LOAD_AFTER_ALL_PREFETCH_END.getValue();
        String queryParameter3 = uri.getQueryParameter("render_first_screen_with_ui_thread");
        c1ecz.LIZJ = queryParameter3 != null ? queryParameter3 : value2;
        String queryParameter4 = uri.getQueryParameter("local_cache_key");
        c1ecz.LJI = queryParameter4 != null ? queryParameter4 : "";
        c1ecz.LJII = uri.getBooleanQueryParameter("up_full_screen", true);
        c1ecz.LJIIIIZZ = C1ECZ.LIZ(uri, 73, "height_percent");
        String queryParameter5 = uri.getQueryParameter("gravity");
        queryParameter5 = queryParameter5 == null ? "bottom" : queryParameter5;
        GravityType[] gravityTypeArrValues = GravityType.values();
        int length = gravityTypeArrValues.length;
        while (true) {
            if (i < length) {
                GravityType gravityType = gravityTypeArrValues[i];
                if (Intrinsics.areEqual(queryParameter5, gravityType.getValue())) {
                    clientValue = gravityType.getClientValue();
                    break;
                }
                i++;
            } else {
                clientValue = 80;
                break;
            }
        }
        c1ecz.LJIIIZ = clientValue;
        String queryParameter6 = uri.getQueryParameter("mask_alpha");
        if (queryParameter6 != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(queryParameter6)) != null) {
            fFloatValue = floatOrNull.floatValue();
        } else {
            fFloatValue = 0.6f;
        }
        c1ecz.LJIIJ = fFloatValue;
        c1ecz.LJIIJJI = uri.getBooleanQueryParameter("enable_outside_click_close", true);
        c1ecz.LJIIL = C1ECZ.LIZ(uri, 8, "radius");
        c1ecz.LJIILIIL = C1ECZ.LIZ(uri, 8, "radius_top_left");
        c1ecz.LJIILJJIL = C1ECZ.LIZ(uri, 8, "radius_top_right");
        c1ecz.LJIILL = C1ECZ.LIZ(uri, 8, "radius_bottom_left");
        c1ecz.LJIILLIIL = C1ECZ.LIZ(uri, 8, "radius_bottom_right");
        c1ecz.LJIIZILJ = uri.getBooleanQueryParameter("trans_status_bar", true);
        C1ECZ.LIZ(uri, 100, "width_percent");
        c1ecz.LJIJ = uri.getBooleanQueryParameter("enable_nested_child_scroll", true);
        c1ecz.LJIJI = uri.getBooleanQueryParameter("pull_down_close", true);
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str2 : queryParameterNames) {
                String queryParameter7 = uri.getQueryParameter(str2);
                if (queryParameter7 != null) {
                    c1ecz.LJIJJ.put(str2, queryParameter7);
                }
            }
            Result.m1866constructorimpl(uri);
            obj = uri;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.con.BlenderContainerModel", "inwuri", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.LIZIZ("initWithUri get queryItems Error", thM1869exceptionOrNullimpl);
        }
        this.LJII = c1ecz;
        final String sessionId2 = this.LIZJ;
        final C0CZV c0czv2 = this.LIZLLL;
        Map<String, String> map2 = null;
        c0czv2 = c0czv2 == null ? new C0CZV(null, null, null, 15) : c0czv2;
        Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
        HashMap<String, C1EGP> map3 = C1AKX.LIZ;
        C1EGP c1egp = map3.get(sessionId2);
        if (c1egp == null) {
            c1egp = new C1EGP(c1ecz, c0czv2, sessionId2) { // from class: X.0OL9
                public final C0CZV LIZ;
                public final String LIZIZ;
                public final C1ECZ LIZJ;
                public final ConcurrentHashMap<Class<?>, Object> LIZLLL;
                public C2282551EFu LJ;

                @Override // X.C1EGP
                public final C2282551EFu LIZIZ() {
                    return this.LJ;
                }

                @Override // X.C1EGP
                public final C1ECZ LIZJ() {
                    return this.LIZJ;
                }

                @Override // X.C1EGP
                public final String LJ() {
                    return this.LIZIZ;
                }

                @Override // X.C1EGP
                public final C0CZV LJFF() {
                    return this.LIZ;
                }

                @Override // X.C1EGP
                public final C1EGS LJI() {
                    return (C1EGS) getService(C1EGS.class);
                }

                @Override // X.C1EGP
                public final void destory() {
                    Set<Class<?>> setKeySet = this.LIZLLL.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    Iterator<T> it = setKeySet.iterator();
                    while (it.hasNext()) {
                        Object obj2 = this.LIZLLL.get(it.next());
                        if (obj2 instanceof C0OLA) {
                            ((C0OLA) obj2).destory();
                        }
                    }
                    this.LIZLLL.clear();
                }

                @Override // X.C1EGP
                public final void LIZ(C2282551EFu params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    this.LJ = params;
                }

                @Override // X.C1EGP
                public final <T> T getService(Class<T> clazz) {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    return (T) this.LIZLLL.get(clazz);
                }

                @Override // X.C1EGP
                public final <T> void LIZLLL(Class<T> clazz, T t2) {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    this.LIZLLL.put(clazz, t2);
                }

                {
                    Intrinsics.checkNotNullParameter(sessionId2, "blenderInstanceId");
                    Intrinsics.checkNotNullParameter(c1ecz, "blenderContainerModel");
                    this.LIZ = c0czv2;
                    this.LIZIZ = sessionId2;
                    this.LIZJ = c1ecz;
                    this.LIZLLL = new ConcurrentHashMap<>();
                }
            };
            map3.put(sessionId2, c1egp);
        }
        this.LJIIIIZZ = c1egp;
        C2282551EFu c2282551EFu = this.LIZIZ;
        c2282551EFu.LJ = new BlenderLynxLoadPattern(c1egp, c1ecz.LIZJ);
        this.LJIIIZ = c2282551EFu;
        this.LJIJJLI = new C0O4N() { // from class: X.1EGX
            @Override // X.C0O4N
            public final void onPrepareTemplateEnd() {
                C1EGH c1egh = this.LIZ.LJIILLIIL;
                if (c1egh != null) {
                    c1egh.onPrepareTemplateEnd();
                }
            }

            @Override // X.C0O4N
            public final void onPrepareTemplateStart() {
                C1EGH c1egh = this.LIZ.LJIILLIIL;
                if (c1egh != null) {
                    c1egh.onPrepareTemplateStart();
                }
            }
        };
        this.LJIIIIZZ.LIZ(c2282551EFu);
        this.LJIIIIZZ.LIZLLL(InterfaceC1899420zQ1.class, new ECBlenderRenderService(new WeakReference(this.LJIIIIZZ)));
        BlenderStateService blenderStateService = new BlenderStateService(new WeakReference(this.LJIIIIZZ));
        this.LJIILJJIL = blenderStateService;
        this.LJIIIIZZ.LIZLLL(C1EGU.class, blenderStateService);
        WeakReference weakReference = new WeakReference(this.LJIIIIZZ);
        C0CZV c0czv3 = this.LIZLLL;
        if (c0czv3 != null && (map = c0czv3.LIZ) != null) {
            map.put("blender_instance_id", this.LIZJ);
            C2282551EFu c2282551EFuLIZIZ = this.LJIIIIZZ.LIZIZ();
            if (c2282551EFuLIZIZ != null && (blenderLynxLoadPattern = c2282551EFuLIZIZ.LJ) != null && (str = blenderLynxLoadPattern.LIZIZ) != null) {
                map.put("render_first_screen_with_ui_thread", str);
            }
            map2 = map;
        }
        C1EGH c1egh = new C1EGH(weakReference, map2);
        this.LJIILLIIL = c1egh;
        this.LJIIIIZZ.LIZLLL(C1EGO.class, c1egh);
        BlenderViewService blenderViewService = new BlenderViewService(new WeakReference(this.LJIIIIZZ));
        this.LJIILL = blenderViewService;
        this.LJIIIIZZ.LIZLLL(InterfaceC2282831EGw.class, blenderViewService);
        BlenderLynxTemplateService blenderLynxTemplateService = new BlenderLynxTemplateService(new WeakReference(this.LJIIIIZZ));
        this.LJIIZILJ = blenderLynxTemplateService;
        this.LJIIIIZZ.LIZLLL(InterfaceC2282811EGu.class, blenderLynxTemplateService);
        this.LJIIIIZZ.LIZLLL(InterfaceC1899400zPz.class, new C1899410zQ0(new WeakReference(this.LJIIIIZZ)));
        BlenderPrefetchService blenderPrefetchService = new BlenderPrefetchService(new WeakReference(this.LJIIIIZZ));
        this.LJIIJ = blenderPrefetchService;
        this.LJIIIIZZ.LIZLLL(C1EGI.class, blenderPrefetchService);
        BlenderSettingsPrefetchService blenderSettingsPrefetchService = new BlenderSettingsPrefetchService(new WeakReference(this.LJIIIIZZ));
        this.LJIIJJI = blenderSettingsPrefetchService;
        this.LJIIIIZZ.LIZLLL(InterfaceC2282711EGk.class, blenderSettingsPrefetchService);
        C1EGJ c1egj = new C1EGJ(this.LJ.LIZJ().LIZ(), new WeakReference(this.LJIIIIZZ));
        this.LJIIL = c1egj;
        this.LJIIIIZZ.LIZLLL(AnonymousClass0294.class, c1egj);
        this.LJIIIIZZ.LIZLLL(AnonymousClass0293.class, new C5811028g(this.LIZ, new WeakReference(this.LJIIIIZZ)));
        C5807028c c5807028c = new C5807028c(this.LIZJ, c1ecz.LIZIZ, new WeakReference(this.LJIIIIZZ));
        this.LJIILIIL = c5807028c;
        this.LJIIIIZZ.LIZLLL(AnonymousClass0292.class, c5807028c);
        this.LJIIIIZZ.LIZLLL(InterfaceC5809028e.class, new C5810028f(new WeakReference(this.LJIIIIZZ)));
        final C1EGP c1egp2 = this.LJIIIIZZ;
        c1egp2.LIZLLL(C0O6V.class, new BlenderWsConnectionService(new WeakReference(c1egp2)));
        c1egp2.LIZLLL(C1EGC.class, new C1EGC(c1egp2) { // from class: X.1EGB
            public final C1EGP LIZ;
            public final C1ECZ LIZIZ;

            @Override // X.C1EGC
            public final boolean LIZ() {
                return Intrinsics.areEqual(this.LIZIZ.LJFF, ContainerType.POPUP.getValue());
            }

            {
                Intrinsics.checkNotNullParameter(c1egp2, "blenderContext");
                this.LIZ = c1egp2;
                this.LIZIZ = c1egp2.LIZJ();
            }
        });
        this.LJ.LIZ(new WeakReference<>(this.LJIIIIZZ));
        c1egp2.LIZLLL(C1EGS.class, this.LJ);
        BlenderSettingsPrefetchService blenderSettingsPrefetchService2 = this.LJIIJJI;
        if (blenderSettingsPrefetchService2 != null) {
            blenderSettingsPrefetchService2.LIZJ();
        }
        BlenderRegister.LIZ();
        LruCache<String, C2282541EFt> lruCache = C19897712mS.LIZ;
        String key = this.LIZJ;
        C2282541EFt c2282541EFt = new C2282541EFt(this.LIZ, this.LIZIZ, key, this.LIZLLL, this.LJ);
        Intrinsics.checkNotNullParameter(key, "key");
        LruCache<String, C2282541EFt> lruCache2 = C19897712mS.LIZ;
        if (lruCache2.get(key) == null) {
            lruCache2.put(key, c2282541EFt);
        }
        C1EGH c1egh2 = this.LJIILLIIL;
        if (c1egh2 != null) {
            c1egh2.LIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()), "container_init_end");
            String str3 = Logger.LIZ;
        }
    }
}
