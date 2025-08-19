package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;

/* renamed from: X.0mTW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401870mTW {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        String strLIZ = C1532150pre.LJ.LIZ();
        String channelPath = GeckoUtils.getChannelPath(strLIZ, "moment_visitor_digg");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getChannelPath: channel: ");
        sb2.append("moment_visitor_digg");
        sb2.append(", accessKey: ");
        sb2.append(strLIZ);
        sb2.append(", path: ");
        sb2.append(channelPath);
        ALog.e("social_gecko", StringBuilderCache.release(sb2));
        sb.append(channelPath);
        sb.append(File.separator);
        sb.append("moment_visitor_digg.json");
        return StringBuilderCache.release(sb);
    }
}
