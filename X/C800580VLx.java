package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.user.UserManager;

/* renamed from: X.0VLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800580VLx {
    public static final Keva LIZ = Keva.getRepo("aweme_account_country_code");

    public static String LIZ() {
        String str = UserManager.c;
        String strLIZJ = C0VMX.LIZ.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ);
        sb.append("_key_country_code");
        return StringBuilderCache.release(sb);
    }
}
