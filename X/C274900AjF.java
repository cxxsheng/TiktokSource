package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0AjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274900AjF {
    @JvmStatic
    public static final boolean LIZIZ(String str, String str2, List<String> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        return !TextUtils.isEmpty(LIZ(str, str2, sourceList, null));
    }

    @JvmStatic
    public static final String LIZ(String str, String str2, List<String> sourceList, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !CollectionUtils.isEmpty(sourceList)) {
            if (bundle != null) {
                string = bundle.getString("live.intent.extra.live_feed_source_key", null);
            } else {
                string = null;
            }
            if (!TextUtils.isEmpty(string)) {
                if (string == null) {
                    return "";
                }
                return string;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            for (String str3 : sourceList) {
                if (Intrinsics.areEqual(str3, "*")) {
                    return "*";
                }
                if (Intrinsics.areEqual(strRelease, str3)) {
                    return str3;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(str3, "*", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strRelease, StringsKt__StringsJVMKt.replace$default(str3, "*", "", false, 4, (Object) null), false, 2, null)) {
                    return str3;
                }
                if (StringsKt__StringsJVMKt.endsWith$default(str3, "*", false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(strRelease, StringsKt__StringsJVMKt.replace$default(str3, "*", "", false, 4, (Object) null), false, 2, null)) {
                    return str3;
                }
            }
        }
        return "";
    }
}
