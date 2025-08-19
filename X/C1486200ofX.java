package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.base.HybridDomainUtils;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ofX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486200ofX {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJFF(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (TextUtils.isEmpty(url)) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "https://", false, 2, null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJI(String str) {
        Object objCreateFailure;
        if (C1429970nCq.LIZ()) {
            return true;
        }
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        try {
            objCreateFailure = new URI(str).getHost();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.car.web.ba.web57", "issafdom", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (str2 != null) {
            Iterator it = ((List) HybridDomainUtils.LIZ.getValue()).iterator();
            while (it.hasNext()) {
                if (LJII(str2, (String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final String LIZIZ(StringBuilder customUABuilder) {
        Intrinsics.checkNotNullParameter(customUABuilder, "customUABuilder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        C1482800oa3.LIZIZ().getClass();
        C1483740obZ c1483740obZ = C1482780oa1.LIZ;
        sb.append(c1483740obZ.LIZIZ);
        sb.append('_');
        C1482800oa3.LIZIZ().getClass();
        sb.append(c1483740obZ.LIZJ);
        customUABuilder.append(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" AppVersion/");
        C1482800oa3.LIZIZ().getClass();
        sb2.append(c1483740obZ.LIZJ);
        customUABuilder.append(StringBuilderCache.release(sb2));
        customUABuilder.append(" JsSdk/2.0");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" NetType/");
        String networkAccessType = ((IAnnieNetworkService) Annie.LJIIIZ(IAnnieNetworkService.class, "host")).getNetworkAccessType();
        Intrinsics.checkNotNullExpressionValue(networkAccessType, "getService(\n            …      ).networkAccessType");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = networkAccessType.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        sb3.append(upperCase);
        customUABuilder.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" Channel/");
        C1482800oa3.LIZIZ().getClass();
        sb4.append(c1483740obZ.LJ);
        customUABuilder.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(" ByteLocale/");
        sb5.append(Locale.CHINA.getLanguage());
        customUABuilder.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(" Region/");
        sb6.append(Locale.CHINA.getCountry());
        customUABuilder.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(" App/");
        C1482800oa3.LIZIZ().getClass();
        sb7.append(c1483740obZ.LIZIZ);
        customUABuilder.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(" Webcast_ByteLocale/");
        sb8.append(Locale.CHINA.getLanguage());
        customUABuilder.append(StringBuilderCache.release(sb8));
        String strLJLJLJ = ((InterfaceC1483760obb) Annie.LJIIIZ(InterfaceC1483760obb.class, "host")).LJLJLJ();
        if (strLJLJLJ != null) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(" WebcastSDK/");
            sb9.append(strLJLJLJ);
            customUABuilder.append(StringBuilderCache.release(sb9));
        }
        if (C1482800oa3.LIZIZ().LIZJ.LIZ) {
            C1482800oa3.LIZIZ().getClass();
            if (c1483740obZ.LJIIJ) {
                customUABuilder.append(" AppTheme/light");
            } else {
                customUABuilder.append(" AppTheme/dark");
            }
        }
        ((InterfaceC1482650oZo) Annie.LJIIIZ(InterfaceC1482650oZo.class, "host")).LJZL();
        String string = customUABuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "customUABuilder.toString()");
        return string;
    }

    @JvmStatic
    public static final String LJ(Context context, WebView webView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        String defaultUA = webView.getSettings().getUserAgentString();
        if (!TextUtils.isEmpty(defaultUA)) {
            Intrinsics.checkNotNullExpressionValue(defaultUA, "defaultUA");
            return defaultUA;
        }
        String webViewDefaultUserAgent = JellyBeanMR1V17Compat.getWebViewDefaultUserAgent(context);
        if (webViewDefaultUserAgent == null) {
            return "";
        }
        return webViewDefaultUserAgent;
    }

    public static boolean LJII(String str, String str2) {
        if (StringsKt__StringsKt.isBlank(str) || str2 == null || StringsKt__StringsKt.isBlank(str2) || str.length() < str2.length() || !StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null)) {
            return false;
        }
        if (Intrinsics.areEqual(str2, str)) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('.');
        sb.append(str2);
        if (StringsKt__StringsJVMKt.endsWith$default(str, StringBuilderCache.release(sb), false, 2, null)) {
            return true;
        }
        return false;
    }

    public static void LIZ(Map map, Set set, Uri.Builder builder) {
        for (Map.Entry entry : map.entrySet()) {
            CharSequence charSequence = (CharSequence) entry.getValue();
            if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence) && !set.contains(entry.getKey())) {
                builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    @JvmStatic
    public static final String LIZJ(WebView webView, String url, String loaderName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(loaderName, "loaderName");
        if (!LJI(url)) {
            return url;
        }
        Uri uri = Uri.parse(url);
        Set<String> nowQuery = uri.getQueryParameterNames();
        Uri.Builder uriBuilder = uri.buildUpon();
        Map<String, String> mapLJJLIIIJLJLI = ((InterfaceC1923607Yp) Annie.LJIIIZ(InterfaceC1923607Yp.class, "host")).LJJLIIIJLJLI();
        C1484260ocP.LIZLLL("WebViewUtil", "===WebViewUtil 拼接公共参数===", false);
        if (mapLJJLIIIJLJLI != null) {
            C1484260ocP.LIZLLL("WebViewUtil", mapLJJLIIIJLJLI.toString(), false);
        }
        Intrinsics.checkNotNullExpressionValue(nowQuery, "nowQuery");
        Intrinsics.checkNotNullExpressionValue(uriBuilder, "uriBuilder");
        LIZ(mapLJJLIIIJLJLI, nowQuery, uriBuilder);
        Iterator it = ((CopyOnWriteArrayList) C1482410oZQ.LIZIZ).iterator();
        while (it.hasNext()) {
            LIZ(((InterfaceC1486220ofZ) it.next()).LIZ(IHybridComponent.HybridType.H5, url, loaderName), nowQuery, uriBuilder);
        }
        String string = uriBuilder.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.build().toString()");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0144  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZLLL(java.lang.String r15, android.webkit.WebView r16, java.util.Map<java.lang.String, java.lang.String> r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1486200ofX.LIZLLL(java.lang.String, android.webkit.WebView, java.util.Map, java.lang.String, java.lang.String):java.lang.String");
    }
}
