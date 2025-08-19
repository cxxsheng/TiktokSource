package X;

import com.GlobalProxyLancet;
import com.byted.cast.proxy.Config;
import com.byted.cast.proxy.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.1A0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176691A0q {
    public static final Pattern LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[R,r]ange:[ ]?bytes=(\\d*)-");
    public static final Pattern LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("GET /(.*) HTTP");
    public String LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public ILogger LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetRequest{rangeOffset=");
        sb.append(this.LIZIZ);
        sb.append(", partial=");
        sb.append(this.LIZJ);
        sb.append(", uri='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2176691A0q(String str, Config config) throws NumberFormatException {
        long j;
        boolean z;
        ILogger iLogger;
        this.LIZLLL = true;
        str.getClass();
        if (config != null) {
            this.LIZLLL = config.isEnableDebug();
            this.LJ = config.getLogger();
        }
        Matcher matcher = LJFF.matcher(str);
        if (matcher.find()) {
            j = Long.parseLong(matcher.group(1));
        } else {
            j = -1;
        }
        long jMax = Math.max(0L, j);
        this.LIZIZ = jMax;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        Matcher matcher2 = LJI.matcher(str);
        if (matcher2.find()) {
            this.LIZ = matcher2.group(1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("offset is ");
            sb.append(j);
            sb.append(", rangeOffset is ");
            sb.append(jMax);
            sb.append(", partial is ");
            sb.append(z);
            sb.append(", uri is ");
            sb.append(this.LIZ);
            sb.append(", request is ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (this.LIZLLL && (iLogger = this.LJ) != null) {
                iLogger.onDebug("GetRequest", strRelease);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Invalid request `");
        sb2.append(str);
        sb2.append("`: url not found!");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
