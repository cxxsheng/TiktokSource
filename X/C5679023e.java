package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* renamed from: X.023e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5679023e {
    public static final List<String> LIZ = (List) C465001kj.LIZ.getValue();
    public static final boolean LIZIZ = new SSettingKey<Boolean>() { // from class: X.023f
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue().booleanValue();

    public static boolean LIZ(String str, String str2, String str3) {
        List<String> list = LIZ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !CollectionUtils.isEmpty(list)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            for (String str4 : list) {
                if ("*".equals(str4) || strRelease.equals(str4) || (str4.startsWith("*") && strRelease.endsWith(str4.replace("*", "")))) {
                    return true;
                }
                if (str4.endsWith("*") && strRelease.startsWith(str4.replace("*", ""))) {
                    return true;
                }
            }
        }
        if ((TextUtils.isEmpty(str) || TextUtils.equals(str, "0")) && LIZIZ) {
            return true;
        }
        return false;
    }
}
