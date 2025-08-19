package com.bytedance.android.atm.impl.service;

import X.C14OJ;
import X.C1795880wj1;
import X.C1796720wkN;
import X.C21426018mN;
import X.C21426418mR;
import X.C21427318ma;
import X.C21428118mi;
import X.C21428218mj;
import X.C21428418ml;
import X.C21428618mn;
import X.C373580Ee1;
import X.C824510WFy;
import X.InterfaceC21427718me;
import X.InterfaceC21430118n2;
import X.InterfaceC21430618n7;
import X.InterfaceC21430718n8;
import X.InterfaceC547201xz;
import android.content.Context;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.atm.impl.log.ALogProxyImpl;
import com.bytedance.android.atm.impl.model.AtmTrackConfigHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AtmServiceImpl implements InterfaceC21430718n8 {
    @Override // X.InterfaceC21430718n8
    public InterfaceC21430618n7 getALogProxy() {
        return ALogProxyImpl.LIZJ;
    }

    @Override // X.InterfaceC21430718n8
    public void formatComponentRules(Map<String, ? extends Object> componentEventRules) {
        Intrinsics.checkNotNullParameter(componentEventRules, "componentEventRules");
        C21428118mi.LIZLLL(componentEventRules, false);
    }

    @Override // X.InterfaceC21430718n8
    public InterfaceC21427718me getDataStore(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C21427318ma.LJ.getClass();
        return C21426018mN.LIZ(eventName);
    }

    @Override // X.InterfaceC21430718n8
    public void init(C21428618mn atmSDKConfig) {
        Intrinsics.checkNotNullParameter(atmSDKConfig, "atmSDKConfig");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C21428418ml.LIZ(atmSDKConfig);
        C21426418mR.LIZJ(jElapsedRealtime);
    }

    @DebugMetadata(c = "com.bytedance.android.atm.impl.service.AtmServiceImpl$formatComponentRulesAsync$1", f = "AtmServiceImpl.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.atm.impl.service.AtmServiceImpl$formatComponentRulesAsync$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Map $componentEventRules;
        public final /* synthetic */ Function1 $onFinished;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Map map, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$componentEventRules = map;
            this.$onFinished = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return new AnonymousClass1(this.$componentEventRules, this.$onFinished, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.android.atm.impl.service.AtmServiceImpl$formatComponentRulesAsync$1$1", f = "AtmServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.android.atm.impl.service.AtmServiceImpl$formatComponentRulesAsync$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;

            public C00631(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
                Intrinsics.checkNotNullParameter(completion, "completion");
                return AnonymousClass1.this.new C00631(completion);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    C21428118mi.LIZLLL(AnonymousClass1.this.$componentEventRules, false);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
                C00631 c00631 = new C00631(null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, c00631, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Function1 function1 = this.$onFinished;
            Map map = this.$componentEventRules;
            Result.m1866constructorimpl(map);
            function1.invoke(Result.m1865boximpl(map));
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC21430718n8
    public void injectStaticVariables(Map<String, ? extends Function0<? extends Object>> staticVariables) {
        Intrinsics.checkNotNullParameter(staticVariables, "staticVariables");
        C14OJ c14oj = C21428418ml.LJI;
        if (c14oj != null) {
            Map<String, Function0<Object>> mapLIZIZ = c14oj.LIZIZ();
            if (mapLIZIZ != null) {
                mapLIZIZ.putAll(staticVariables);
            } else {
                mapLIZIZ = null;
            }
            c14oj.LIZ(mapLIZIZ);
        }
    }

    @Override // X.InterfaceC21430718n8
    public void deleteStaticVariables(List<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        C14OJ c14oj = C21428418ml.LJI;
        if (c14oj != null) {
            Map<String, Function0<Object>> mapLIZIZ = c14oj.LIZIZ();
            if (mapLIZIZ != null) {
                for (Object obj : keys) {
                    if (mapLIZIZ.containsKey(obj)) {
                        mapLIZIZ.remove(obj);
                    }
                }
            } else {
                mapLIZIZ = null;
            }
            c14oj.LIZ(mapLIZIZ);
        }
    }

    @Override // X.InterfaceC21430718n8
    public boolean onHookEvent(C824510WFy atmLancetModel) {
        String str;
        InterfaceC21427718me dataStore;
        Intrinsics.checkNotNullParameter(atmLancetModel, "atmLancetModel");
        String str2 = AtmTrackConfigHandler.LIZ;
        String str3 = atmLancetModel.LIZ;
        if (str3 != null && str3.length() != 0) {
            Set<String> set = AtmTrackConfigHandler.LIZJ;
            if (set.isEmpty() || !set.contains(str3) || (str = atmLancetModel.LIZ) == null || str.length() <= 0 || (dataStore = getDataStore(str)) == null) {
                return false;
            }
            return dataStore.onHookEvent(atmLancetModel);
        }
        return false;
    }

    @DebugMetadata(c = "com.bytedance.android.atm.impl.service.AtmServiceImpl$formatEncryptedRules$1", f = "AtmServiceImpl.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.atm.impl.service.AtmServiceImpl$formatEncryptedRules$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2427711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $eventRule;
        public final /* synthetic */ Function1 $onFinished;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427711(String str, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$eventRule = str;
            this.$onFinished = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return new C2427711(this.$eventRule, this.$onFinished, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                    AtmServiceImpl$formatEncryptedRules$1$result$1 atmServiceImpl$formatEncryptedRules$1$result$1 = new AtmServiceImpl$formatEncryptedRules$1$result$1(this, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, atmServiceImpl$formatEncryptedRules$1$result$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Map map = (Map) obj;
                Function1 function1 = this.$onFinished;
                Result.m1866constructorimpl(map);
                function1.invoke(Result.m1865boximpl(map));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.atm.im.se.AtmServiceImpl$formatEncryptedRules$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                Function1 function12 = this.$onFinished;
                Object objCreateFailure = ResultKt.createFailure(e);
                Result.m1866constructorimpl(objCreateFailure);
                function12.invoke(Result.m1865boximpl(objCreateFailure));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC21430718n8
    public void sendOfflineEvent(Map<String, ? extends Object> ruleMap, boolean z) {
        Intrinsics.checkNotNullParameter(ruleMap, "ruleMap");
        if (z) {
            C21428118mi.LJIIIIZZ(ruleMap);
        } else {
            C21428118mi.LJIIIZ(ruleMap);
        }
    }

    @Override // X.InterfaceC21430718n8
    public void formatComponentRulesAsync(Map<String, ? extends Object> componentEventRules, Function1<? super Result<? extends Map<String, ? extends Object>>, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(componentEventRules, "componentEventRules");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        BuildersKt__Builders_commonKt.launch$default(C373580Ee1.LIZ(), null, null, new AnonymousClass1(componentEventRules, onFinished, null), 3, null);
    }

    @Override // X.InterfaceC21430718n8
    public void formatEncryptedRules(String eventRule, Function1<? super Result<? extends Map<String, ? extends Object>>, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(eventRule, "eventRule");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        BuildersKt__Builders_commonKt.launch$default(C373580Ee1.LIZ(), null, null, new C2427711(eventRule, onFinished, null), 3, null);
    }

    @Override // X.InterfaceC21430718n8
    public void init(C21428618mn atmSDKConfig, Context context) {
        Intrinsics.checkNotNullParameter(atmSDKConfig, "atmSDKConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C21428418ml.LIZ(atmSDKConfig);
        AtmTrackConfigHandler.LIZIZ(context);
        C21426418mR.LIZJ(jElapsedRealtime);
    }

    @Override // X.InterfaceC21430718n8
    public void reportComponentEvent(Map<String, ? extends Object> componentRule, JSONObject runtimeParams, Map<String, ? extends Object> map) {
        String strLIZJ;
        String strLIZJ2;
        String strLIZJ3;
        String strLIZJ4;
        String strLIZJ5;
        boolean z;
        Intrinsics.checkNotNullParameter(componentRule, "componentRule");
        Intrinsics.checkNotNullParameter(runtimeParams, "runtimeParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("componentRule: ");
        sb.append(componentRule);
        sb.append(", runtimeParams: ");
        sb.append(runtimeParams);
        sb.append(", commonRule: ");
        sb.append(map);
        String message = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(message, "message");
        C21426418mR.LJFF = SystemClock.elapsedRealtime();
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map2 = new HashMap();
            map2.put("status", "start");
            interfaceC547201xz.LIZ("spider_atm_component_event_report", map2);
        }
        Lazy lazy = ALogProxyImpl.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("message: ");
        sb2.append(message);
        ALogProxyImpl.LIZIZ("Spider_ATM_SDK_Send_Component_Event_Start", StringBuilderCache.release(sb2));
        InterfaceC21430118n2 interfaceC21430118n2 = C21428418ml.LIZ;
        if (interfaceC21430118n2 != null) {
            Map mapLIZIZ = C21428118mi.LIZIZ(map, componentRule);
            C21428118mi.LIZJ(mapLIZIZ, runtimeParams, false);
            if (mapLIZIZ != null) {
                Object obj = mapLIZIZ.get("tag");
                Object obj2 = null;
                if (obj == null || (strLIZJ = C21428218mj.LIZJ(obj)) == null) {
                    strLIZJ = "";
                }
                Object obj3 = mapLIZIZ.get("label");
                if (obj3 == null || (strLIZJ2 = C21428218mj.LIZJ(obj3)) == null) {
                    strLIZJ2 = "";
                }
                Object obj4 = mapLIZIZ.get("value");
                if (obj4 == null || (strLIZJ3 = C21428218mj.LIZJ(obj4)) == null) {
                    strLIZJ3 = "";
                }
                Object obj5 = mapLIZIZ.get("refer");
                if (obj5 == null || (strLIZJ4 = C21428218mj.LIZJ(obj5)) == null) {
                    strLIZJ4 = "";
                }
                Object obj6 = mapLIZIZ.get("log_extra");
                if (obj6 == null || (strLIZJ5 = C21428218mj.LIZJ(obj6)) == null) {
                    strLIZJ5 = "";
                }
                Object obj7 = mapLIZIZ.get("ad_extra_data");
                if (obj7 instanceof Map) {
                    obj2 = obj7;
                }
                C1795880wj1 c1795880wj1 = new C1795880wj1(strLIZJ, strLIZJ2, strLIZJ3, strLIZJ4, strLIZJ5, C21428218mj.LJ(C21428218mj.LIZIZ((Map) obj2)));
                if (c1795880wj1.LIZJ.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    try {
                        String strOptString = runtimeParams.optString("value", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "runtimeParams.optString(\"value\", \"\")");
                        c1795880wj1.LIZJ = strOptString;
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dat.DataProcessUtils", "fillValueAndLogExtraIfEmpty", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                String str = c1795880wj1.LJ;
                if (str == null || str.length() == 0) {
                    try {
                        c1795880wj1.LJ = runtimeParams.optString("log_extra", "");
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.atm.im.dat.DataProcessUtils", "fillValueAndLogExtraIfEmpty", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                C1796720wkN.LIZ(c1795880wj1);
                interfaceC21430118n2.LIZ(c1795880wj1);
                interfaceC21430118n2.onEvent(c1795880wj1);
            }
        }
        InterfaceC547201xz interfaceC547201xz2 = C21428418ml.LIZJ;
        if (interfaceC547201xz2 != null) {
            HashMap map3 = new HashMap();
            map3.put("status", "success");
            map3.put("duration", Long.valueOf(SystemClock.elapsedRealtime() - C21426418mR.LJFF));
            interfaceC547201xz2.LIZ("spider_atm_component_event_report", map3);
        }
        Lazy lazy2 = ALogProxyImpl.LIZ;
        ALogProxyImpl.LIZIZ("Spider_ATM_SDK_Send_Component_Event_Finish", "");
        C21426418mR.LJFF = 0L;
    }
}
