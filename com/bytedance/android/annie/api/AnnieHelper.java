package com.bytedance.android.annie.api;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class AnnieHelper {
    public static final AnnieHelper INSTANCE = new AnnieHelper();

    @JvmStatic
    public static final boolean canHandle(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (!Intrinsics.areEqual(host, "webcast_webview") && !Intrinsics.areEqual(host, "webcast_lynxview")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final Uri.Builder createH5SchemeBuilderByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri.Builder builderAppendQueryParameter = Uri.parse("sslocal://webcast_webview?hybrid_type=h5").buildUpon().appendQueryParameter("url", url);
        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter, "parse( \"sslocal://$WEB_V…ueryParameter(\"url\", url)");
        return builderAppendQueryParameter;
    }

    @JvmStatic
    public static final Uri createH5SchemeByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uriBuild = Uri.parse("sslocal://webcast_webview?hybrid_type=h5").buildUpon().appendQueryParameter("url", url).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "parse( \"sslocal://$WEB_V…meter(\"url\", url).build()");
        return uriBuild;
    }

    @JvmStatic
    public static final Uri.Builder createLynxSchemeBuilderByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri.Builder builderAppendQueryParameter = Uri.parse("sslocal://webcast_lynxview?hybrid_type=lynx").buildUpon().appendQueryParameter("url", url);
        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter, "parse( \"sslocal://$LYNX_…ueryParameter(\"url\", url)");
        return builderAppendQueryParameter;
    }

    @JvmStatic
    public static final Uri createLynxSchemeByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uriBuild = Uri.parse("sslocal://webcast_lynxview?hybrid_type=lynx").buildUpon().appendQueryParameter("url", url).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "parse( \"sslocal://$LYNX_…meter(\"url\", url).build()");
        return uriBuild;
    }

    @JvmStatic
    public static final boolean shouldDisableOpenAnimate(Uri uri) {
        String queryParameter;
        if (uri == null || (queryParameter = uri.getQueryParameter("open_animate")) == null) {
            return false;
        }
        return queryParameter.equals("0");
    }

    @JvmStatic
    public static final boolean shouldEnableTransparentBackground(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            String queryParameter = uri.getQueryParameter("web_bg_color");
            if (((queryParameter == null || StringsKt__StringsKt.isBlank(queryParameter)) && (queryParameter = uri.getQueryParameter("container_bg_color")) == null) || StringsKt__StringsKt.isBlank(queryParameter)) {
                return false;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^#?(?![fF]{2})[a-fA-F\\d]{8}$").matcher(queryParameter).find();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.api.ann91", "shoenatra13ba", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
