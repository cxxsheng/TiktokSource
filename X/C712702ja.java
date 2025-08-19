package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C712702ja {
    @JvmStatic
    public static final boolean LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List<String> listLIZ = AnnieConfigSettingKeys.LIVE_NEW_PANEL_ALLOW_LIST.LIZ();
        Intrinsics.checkNotNullExpressionValue(listLIZ, "LIVE_NEW_PANEL_ALLOW_LIST.value");
        List<String> list = listLIZ;
        if (!list.isEmpty()) {
            for (String strRelease : list) {
                if (!StringsKt__StringsJVMKt.startsWith$default(strRelease, "http", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("http://");
                    sb.append(strRelease);
                    strRelease = StringBuilderCache.release(sb);
                }
                Uri uri = Uri.parse(strRelease);
                if (uri != null && uri.getPath() != null && uri.getHost() != null) {
                    if (!TextUtils.isEmpty(uri.getPath())) {
                        String path = uri.getPath();
                        Intrinsics.checkNotNull(path);
                        if (!StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) path, false, 2, (Object) null)) {
                            continue;
                        }
                    }
                    if (!TextUtils.isEmpty(uri.getHost())) {
                        String host = uri.getHost();
                        Intrinsics.checkNotNull(host);
                        if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) host, false, 2, (Object) null)) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
