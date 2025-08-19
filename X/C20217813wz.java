package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;

/* renamed from: X.13wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20217813wz {
    public static final C20217813wz LIZ = new C20217813wz();
    public static final Gson LIZIZ = new Gson();
    public static String LIZJ;

    public static boolean LIZ() {
        if (new File(LIZJ()).exists()) {
            return true;
        }
        FileUtils.LIZJ(LIZIZ(), false);
        File fileLIZJ = FileUtils.LIZJ(LIZJ(), true);
        if (fileLIZJ == null || !fileLIZJ.exists()) {
            return false;
        }
        return true;
    }

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileHelper.LJI());
        sb.append(File.separator);
        sb.append("follow_feed_cache");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append(File.separator);
        sb.append("cache");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }
}
