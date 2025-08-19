package com.bytedance.android.live.browser.jsbridge;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class ApiHookImpl {
    static {
        new SettingKey("live_jsb_fuse_replace_forbidden", "", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    @JvmStatic
    public static final String LIZ(String str) {
        String str2;
        String versionCode;
        String str3 = "";
        if (str == null) {
            return "";
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null) > 0) {
            str2 = "&";
        } else {
            str2 = "?";
        }
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (versionCode = iMiddleWareHostContext.getVersionCode()) != null) {
            str3 = versionCode;
        }
        if (str3.length() <= 0 || !IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        sb.append("live_sdk_version=");
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }
}
