package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0WMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826310WMw {
    public static final String LIZ;
    public static boolean LIZIZ;
    public static final SharedPreferences LIZJ;

    public static synchronized String LIZ() {
        return LIZJ.getString("feed_cookie_key", "");
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CommonConstants.LIZIZ);
        sb.append("/aweme/v2/feed/");
        LIZ = StringBuilderCache.release(sb);
        LIZJ = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme_feed_cookie_store", 0);
    }

    public static synchronized void LIZIZ(String str) {
        SharedPreferences.Editor editorEdit = LIZJ.edit();
        editorEdit.putString("feed_cookie_key", str);
        editorEdit.apply();
    }
}
