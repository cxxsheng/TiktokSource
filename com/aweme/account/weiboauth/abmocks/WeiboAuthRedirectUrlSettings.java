package com.aweme.account.weiboauth.abmocks;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("weibo_auth_redirect_url")
/* loaded from: classes.dex */
public final class WeiboAuthRedirectUrlSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((WeiboAuthRedirectUrlSettings$value$2) new Function0<String>() { // from class: com.aweme.account.weiboauth.abmocks.WeiboAuthRedirectUrlSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("weibo_auth_redirect_url", "https://api.snssdk.com/auth/login_success/");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
