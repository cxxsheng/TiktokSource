package com.bytedance.android.btm.impl.setting;

import X.C2303341Ez3;
import X.C2303921Ezz;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.provider.BtmDefaultConfigProvider;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmSetting {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final LazySet LIZIZ;
    public static final Lazy LIZJ;
    public static final BtmSetting LIZLLL;

    public static Gson LIZ() {
        return (Gson) LIZJ.getValue();
    }

    public final C2303341Ez3 LIZIZ() {
        return (C2303341Ez3) LIZIZ.getValue(this, LIZ[0]);
    }

    public static void LIZLLL() {
        if (BtmDefaultConfigProvider.INSTANCE.isLazyOpt()) {
            C2303921Ezz.LIZ(AFLambdaS348S0000000_50.get$arr$(182));
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmSetting.class), "model", "getModel()Lcom/bytedance/android/btm/impl/setting/BtmSettingModel;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZLLL = new BtmSetting();
        LIZIZ = new LazySet(AFLambdaS348S0000000_50.get$arr$(181));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(180));
    }

    public static C2303341Ez3 LIZJ() throws JSONException {
        String setting;
        C2303341Ez3 c2303341Ez3 = new C2303341Ez3();
        ISettingDepend settingDepend = BtmHostDependManager.INSTANCE.getSettingDepend();
        if (settingDepend != null && (setting = settingDepend.getSetting()) != null) {
            try {
                Object objFromJson = LIZ().fromJson(setting, C2303341Ez3.class);
                Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gson.fromJson(settingStr…SettingModel::class.java)");
                return (C2303341Ez3) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.im.set.BtmSetting", "parseInternal", "java/lang/Exception", ProfileManager.VERSION);
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("error_code", 1005);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt(PushMessageHelper.ERROR_MESSAGE, setting);
                IMonitorDepend monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend();
                if (monitorDepend != null) {
                    monitorDepend.monitorEvent("btmsdk_monitor", jSONObject, null, jSONObject2);
                }
            }
        }
        return c2303341Ez3;
    }
}
