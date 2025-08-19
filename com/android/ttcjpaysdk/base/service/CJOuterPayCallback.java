package com.android.ttcjpaysdk.base.service;

import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface CJOuterPayCallback {
    public static final Companion Companion = Companion.$$INSTANCE;

    void onPayResult(String str);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final String getResultCode(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            String strOptString = KtSafeMethodExtensionKt.safeCreate(result).optString("code");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        }

        public final String getResultExtra(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            String strOptString = KtSafeMethodExtensionKt.safeCreate(result).optString(MiPushMessage.KEY_EXTRA);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        }

        public final String getResultMsg(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            String strOptString = KtSafeMethodExtensionKt.safeCreate(result).optString("msg");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        }

        public final String buildResultStr(String resultCode, String resultMsg, String extras) {
            Intrinsics.checkNotNullParameter(resultCode, "resultCode");
            Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
            Intrinsics.checkNotNullParameter(extras, "extras");
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "code", resultCode);
            KtSafeMethodExtensionKt.safePut(jSONObject, "msg", resultMsg);
            KtSafeMethodExtensionKt.safePut(jSONObject, MiPushMessage.KEY_EXTRA, extras);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
    }
}
