package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19456810xX {
    public static String LIZ(String from, boolean z) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(from, "from");
        if (TextUtils.equals(from, "follow_list")) {
            str = "follow_list_bell_push_guide";
        } else {
            str = "personal_profile_bell_push_guide";
        }
        if (TiktokSkinHelper.isNightMode()) {
            str2 = "dark";
        } else {
            str2 = "light";
        }
        if (z) {
            str3 = "png";
        } else {
            str3 = "mp4";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append('.');
        sb.append(str3);
        String strRelease = StringBuilderCache.release(sb);
        C0XL3 c0xl3LJJLIIIJLJLI = C2397141Ilx.LIZIZ.LJJLIIIJLJLI();
        if (c0xl3LJJLIIIJLJLI != null) {
            return c0xl3LJJLIIIJLJLI.LIZIZ(strRelease);
        }
        return null;
    }
}
