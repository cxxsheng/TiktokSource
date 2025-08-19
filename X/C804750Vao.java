package X;

import com.bytedance.sdk.account.monitor.IAccountSdkMonitorService;
import com.bytedance.sdk.account.monitor.MonitorProcessor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0Vao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804750Vao {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final C20319614Vz LIZIZ;
    public static final C804750Vao LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C804750Vao.class), "monitorService", "getMonitorService()Lcom/bytedance/sdk/account/monitor/IAccountSdkMonitorService;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZJ = new C804750Vao();
        LIZIZ = new C20319614Vz(IAccountSdkMonitorService.class);
    }

    @JvmStatic
    public static final void LIZ(String str, JSONObject jSONObject) {
        C804750Vao c804750Vao = LIZJ;
        c804750Vao.getClass();
        IAccountSdkMonitorService iAccountSdkMonitorService = (IAccountSdkMonitorService) LIZIZ.getValue(c804750Vao, LIZ[0]);
        MonitorProcessor monitorProcessor = MonitorProcessor.LIZLLL;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        monitorProcessor.getClass();
        MonitorProcessor.LIZIZ(str, iAccountSdkMonitorService, new ALambdaS850S0100000_19(jSONObject, 92));
    }
}
