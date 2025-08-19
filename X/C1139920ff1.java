package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;

/* renamed from: X.0ff1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139920ff1 {
    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileHelper.getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getPath());
        sb.append(File.separator);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
