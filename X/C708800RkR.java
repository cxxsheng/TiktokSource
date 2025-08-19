package X;

import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708800RkR {
    public final Map<String, MvNetFileBean> LIZ = new LinkedHashMap();
    public final Map<String, List<String>> LIZIZ = new LinkedHashMap();

    public final String LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List listEmptyList = (List) ((LinkedHashMap) this.LIZIZ).get(key);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull(listEmptyList);
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LIZIZ(List<String> paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        String strMd5Hex = DigestUtils.md5Hex(CollectionsKt___CollectionsKt.joinToString$default(paths, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        this.LIZIZ.put(strMd5Hex, paths);
        Intrinsics.checkNotNull(strMd5Hex);
        return strMd5Hex;
    }

    public final MvNetFileBean LIZ(String key, String algorithmName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(algorithmName, "algorithmName");
        Map<String, MvNetFileBean> map = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(algorithmName);
        return (MvNetFileBean) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
    }

    public final void LIZLLL(String key, String algorithmName, MvNetFileBean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(algorithmName, "algorithmName");
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(algorithmName);
        String strRelease = StringBuilderCache.release(sb);
        if (!this.LIZ.containsKey(strRelease)) {
            this.LIZ.put(strRelease, value);
        }
    }
}
