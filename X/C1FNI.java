package X;

import android.app.Application;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1FNI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FNI {
    public static final C1FNJ LIZ;
    public static final Map<String, Integer> LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        if (applicationLIZIZ == null) {
            applicationLIZIZ = ApplicationHolder.getApplication();
        }
        sb.append(FileUtils.LJIIJJI(applicationLIZIZ).getPath());
        sb.append("/shortvideo");
        LIZ = new C1FNJ(StringBuilderCache.release(sb), C1FNP.LIZ);
        LIZIZ = new LinkedHashMap();
    }
}
