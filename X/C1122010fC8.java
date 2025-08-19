package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122010fC8 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), "digg_style_resource"));
        sb.append(File.separator);
        sb.append(filePath);
        return StringBuilderCache.release(sb);
    }
}
