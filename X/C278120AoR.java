package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.live.model.LiveConvergeInnerUrl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0AoR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278120AoR {
    public static LiveConvergeInnerUrl LIZ(String str, String str2) {
        String key;
        String key2;
        String key3;
        List<? extends LiveConvergeInnerUrl> value = C278180AoX.LIZ.getValue();
        if (C311760C3v.LIZ(value) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        LiveConvergeInnerUrl liveConvergeInnerUrl = null;
        for (LiveConvergeInnerUrl liveConvergeInnerUrl2 : value) {
            if (liveConvergeInnerUrl2 != null) {
                key = liveConvergeInnerUrl2.getKey();
            } else {
                key = null;
            }
            if (!TextUtils.isEmpty(key)) {
                if (liveConvergeInnerUrl2 != null) {
                    key2 = liveConvergeInnerUrl2.getKey();
                } else {
                    key2 = null;
                }
                if (TextUtils.equals(key2, strRelease)) {
                    return liveConvergeInnerUrl2;
                }
                if (liveConvergeInnerUrl2 != null) {
                    key3 = liveConvergeInnerUrl2.getKey();
                } else {
                    key3 = null;
                }
                if (key3 != null) {
                    if (!StringsKt__StringsJVMKt.startsWith$default(liveConvergeInnerUrl2.getKey(), "*", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(strRelease, StringsKt__StringsJVMKt.replace$default(liveConvergeInnerUrl2.getKey(), "*", "", false, 4, (Object) null), false, 2, null)) {
                    }
                    liveConvergeInnerUrl = liveConvergeInnerUrl2;
                } else if (liveConvergeInnerUrl2 != null) {
                }
                if (liveConvergeInnerUrl2.getKey() != null && StringsKt__StringsJVMKt.endsWith$default(liveConvergeInnerUrl2.getKey(), "*", false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(strRelease, StringsKt__StringsJVMKt.replace$default(liveConvergeInnerUrl2.getKey(), "*", "", false, 4, (Object) null), false, 2, null)) {
                    liveConvergeInnerUrl = liveConvergeInnerUrl2;
                }
            }
        }
        return liveConvergeInnerUrl;
    }
}
