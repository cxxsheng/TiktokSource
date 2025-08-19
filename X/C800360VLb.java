package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0VLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800360VLb {
    public static final Regex LIZ = new Regex("\\s");

    @JvmStatic
    public static final String LIZIZ(String str) {
        String string;
        if (str == null || str.length() == 0 || (string = LIZ(str).getString("d_ticket", null)) == null) {
            return "";
        }
        return string;
    }

    public static Keva LIZ(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        String strReplace = LIZ.replace(StringsKt__StringsKt.trim((CharSequence) secUid).toString(), "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme_user_config_");
        sb.append(strReplace);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        Keva repo = Keva.getRepo(strRelease);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    @JvmStatic
    public static final void LIZJ(String secUid, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        LIZ(secUid).storeInt("save_login", i);
    }
}
