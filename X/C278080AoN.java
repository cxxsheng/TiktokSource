package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.live.model.LiveNotFeedInnerUrl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0AoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278080AoN {
    public static LiveNotFeedInnerUrl LIZ(String str, String str2) {
        boolean z;
        String key;
        String key2;
        String key3;
        List<? extends LiveNotFeedInnerUrl> value = C278090AoO.LIZ.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        LiveNotFeedInnerUrl liveNotFeedInnerUrl = null;
        for (LiveNotFeedInnerUrl liveNotFeedInnerUrl2 : value) {
            if (liveNotFeedInnerUrl2 != null) {
                key = liveNotFeedInnerUrl2.getKey();
            } else {
                key = null;
            }
            if (!TextUtils.isEmpty(key)) {
                if (liveNotFeedInnerUrl2 != null) {
                    key2 = liveNotFeedInnerUrl2.getKey();
                } else {
                    key2 = null;
                }
                if (TextUtils.equals(key2, strRelease)) {
                    return liveNotFeedInnerUrl2;
                }
                if (liveNotFeedInnerUrl2 != null) {
                    key3 = liveNotFeedInnerUrl2.getKey();
                } else {
                    key3 = null;
                }
                if (key3 != null) {
                    if (!StringsKt__StringsJVMKt.startsWith$default(liveNotFeedInnerUrl2.getKey(), "*", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(strRelease, StringsKt__StringsJVMKt.replace$default(liveNotFeedInnerUrl2.getKey(), "*", "", false, 4, (Object) null), false, 2, null)) {
                    }
                    liveNotFeedInnerUrl = liveNotFeedInnerUrl2;
                } else if (liveNotFeedInnerUrl2 != null) {
                }
                if (liveNotFeedInnerUrl2.getKey() != null && StringsKt__StringsJVMKt.endsWith$default(liveNotFeedInnerUrl2.getKey(), "*", false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(strRelease, StringsKt__StringsJVMKt.replace$default(liveNotFeedInnerUrl2.getKey(), "*", "", false, 4, (Object) null), false, 2, null)) {
                    liveNotFeedInnerUrl = liveNotFeedInnerUrl2;
                }
            }
        }
        return liveNotFeedInnerUrl;
    }
}
