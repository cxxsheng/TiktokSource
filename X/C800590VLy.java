package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.user.UserManager;

/* renamed from: X.0VLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800590VLy {
    public static final Keva LIZ = Keva.getRepo("aweme_account_session");

    public static String LIZ() {
        String str = UserManager.c;
        String strLIZJ = C0VMX.LIZ.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ);
        sb.append("_key_session");
        return StringBuilderCache.release(sb);
    }
}
