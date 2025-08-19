package X;

import android.graphics.Typeface;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.049B, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C049B {
    public static Typeface LIZ;

    public static String LIZ() {
        String channelPath;
        ILiveMiscService iLiveMiscServiceLIZJ = C912940Zkv.LIZJ();
        if (iLiveMiscServiceLIZJ != null && (channelPath = iLiveMiscServiceLIZJ.getChannelPath("vs_font")) != null && channelPath.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(channelPath);
            sb.append("/vs_title.TTF");
            return StringBuilderCache.release(sb);
        }
        return "";
    }
}
