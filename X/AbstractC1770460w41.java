package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w41, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1770460w41 implements InterfaceC1760130vnM {
    public abstract String LIZIZ(String str, String str2);

    @Override // X.InterfaceC1760130vnM
    public final String LIZ(UrlInfo urlInfo) {
        String strRelease;
        String queryParameter;
        Intrinsics.checkNotNullParameter(urlInfo, "urlInfo");
        if (!urlInfo.isValidUrl()) {
            return "";
        }
        Uri uri = Uri.parse(urlInfo.getValidUrl());
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "l") && (queryParameter = uri.getQueryParameter(str)) != null) {
                builderBuildUpon.appendQueryParameter(str, queryParameter);
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (Intrinsics.areEqual(urlInfo.getNeedCompleteUrl(), Boolean.TRUE)) {
            return string;
        }
        String templatePrefix = urlInfo.getTemplatePrefix();
        if (templatePrefix != null && templatePrefix.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(urlInfo.getUri());
            sb.append('~');
            sb.append(templatePrefix);
            sb.append('-');
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("templatePrefix invalid: ");
            sb2.append(templatePrefix);
            EnsureManager.ensureNotReachHere(new IllegalArgumentException(StringBuilderCache.release(sb2)));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(urlInfo.getUri());
            sb3.append("~tplv-");
            strRelease = StringBuilderCache.release(sb3);
        }
        urlInfo.getTemplate();
        return LIZIZ(string, strRelease);
    }
}
