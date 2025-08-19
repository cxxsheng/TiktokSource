package X;

import android.media.MediaExtractor;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.util.AnimaXLog;
import java.io.IOException;

/* renamed from: X.0wOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783340wOn {
    public static boolean LIZ(MediaExtractor mediaExtractor, String str) throws IOException {
        try {
            mediaExtractor.setDataSource(str);
            return true;
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDataSource IOException: ");
            sb.append(e.getMessage());
            AnimaXLog.LIZ("VideoAssetExtractor", StringBuilderCache.release(sb));
            return false;
        }
    }
}
