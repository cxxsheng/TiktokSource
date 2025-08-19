package X;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937090aNs {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Application LIZIZ() {
        Context context;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        InterfaceC937080aNr interfaceC937080aNr = C937100aNt.LIZ;
        if (interfaceC937080aNr != null) {
            context = interfaceC937080aNr.getContext();
        } else {
            context = null;
        }
        if (context == null) {
            try {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.set.LiveAppContextHelper", "getApplicationUsingReflection", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Application) {
                context = (Application) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            } else {
                context = null;
            }
        }
        if (!(context instanceof Application)) {
            return null;
        }
        return (Application) context;
    }

    @JvmStatic
    public static final void LIZ(String tag, Throwable e) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC937080aNr interfaceC937080aNr = C937100aNt.LIZ;
        if (interfaceC937080aNr != null) {
            interfaceC937080aNr.e(tag, e);
        }
    }

    @JvmStatic
    public static final void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC937080aNr interfaceC937080aNr = C937100aNt.LIZ;
        if (interfaceC937080aNr != null) {
            interfaceC937080aNr.i(tag, msg);
        }
    }

    @JvmStatic
    public static final void LIZLLL(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        InterfaceC937080aNr interfaceC937080aNr = C937100aNt.LIZ;
        if (interfaceC937080aNr != null) {
            interfaceC937080aNr.monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
        }
    }
}
