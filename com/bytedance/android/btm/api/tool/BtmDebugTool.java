package com.bytedance.android.btm.api.tool;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmDebugTool {
    public static final BtmDebugTool INSTANCE = new BtmDebugTool();
    public static final Lazy service$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(101));

    public final IDebugToolService getService() {
        return (IDebugToolService) service$delegate.getValue();
    }

    public final IPanelService getPanelService() {
        return getService().getPanelService();
    }

    public final IDebugToolService createService() {
        try {
            Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.btm.debugtool.DebugToolServiceImpl").getDeclaredConstructor(new Class[0]);
            Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(new Object[0]);
            if (objNewInstance != null) {
                return (IDebugToolService) objNewInstance;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.btm.api.tool.IDebugToolService");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.api.too1.BtmDebugTool", "cser", "java/lang/Throwable", ProfileManager.VERSION);
            return new EmptyDebugToolService();
        }
    }

    public final void initBcmConfigAbility(ISettingHandler iSettingHandler) {
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            getService().initBcmConfigAbility(iSettingHandler);
        }
    }

    public final void initBcmSettingAbility(ISettingHandler iSettingHandler) {
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            getService().initBcmSettingAbility(iSettingHandler);
        }
    }

    public final void onEventIntercepted(EventModelV1 eventModelV1) {
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            getService().onEventIntercepted(eventModelV1);
        }
    }

    public final void onRequestIntercepted(ToolNetRequestModel toolNetRequestModel) {
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            getService().onRequestIntercepted(toolNetRequestModel);
        }
    }

    public final void updateBcmChainInfo(JSONObject jSONObject) {
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            getService().updateBcmChainInfo(jSONObject);
        }
    }

    public final void updateSchemaPathInfo(JSONObject jSONObject) {
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            getService().updateSchemaPathInfo(jSONObject);
        }
    }

    public final void onLogReceived(String str, String str2) {
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            getService().onLogReceived(str, str2);
        }
    }
}
