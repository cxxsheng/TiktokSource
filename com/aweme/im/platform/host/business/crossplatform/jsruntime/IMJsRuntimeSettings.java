package com.aweme.im.platform.host.business.crossplatform.jsruntime;

import X.C438301gQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_js_runtime_config")
/* loaded from: classes.dex */
public final class IMJsRuntimeSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMJsRuntimeSettings$value$2) new Function0<JsonObject>() { // from class: com.aweme.im.platform.host.business.crossplatform.jsruntime.IMJsRuntimeSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (JsonObject) SettingsManager.getInstance().getValueSafely("im_js_runtime_config", JsonObject.class, IMJsRuntimeSettings.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.aw.i.pla.hos.bu.cro1.jsr2.IMJsRuntimeSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JsonObject jsonObject = (JsonObject) objCreateFailure;
            if (jsonObject == null) {
                JsonObject jsonObject2 = IMJsRuntimeSettings.LIZ;
                return IMJsRuntimeSettings.LIZ;
            }
            return jsonObject;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((IMJsRuntimeSettings$config$2) new Function0<C438301gQ>() { // from class: com.aweme.im.platform.host.business.crossplatform.jsruntime.IMJsRuntimeSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C438301gQ invoke() {
            JsonObject jsonObject = IMJsRuntimeSettings.LIZ;
            C438301gQ c438301gQ = (C438301gQ) GsonUtil.LJII(C438301gQ.class, ((JsonElement) IMJsRuntimeSettings.LIZIZ.getValue()).toString());
            if (c438301gQ == null) {
                return new C438301gQ(0, null, true, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
            }
            return c438301gQ;
        }
    });

    public static C438301gQ LIZ() {
        return (C438301gQ) LIZJ.getValue();
    }
}
