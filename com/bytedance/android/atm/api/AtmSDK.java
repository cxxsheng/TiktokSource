package com.bytedance.android.atm.api;

import X.C21428618mn;
import X.C824510WFy;
import X.InterfaceC21427718me;
import X.InterfaceC21430618n7;
import X.InterfaceC21430718n8;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.atm.api.service.EmptyAtmServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AtmSDK {
    public static boolean hasInit;
    public static final AtmSDK INSTANCE = new AtmSDK();
    public static final Lazy service$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(24));

    private final InterfaceC21430718n8 getService() {
        return (InterfaceC21430718n8) service$delegate.getValue();
    }

    public final InterfaceC21430618n7 getALogProxy() {
        if (!hasInit) {
            return null;
        }
        return getService().getALogProxy();
    }

    public final InterfaceC21430718n8 createATMService() {
        try {
            try {
                Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.atm.impl.service.AtmServiceImpl").getDeclaredConstructor(new Class[0]);
                Intrinsics.checkNotNullExpressionValue(constructor, "constructor");
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(new Object[0]);
                if (objNewInstance != null) {
                    return (InterfaceC21430718n8) objNewInstance;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.atm.api.service.IATMService");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.atm.api.AtmSDK", "createATMService", "java/lang/Throwable", ProfileManager.VERSION);
                return EmptyAtmServiceImpl.INSTANCE;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.atm.api.AtmSDK", "createATMService", "java/lang/Throwable", ProfileManager.VERSION);
            return EmptyAtmServiceImpl.INSTANCE;
        }
    }

    public final boolean onHookEvent(C824510WFy atmLancetModel) {
        Intrinsics.checkNotNullParameter(atmLancetModel, "atmLancetModel");
        return getService().onHookEvent(atmLancetModel);
    }

    public final void deleteStaticVariables(List<String> list) {
        if (list != null && !list.isEmpty()) {
            getService().deleteStaticVariables(list);
        }
    }

    public final void formatComponentRules(Map<String, ? extends Object> componentEventRules) {
        Intrinsics.checkNotNullParameter(componentEventRules, "componentEventRules");
        if (componentEventRules.isEmpty()) {
            return;
        }
        getService().formatComponentRules(componentEventRules);
    }

    public final InterfaceC21427718me getDataStore(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (eventName.length() == 0) {
            return null;
        }
        return getService().getDataStore(eventName);
    }

    public final void injectStaticVariables(Map<String, ? extends Function0<? extends Object>> staticVariables) {
        Intrinsics.checkNotNullParameter(staticVariables, "staticVariables");
        if (staticVariables.isEmpty()) {
            return;
        }
        getService().injectStaticVariables(staticVariables);
    }

    public final void init(C21428618mn atmSDKConfig) {
        Intrinsics.checkNotNullParameter(atmSDKConfig, "atmSDKConfig");
        if (hasInit) {
            return;
        }
        hasInit = true;
        getService().init(atmSDKConfig);
    }

    public final void sendOfflineEvent(Map<String, ? extends Object> ruleMap, boolean z) {
        Intrinsics.checkNotNullParameter(ruleMap, "ruleMap");
        getService().sendOfflineEvent(ruleMap, z);
    }

    public final void formatComponentRulesAsync(Map<String, ? extends Object> componentEventRules, Function1<? super Result<? extends Map<String, ? extends Object>>, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(componentEventRules, "componentEventRules");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        if (componentEventRules.isEmpty()) {
            return;
        }
        getService().formatComponentRulesAsync(componentEventRules, onFinished);
    }

    public final void init(Context context, C21428618mn atmSDKConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(atmSDKConfig, "atmSDKConfig");
        if (hasInit) {
            return;
        }
        hasInit = true;
        getService().init(atmSDKConfig, context);
    }

    public final void formatEncryptedRules(String str, Function1<? super Result<? extends Map<String, ? extends Object>>, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        if (str != null && str.length() != 0) {
            getService().formatEncryptedRules(str, onFinished);
            return;
        }
        Object objCreateFailure = ResultKt.createFailure(new Throwable("eventRule is null"));
        Result.m1866constructorimpl(objCreateFailure);
        onFinished.invoke(Result.m1865boximpl(objCreateFailure));
    }

    public final void reportComponentEvent(Map<String, ? extends Object> componentRule, JSONObject runtimeParams, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(componentRule, "componentRule");
        Intrinsics.checkNotNullParameter(runtimeParams, "runtimeParams");
        if ((map == null || map.isEmpty()) && componentRule.isEmpty()) {
            return;
        }
        getService().reportComponentEvent(componentRule, runtimeParams, map);
    }
}
