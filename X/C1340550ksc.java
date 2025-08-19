package X;

import android.net.Uri;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ksc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340550ksc {
    public static final C1340550ksc LIZ = new C1340550ksc();
    public static Aweme LIZIZ;

    public static boolean LJI(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (uri.isOpaque()) {
            return false;
        }
        for (String str2 : uri.getQueryParameterNames()) {
            if (Intrinsics.areEqual(str2, "use_light_landing") && Intrinsics.areEqual(uri.getQueryParameter(str2), ProfileManager.VERSION)) {
                return true;
            }
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "https://aweme.snssdk.com/", false, 2, null)) {
            return true;
        }
        return false;
    }

    public static String LJFF(Aweme aweme) {
        if (aweme == null || aweme.getAnchorInfo() == null) {
            return null;
        }
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        Intrinsics.checkNotNull(anchorInfo);
        renamedArrayMap.put("data", anchorInfo.getExtra());
        renamedArrayMap.put("group_id", aweme.getAid());
        AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
        Intrinsics.checkNotNull(anchorInfo2);
        renamedArrayMap.put("anchor_id", anchorInfo2.getId());
        AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
        Intrinsics.checkNotNull(anchorInfo3);
        String openUrl = anchorInfo3.getOpenUrl();
        if (openUrl == null) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(openUrl, "aweme://webview/?", false, 2, null)) {
            Uri uri = Uri.parse(openUrl);
            if (uri.isOpaque()) {
                return openUrl;
            }
            for (String str : uri.getQueryParameterNames()) {
                if (Intrinsics.areEqual(str, "url")) {
                    return uri.getQueryParameter(str);
                }
            }
            return null;
        }
        LIZ.getClass();
        return LIZIZ(openUrl, renamedArrayMap);
    }

    public static String LIZ(String url, String logExtra) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Uri uri = Uri.parse(url);
        if (uri.isOpaque()) {
            return url;
        }
        Intrinsics.checkNotNull(uri);
        Uri.Builder builderBuildUpon = AnonymousClass0283.LIZ(uri, CollectionsKt__CollectionsJVMKt.listOf("log_extra")).buildUpon();
        builderBuildUpon.appendQueryParameter("log_extra", logExtra);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "let(...)");
        return string;
    }

    public static String LIZJ(String str, Map map) {
        if (str == null) {
            return null;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview/?", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview_popup/?", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview?", false, 2, null)) {
            return str;
        }
        LIZ.getClass();
        return LIZIZ(str, map);
    }

    public static String LIZIZ(String str, Map map) {
        if (str != null) {
            Uri uriLIZ = Uri.parse(str);
            if (uriLIZ.isOpaque()) {
                return str;
            }
            if (map != null) {
                uriLIZ = AnonymousClass0283.LIZ(uriLIZ, CollectionsKt___CollectionsKt.toList(map.keySet()));
            }
            Uri.Builder builderBuildUpon = uriLIZ.buildUpon();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return builderBuildUpon.build().toString();
        }
        return null;
    }

    public static String LIZLLL(String str, Map map) {
        if (str == null) {
            return null;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://webview/?", false, 2, null)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        if (uri.isOpaque()) {
            return str;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
            for (String str2 : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str2);
                if (Intrinsics.areEqual(str2, "url")) {
                    LIZ.getClass();
                    String strLIZIZ = LIZIZ(queryParameter, map);
                    if (strLIZIZ != null) {
                        renamedArrayMap.put("url", strLIZIZ);
                    }
                } else if (Intrinsics.areEqual(str2, "rn_schema")) {
                    LIZ.getClass();
                    String strLIZIZ2 = LIZIZ(queryParameter, map);
                    if (strLIZIZ2 != null) {
                        renamedArrayMap.put("rn_schema", strLIZIZ2);
                    }
                } else {
                    renamedArrayMap.put(str2, queryParameter);
                }
            }
        }
        LIZ.getClass();
        return LIZIZ("aweme://webview/?", renamedArrayMap);
    }

    public static String LJ(String str, Map map) {
        if (str == null) {
            return null;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview/?", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview_popup/?", false, 2, null)) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "aweme://webview/?", false, 2, null)) {
                LIZ.getClass();
                return LIZLLL(str, map);
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_webview?", false, 2, null)) {
                LIZ.getClass();
                if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_webview?", false, 2, null)) {
                    Uri uri = Uri.parse(str);
                    if (!uri.isOpaque()) {
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
                        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                            for (String str2 : queryParameterNames) {
                                String queryParameter = uri.getQueryParameter(str2);
                                if (Intrinsics.areEqual(str2, "url")) {
                                    LIZ.getClass();
                                    String strLIZIZ = LIZIZ(queryParameter, map);
                                    if (strLIZIZ != null) {
                                        renamedArrayMap.put("url", strLIZIZ);
                                    }
                                } else {
                                    renamedArrayMap.put(str2, queryParameter);
                                }
                            }
                        }
                        LIZ.getClass();
                        return LIZIZ("sslocal://webcast_webview?", renamedArrayMap);
                    }
                    return str;
                }
                return str;
            }
            LIZ.getClass();
            return LIZIZ(str, map);
        }
        LIZ.getClass();
        return LIZJ(str, map);
    }
}
