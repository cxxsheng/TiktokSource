package com.bytedance.android.atm.api.service;

import X.C21428618mn;
import X.C824510WFy;
import X.InterfaceC21427718me;
import X.InterfaceC21430618n7;
import X.InterfaceC21430718n8;
import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class EmptyAtmServiceImpl implements InterfaceC21430718n8 {
    public static final EmptyAtmServiceImpl INSTANCE = new EmptyAtmServiceImpl();

    @Override // X.InterfaceC21430718n8
    public void deleteStaticVariables(List<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
    }

    @Override // X.InterfaceC21430718n8
    public void formatComponentRules(Map<String, ? extends Object> componentEventRules) {
        Intrinsics.checkNotNullParameter(componentEventRules, "componentEventRules");
    }

    @Override // X.InterfaceC21430718n8
    public void formatComponentRulesAsync(Map<String, ? extends Object> componentEventRules, Function1<? super Result<? extends Map<String, ? extends Object>>, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(componentEventRules, "componentEventRules");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
    }

    @Override // X.InterfaceC21430718n8
    public void formatEncryptedRules(String eventRule, Function1<? super Result<? extends Map<String, ? extends Object>>, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(eventRule, "eventRule");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
    }

    @Override // X.InterfaceC21430718n8
    public InterfaceC21430618n7 getALogProxy() {
        return null;
    }

    @Override // X.InterfaceC21430718n8
    public InterfaceC21427718me getDataStore(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return null;
    }

    @Override // X.InterfaceC21430718n8
    public void init(C21428618mn atmSDKConfig) {
        Intrinsics.checkNotNullParameter(atmSDKConfig, "atmSDKConfig");
    }

    @Override // X.InterfaceC21430718n8
    public void init(C21428618mn atmSDKConfig, Context context) {
        Intrinsics.checkNotNullParameter(atmSDKConfig, "atmSDKConfig");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC21430718n8
    public void injectStaticVariables(Map<String, ? extends Function0<? extends Object>> staticVariables) {
        Intrinsics.checkNotNullParameter(staticVariables, "staticVariables");
    }

    @Override // X.InterfaceC21430718n8
    public boolean onHookEvent(C824510WFy atmLancetModel) {
        Intrinsics.checkNotNullParameter(atmLancetModel, "atmLancetModel");
        return false;
    }

    @Override // X.InterfaceC21430718n8
    public void reportComponentEvent(Map<String, ? extends Object> componentRule, JSONObject runtimeParams, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(componentRule, "componentRule");
        Intrinsics.checkNotNullParameter(runtimeParams, "runtimeParams");
    }

    @Override // X.InterfaceC21430718n8
    public void sendOfflineEvent(Map<String, ? extends Object> ruleMap, boolean z) {
        Intrinsics.checkNotNullParameter(ruleMap, "ruleMap");
    }
}
