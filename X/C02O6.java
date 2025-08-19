package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.CaseFormat;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ExperimentBinding;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "对应kapt已下线，请勿使用", replaceWith = @ReplaceWith(expression = "ABManager", imports = {"com.bytedance.ies.abmock.ABManager"}))
/* renamed from: X.02O6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02O6 {
    @Deprecated(message = "对应kapt已下线，请勿使用", replaceWith = @ReplaceWith(expression = "ABManager#getXXValue", imports = {"com.bytedance.ies.abmock.ABManager"}))
    public static Object LIZ(String key) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(ExperimentBinding.class.getDeclaredMethod(O.C(FetchV3Method.METHOD_GET, CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, key), "Value"), new Class[0]), null, new Object[0]);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ab.uti.hos25", "gva", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
        }
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
            return null;
        }
        return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
    }
}
