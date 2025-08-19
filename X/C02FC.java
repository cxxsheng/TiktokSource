package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.experiment.ABMockCacheOpt;
import com.ss.android.ugc.aweme.experiment.ABMockCacheWithVid;
import com.ss.android.ugc.aweme.experiment.ABMockInterceptFeatureAb;
import com.ss.android.ugc.aweme.experiment.ABMockRemoveUselessVid;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02FC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FC {
    public static final void LIZ(JsonObject jsonObject) {
        boolean asBoolean;
        boolean asBoolean2;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Lazy lazy = ABMockCacheOpt.LIZ;
        boolean asBoolean3 = false;
        try {
            JsonElement jsonElement = jsonObject.get("abmock_cache_opt");
            if (jsonElement != null) {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                Intrinsics.checkNotNullExpressionValue(asJsonPrimitive, "getAsJsonPrimitive(...)");
                if (asJsonPrimitive.isNumber()) {
                    if (asJsonPrimitive.getAsInt() != 0) {
                        asBoolean2 = true;
                    } else {
                        asBoolean2 = false;
                    }
                } else {
                    asBoolean2 = asJsonPrimitive.getAsBoolean();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_mock_experiment", 1).storeBoolean("abmock_cache_opt", asBoolean2);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_mock_experiment", 1).erase("abmock_cache_opt");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.abm7", "u", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
        Lazy lazy2 = ABMockCacheWithVid.LIZ;
        try {
            JsonElement jsonElement2 = jsonObject.get("abmock_cache_with_vid");
            if (jsonElement2 != null) {
                JsonPrimitive asJsonPrimitive2 = jsonElement2.getAsJsonPrimitive();
                Intrinsics.checkNotNullExpressionValue(asJsonPrimitive2, "getAsJsonPrimitive(...)");
                if (asJsonPrimitive2.isNumber()) {
                    if (asJsonPrimitive2.getAsInt() != 0) {
                        asBoolean = true;
                    } else {
                        asBoolean = false;
                    }
                } else {
                    asBoolean = asJsonPrimitive2.getAsBoolean();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_mock_experiment", 1).storeBoolean("abmock_cache_with_vid", asBoolean);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_mock_experiment", 1).erase("abmock_cache_with_vid");
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ex.abm6", "u", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th2);
        }
        Lazy lazy3 = ABMockRemoveUselessVid.LIZ;
        try {
            JsonElement jsonElement3 = jsonObject.get("abmock_remove_useless_vid");
            if (jsonElement3 != null) {
                JsonPrimitive asJsonPrimitive3 = jsonElement3.getAsJsonPrimitive();
                Intrinsics.checkNotNullExpressionValue(asJsonPrimitive3, "getAsJsonPrimitive(...)");
                if (asJsonPrimitive3.isNumber()) {
                    if (asJsonPrimitive3.getAsInt() != 0) {
                        asBoolean3 = true;
                    }
                } else {
                    asBoolean3 = asJsonPrimitive3.getAsBoolean();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_mock_experiment", 1).storeBoolean("abmock_remove_useless_vid", asBoolean3);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_mock_experiment", 1).erase("abmock_remove_useless_vid");
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ex.abm5", "u", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th3);
        }
        Lazy lazy4 = ABMockInterceptFeatureAb.LIZ;
        try {
            JsonElement jsonElement4 = jsonObject.get("abmock_intercept_feature_ab");
            if (jsonElement4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_mock_experiment", 1).storeBoolean("key_abmock_intercept_feature_ab", jsonElement4.getAsBoolean());
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_mock_experiment", 1).erase("key_abmock_intercept_feature_ab");
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ex.ABMockInterceptFeatureAb", "u", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th4);
        }
    }
}
